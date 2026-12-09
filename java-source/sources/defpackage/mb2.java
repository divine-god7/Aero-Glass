package defpackage;

import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class mb2 extends ah1 implements bg1 {
    public static final mb2 v = new mb2(1, nb2.class, "signalBars", "signalBars(Landroid/telephony/TelephonyManager;)Ljava/lang/Integer;", 1);

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        Object k24Var;
        TelephonyManager telephonyManager = (TelephonyManager) obj;
        WeakHashMap weakHashMap = nb2.a;
        if (telephonyManager == null) {
            return null;
        }
        if (telephonyManager.getSimState() != 5) {
            telephonyManager = null;
        }
        if (telephonyManager == null) {
            return null;
        }
        try {
            SignalStrength signalStrength = telephonyManager.getSignalStrength();
            k24Var = signalStrength != null ? Integer.valueOf(signalStrength.getLevel()) : null;
        } catch (Throwable th) {
            k24Var = new k24(th);
        }
        if (k24Var instanceof k24) {
            k24Var = null;
        }
        Integer num = (Integer) k24Var;
        if (num != null) {
            return Integer.valueOf(b33.y(num.intValue(), 0, 4));
        }
        return null;
    }
}
