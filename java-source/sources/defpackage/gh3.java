package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class gh3 extends ci3 {
    public static final gh3 c = new gh3(0, 1, 1);

    @Override // defpackage.ci3
    public final void a(r70 r70Var, xo xoVar, fi4 fi4Var, wz3 wz3Var, di3 di3Var) {
        z83 z83Var;
        ey3 ey3Var = (ey3) r70Var.c(0);
        q83 q83Var = wz3Var.i;
        if (q83Var == null || ((go3) q83Var.g(ey3Var)) == null) {
            return;
        }
        ArrayList arrayList = wz3Var.j;
        if (arrayList != null && (z83Var = (z83) arrayList.remove(arrayList.size() - 1)) != null) {
            wz3Var.e = z83Var;
        }
        q83Var.k(ey3Var);
    }
}
