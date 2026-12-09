package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class qh3 extends ci3 {
    public static final qh3 c = new qh3(0, 1, 1);

    @Override // defpackage.ci3
    public final void a(r70 r70Var, xo xoVar, fi4 fi4Var, wz3 wz3Var, di3 di3Var) {
        ey3 ey3Var = (ey3) r70Var.c(0);
        Set set = wz3Var.a;
        if (set == null) {
            return;
        }
        go3 go3Var = new go3(set);
        q83 q83Var = wz3Var.i;
        if (q83Var == null) {
            long[] jArr = u64.a;
            q83Var = new q83();
            wz3Var.i = q83Var;
        }
        q83Var.m(ey3Var, go3Var);
        wz3Var.e.b(new nh1(go3Var, -1));
    }
}
