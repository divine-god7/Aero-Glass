package defpackage;

import android.app.AlarmManager;
import android.content.Context;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ks1 extends ah1 implements bg1 {
    public static final ks1 v = new ks1(1, ps1.class, "nextAlarm", "nextAlarm(Landroid/content/Context;)Ljava/time/ZonedDateTime;", 1);

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        AlarmManager.AlarmClockInfo nextAlarmClock;
        Context context = (Context) obj;
        context.getClass();
        t11 t11Var = ps1.a;
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(AlarmManager.class);
        if (alarmManager == null || (nextAlarmClock = alarmManager.getNextAlarmClock()) == null) {
            return null;
        }
        return ZonedDateTime.ofInstant(Instant.ofEpochMilli(nextAlarmClock.getTriggerTime()), ZoneId.systemDefault());
    }
}
