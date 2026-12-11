package com.compsavvy.comprioz;
import org.junit.Test;
import static org.junit.Assert.*;
import java.time.*;
public class CoreTest {
 @Test public void passwordAndPattern(){String v=CredentialCodec.create("Secure-example");assertTrue(CredentialCodec.verify("Secure-example",v));assertFalse(CredentialCodec.verify("incorrect",v));assertTrue(CredentialCodec.validPattern("123698"));assertFalse(CredentialCodec.validPattern("123123"));}
 @Test public void voicePriority(){ZoneId z=ZoneId.of("Asia/Kolkata");VoiceParser.Result r=VoiceParser.parse("Urgent call tomorrow at 10 AM",LocalDateTime.of(2026,12,11,12,0),z);assertEquals(0,r.priority);assertEquals(LocalDateTime.of(2026,12,12,10,0).atZone(z).toInstant().toEpochMilli(),r.due);}
 @Test public void rewardReopen(){TaskStore.Task t=new TaskStore.Task();t.priority=0;t.due=2000;TaskStore.complete(t,1000);assertEquals(120,t.xp);TaskStore.complete(t,1500);assertEquals(120,t.xp);TaskStore.reopen(t);assertEquals(0,t.xp);assertEquals(0,t.completedAt);}
}
