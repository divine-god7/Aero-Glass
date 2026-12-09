package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class wg3 extends ci3 {
    public static final wg3 c = new wg3(0, 2, 1);

    @Override // defpackage.ci3
    public final void a(r70 r70Var, xo xoVar, fi4 fi4Var, wz3 wz3Var, di3 di3Var) {
        dh1 dh1Var = (dh1) r70Var.c(0);
        Object c2 = r70Var.c(1);
        if (c2 instanceof nh1) {
            nh1 nh1Var = (nh1) c2;
            wz3Var.e.b(nh1Var);
            wz3Var.d.a(nh1Var);
        }
        if (fi4Var.n != 0) {
            cc0.a("Can only append a slot if not current inserting");
        }
        int i = fi4Var.i;
        int i2 = fi4Var.j;
        int c3 = fi4Var.c(dh1Var);
        int f = fi4Var.f(fi4Var.b, fi4Var.q(c3 + 1));
        fi4Var.i = f;
        fi4Var.j = f;
        fi4Var.w(1, c3);
        if (i >= f) {
            i++;
            i2++;
        }
        fi4Var.c[f] = c2;
        fi4Var.i = i;
        fi4Var.j = i2;
    }
}
