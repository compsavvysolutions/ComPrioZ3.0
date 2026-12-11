package com.compsavvy.comprioz;
import java.time.*;
import java.util.Locale;
import java.util.regex.*;

/** Conservative local parser. Transcript is always confirmed by the user. */
public final class VoiceParser {
 public static class Result { public String title; public int priority=2; public long due=0; }
 public static Result parse(String text, LocalDateTime now, ZoneId zone) {
  Result r=new Result(); r.title=text.trim();
  StringBuilder normalized=new StringBuilder(); for(char c:r.title.toLowerCase(Locale.ROOT).toCharArray()){int d=Character.digit(c,10);normalized.append(d>=0?(char)('0'+d):c);} String s=normalized.toString();
  if(s.matches("(?s).*(urgent|critical|asap|तातडी|अत्यावश्यक|जरूरी|ज़रूरी).*")) r.priority=0;
  else if(s.matches("(?s).*(high priority|important|महत्त्वाचे|महत्वाचे|महत्वपूर्ण).*")) r.priority=1;
  else if(s.matches("(?s).*(low priority|low importance).*")) r.priority=3;
  LocalDate date=null;
  if(s.contains("tomorrow")||s.contains("उद्या")||s.contains("कल")) date=now.toLocalDate().plusDays(1);
  else if(s.contains("today")||s.contains("आज")) date=now.toLocalDate();
  Matcher m=Pattern.compile("\\b(\\d{1,2})(?::(\\d{2}))?\\s*(am|pm)\\b",Pattern.CASE_INSENSITIVE).matcher(s);
  if(m.find()) { int h=Integer.parseInt(m.group(1)); int min=m.group(2)==null?0:Integer.parseInt(m.group(2));
   if(h>=1&&h<=12&&min<60) { h=h%12+(m.group(3).equalsIgnoreCase("pm")?12:0); LocalDate d=date==null?now.toLocalDate():date;
    LocalDateTime t=d.atTime(h,min); if(date==null&&t.isBefore(now)) t=t.plusDays(1); r.due=t.atZone(zone).toInstant().toEpochMilli(); }
  } else if(date!=null) r.due=date.atTime(18,0).atZone(zone).toInstant().toEpochMilli();
  return r;
 }
}
