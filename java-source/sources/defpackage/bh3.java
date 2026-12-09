package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bh3 extends ci3 {
    public static final bh3 c = new bh3(0, 2, 1);

    @Override // defpackage.ci3
    public final void a(r70 r70Var, xo xoVar, fi4 fi4Var, wz3 wz3Var, di3 di3Var) {
        int i;
        y82 y82Var = (y82) r70Var.c(0);
        int c2 = fi4Var.c((dh1) r70Var.c(1));
        if (fi4Var.t >= c2) {
            cc0.a("Check failed");
        }
        as5.c(fi4Var, xoVar, c2);
        int i2 = fi4Var.t;
        int i3 = fi4Var.v;
        while (i3 >= 0 && !fi4Var.x(i3)) {
            i3 = fi4Var.F(fi4Var.b, i3);
        }
        int i4 = i3 + 1;
        int i5 = 0;
        while (i4 < i2) {
            if (fi4Var.u(i2, i4)) {
                if (fi4Var.x(i4)) {
                    i5 = 0;
                }
                i4++;
            } else {
                i5 += fi4Var.x(i4) ? 1 : fi4Var.E(i4);
                i4 += fi4Var.t(i4);
            }
        }
        while (true) {
            i = fi4Var.t;
            if (i >= c2) {
                break;
            }
            if (fi4Var.u(c2, i)) {
                int i6 = fi4Var.t;
                if (i6 < fi4Var.u && (fi4Var.b[(fi4Var.q(i6) * 5) + 1] & 1073741824) != 0) {
                    xoVar.c(fi4Var.D(fi4Var.t));
                    i5 = 0;
                }
                fi4Var.Q();
            } else {
                i5 += fi4Var.M();
            }
        }
        if (i != c2) {
            cc0.a("Check failed");
        }
        y82Var.a = i5;
    }
}
