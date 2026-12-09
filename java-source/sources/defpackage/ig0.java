package defpackage;

import android.app.AlarmManager;
import android.content.Context;
import android.telephony.TelephonyManager;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ig0 extends ah1 implements bg1 {
    public static final ig0 v = new ig0(1, jg0.class, "carrierAndAlarm", "carrierAndAlarm(Landroid/content/Context;)Lkotlin/Pair;", 1);

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        String str;
        Context context = (Context) obj;
        context.getClass();
        ig0 ig0Var = jg0.a;
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(TelephonyManager.class);
        if (telephonyManager == null || (str = telephonyManager.getNetworkOperatorName()) == null || ko4.C(str)) {
            str = null;
        }
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(AlarmManager.class);
        return new dm3(str, Boolean.valueOf((alarmManager != null ? alarmManager.getNextAlarmClock() : null) != null));
    }
}
