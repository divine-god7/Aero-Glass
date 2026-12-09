package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zg3 extends ci3 {
    public static final zg3 c = new zg3(0, 4, 1);

    @Override // defpackage.ci3
    public final void a(r70 r70Var, xo xoVar, fi4 fi4Var, wz3 wz3Var, di3 di3Var) {
        k63 k63Var = (k63) r70Var.c(2);
        k63 k63Var2 = (k63) r70Var.c(3);
        fc0 fc0Var = (fc0) r70Var.c(1);
        j63 j63Var = (j63) r70Var.c(0);
        if (j63Var == null && (j63Var = fc0Var.p(k63Var)) == null) {
            cc0.b("Could not resolve state for movable content");
            kp.o();
            return;
        }
        ci4 a = ei4.a(j63Var.a);
        if (fi4Var.n > 0 || fi4Var.t(fi4Var.t + 1) != 1) {
            cc0.a("Check failed");
        }
        int i = fi4Var.t;
        int i2 = fi4Var.i;
        int i3 = fi4Var.j;
        fi4Var.a(1);
        fi4Var.Q();
        fi4Var.d();
        fi4 i4 = a.i();
        try {
            List P = kp0.P(i4, 2, fi4Var, false, true, true);
            i4.e(true);
            fi4Var.j();
            fi4Var.i();
            fi4Var.t = i;
            fi4Var.i = i2;
            fi4Var.j = i3;
            n63.h(fi4Var, P, k63Var2.c);
        } catch (Throwable th) {
            i4.e(false);
            throw th;
        }
    }
}
