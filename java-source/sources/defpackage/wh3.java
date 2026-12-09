package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class wh3 extends ci3 {
    public static final wh3 c = new wh3(0, 1, 1);

    @Override // defpackage.ci3
    public final void a(r70 r70Var, xo xoVar, fi4 fi4Var, wz3 wz3Var, di3 di3Var) {
        ey3 ey3Var = (ey3) r70Var.c(0);
        q83 q83Var = wz3Var.i;
        go3 go3Var = q83Var != null ? (go3) q83Var.g(ey3Var) : null;
        if (go3Var != null) {
            ArrayList arrayList = wz3Var.j;
            if (arrayList == null) {
                arrayList = new ArrayList();
                wz3Var.j = arrayList;
            }
            arrayList.add(wz3Var.e);
            wz3Var.e = go3Var.p;
        }
    }
}
