import com.compsavvy.comprioz.CredentialCodec;
public class CredentialCodecTest {
 public static void main(String[] args){
  String a=CredentialCodec.create("TestPassword!"), b=CredentialCodec.create("TestPassword!");
  check(!a.equals(b),"unique salt");check(CredentialCodec.verify("TestPassword!",a),"correct password");check(!CredentialCodec.verify("wrong",a),"wrong password");check(!CredentialCodec.verify("TestPassword!","bad:bad"),"malformed verifier");check(!CredentialCodec.verify("x",""),"empty verifier");check(CredentialCodec.validPassword("abcdefgh"),"valid password");check(!CredentialCodec.validPassword("short"),"short password");check(CredentialCodec.validPattern("123698"),"valid pattern");check(!CredentialCodec.validPattern("112345"),"duplicate nodes");check(!CredentialCodec.validPattern("12345"),"short pattern");String pattern=CredentialCodec.create("123698");check(CredentialCodec.verify("123698",pattern),"pattern verify");check(!CredentialCodec.verify("123789",pattern),"wrong pattern");System.out.println("PASS: 12 credential checks");
 }
 static void check(boolean value,String title){if(!value)throw new AssertionError(title);}
}
