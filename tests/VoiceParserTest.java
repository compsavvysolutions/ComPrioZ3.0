import com.compsavvy.comprioz.VoiceParser;
import java.time.*;
public class VoiceParserTest {
 public static void main(String[] args){ZoneId zone=ZoneId.of("Asia/Kolkata");LocalDateTime now=LocalDateTime.of(2026,12,11,12,0); check("Urgent call client tomorrow at 10 AM",0,LocalDateTime.of(2026,12,12,10,0),now,zone);check("important meeting today at 5:30 pm",1,LocalDateTime.of(2026,12,11,17,30),now,zone);check("Call at 10 am",2,LocalDateTime.of(2026,12,12,10,0),now,zone);check("उद्या तातडीचे काम",0,LocalDateTime.of(2026,12,12,18,0),now,zone);check("कल जरूरी काम",0,LocalDateTime.of(2026,12,12,18,0),now,zone);check("Read a book",2,null,now,zone);check("Low priority call tomorrow at १२ pm",3,LocalDateTime.of(2026,12,12,12,0),now,zone);System.out.println("PASS: 7 parser cases");}
 static void check(String input,int priority,LocalDateTime due,LocalDateTime now,ZoneId zone){VoiceParser.Result r=VoiceParser.parse(input,now,zone);if(r.priority!=priority||r.due!=(due==null?0:due.atZone(zone).toInstant().toEpochMilli())||!r.title.equals(input))throw new AssertionError(input+" : "+r.priority+" "+r.due);}
}
