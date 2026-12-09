package defpackage;

import android.content.Context;
import android.os.BatteryManager;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class a60 extends ah1 implements bg1 {
    public static final a60 v = new a60(1, b60.class, "chargeTimeRemaining", "chargeTimeRemaining(Landroid/content/Context;)J", 1);

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        Context context = (Context) obj;
        context.getClass();
        BatteryManager batteryManager = (BatteryManager) context.getSystemService(BatteryManager.class);
        return Long.valueOf(batteryManager != null ? batteryManager.computeChargeTimeRemaining() : -1L);
    }
}
