package com.compsavvy.comprioz;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Arrays;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/** Local credential verifier. Never stores the original password or pattern. */
public final class CredentialCodec {
    private static final int ITERATIONS = 210000;
    private CredentialCodec() {}
    public static String create(String value) {
        byte[] salt = new byte[16]; new SecureRandom().nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt) + ":" + Base64.getEncoder().encodeToString(derive(value, salt));
    }
    public static boolean verify(String value, String stored) {
        if (stored == null || stored.isEmpty()) return false;
        try {
            String[] parts = stored.split(":", -1);
            if (parts.length != 2) return false;
            byte[] salt = Base64.getDecoder().decode(parts[0]);
            byte[] expected = Base64.getDecoder().decode(parts[1]);
            return salt.length == 16 && expected.length == 32 && MessageDigest.isEqual(expected, derive(value, salt));
        } catch (RuntimeException ex) { return false; }
    }
    private static byte[] derive(String value, byte[] salt) {
        char[] chars = value.toCharArray();
        PBEKeySpec spec = new PBEKeySpec(chars, salt, ITERATIONS, 256);
        try { return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded(); }
        catch (java.security.GeneralSecurityException ex) { throw new IllegalStateException("Credential service unavailable", ex); }
        finally { spec.clearPassword(); Arrays.fill(chars, '\0'); }
    }
    public static boolean validPassword(String p) { return p != null && p.length() >= 8 && p.length() <= 128 && !p.trim().isEmpty(); }
    public static boolean validPattern(String p) { return p != null && p.matches("[1-9]{6,9}") && p.chars().distinct().count() == p.length(); }
}
