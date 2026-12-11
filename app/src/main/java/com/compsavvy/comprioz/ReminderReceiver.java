package com.compsavvy.comprioz;
import android.app.*; import android.content.*; import android.os.Build; import android.Manifest; import android.content.pm.PackageManager;
import java.util.*;
public class ReminderReceiver extends BroadcastReceiver {
 static final String CHANNEL="task_deadlines";
 static void channel(Context c){NotificationManager n=c.getSystemService(NotificationManager.class);n.createNotificationChannel(new NotificationChannel(CHANNEL,"Task reminders",NotificationManager.IMPORTANCE_HIGH));}
 static PendingIntent alarm(Context c){return PendingIntent.getBroadcast(c,100,new Intent(c,ReminderReceiver.class),PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);}
 static void schedule(Context c,List<TaskStore.Task> tasks){AlarmManager a=c.getSystemService(AlarmManager.class); PendingIntent p=alarm(c);a.cancel(p);long next=Long.MAX_VALUE,now=System.currentTimeMillis(); for(TaskStore.Task t:tasks)if(t.completedAt==0&&!t.reminded&&t.due>0)next=Math.min(next,Math.max(now+1000,t.due));if(next!=Long.MAX_VALUE)a.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,next,p);}
 @Override public void onReceive(Context c,Intent i){channel(c); ArrayList<TaskStore.Task> tasks=TaskStore.load(c); long now=System.currentTimeMillis(); 
 for(TaskStore.Task t:tasks)if(t.completedAt==0&&!t.reminded&&t.due>0&&t.due<=now){if(Build.VERSION.SDK_INT<33||c.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)==PackageManager.PERMISSION_GRANTED){PendingIntent open=PendingIntent.getActivity(c,0,new Intent(c,MainActivity.class),PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);Notification n=new Notification.Builder(c,CHANNEL).setSmallIcon(android.R.drawable.ic_popup_reminder).setContentTitle(TaskStore.PRIORITIES[t.priority]+" priority · ComPrioZ").setContentText("Open ComPrioZ to view your task").setVisibility(Notification.VISIBILITY_PRIVATE).setContentIntent(open).setAutoCancel(true).build();c.getSystemService(NotificationManager.class).notify(t.id,1,n);}t.reminded=true;}
 TaskStore.save(c,tasks);schedule(c,tasks); }
}
