package defpackage;

import android.content.Context;
import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class y47 {
    public static final fy5 b = fy5.a(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public y47(Context context, eg4 eg4Var) {
        new HashMap();
        new HashMap();
        context.getPackageName();
        n90.a(context);
        synchronized (t57.class) {
            byte b2 = 0;
            if (t57.p == null) {
                t57.p = new t57(b2);
            }
        }
        this.a = "common";
        qs1.i();
        qs1.n(new ci6(this, (byte) 3));
        qs1.i();
        eg4Var.getClass();
        qs1.n(new xt6(eg4Var, (byte) 1));
        fy5 fy5Var = b;
        if (fy5Var.containsKey("common")) {
            z11.d(context, (String) fy5Var.get("common"), false);
        }
    }
}
