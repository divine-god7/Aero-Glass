package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xh3 extends ci3 {
    public static final xh3 c = new xh3(1, 0, 2);

    @Override // defpackage.ci3
    public final void a(r70 r70Var, xo xoVar, fi4 fi4Var, wz3 wz3Var, di3 di3Var) {
        int b = r70Var.b(0);
        int i = fi4Var.v;
        int O = fi4Var.O(fi4Var.b, fi4Var.q(i));
        int f = fi4Var.f(fi4Var.b, fi4Var.q(i + 1));
        for (int max = Math.max(O, f - b); max < f; max++) {
            Object obj = fi4Var.c[fi4Var.g(max)];
            if (obj instanceof nh1) {
                wz3Var.e((nh1) obj);
            } else if (obj instanceof ey3) {
                ((ey3) obj).c();
            }
        }
        if (b <= 0) {
            cc0.a("Check failed");
        }
        int i2 = fi4Var.v;
        int O2 = fi4Var.O(fi4Var.b, fi4Var.q(i2));
        int f2 = fi4Var.f(fi4Var.b, fi4Var.q(i2 + 1)) - b;
        if (f2 < O2) {
            cc0.a("Check failed");
        }
        fi4Var.K(f2, b, i2);
        int i3 = fi4Var.i;
        if (i3 >= O2) {
            fi4Var.i = i3 - b;
        }
    }
}
