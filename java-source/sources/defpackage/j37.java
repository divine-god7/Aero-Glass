package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class j37 {
    public static final void a(c85 c85Var, f44 f44Var, er2 er2Var) {
        f44Var.getClass();
        er2Var.getClass();
        b64 b64Var = (b64) c85Var.V("androidx.lifecycle.savedstate.vm.tag");
        if (b64Var == null || b64Var.q) {
            return;
        }
        b64Var.b(er2Var, f44Var);
        c(er2Var, f44Var);
    }

    public static final b64 b(f44 f44Var, er2 er2Var, String str, Bundle bundle) {
        f44Var.getClass();
        er2Var.getClass();
        b64 b64Var = new b64(str, d7.k(f44Var.m(str), bundle));
        b64Var.b(er2Var, f44Var);
        c(er2Var, f44Var);
        return b64Var;
    }

    public static void c(er2 er2Var, f44 f44Var) {
        rq2 rq2Var = er2Var.i;
        if (rq2Var == rq2.p || rq2Var.compareTo(rq2.r) >= 0) {
            f44Var.D();
        } else {
            er2Var.a(new up2(er2Var, f44Var));
        }
    }
}
