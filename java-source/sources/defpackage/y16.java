package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class y16 {
    public static final void a(boolean z, si1 si1Var, zf1 zf1Var, zf1 zf1Var2, ih1 ih1Var, int i) {
        zf1Var.getClass();
        zf1Var2.getClass();
        ih1Var.e0(1957540336);
        int i2 = (ih1Var.g(z) ? 4 : 2) | i | (ih1Var.f(si1Var) ? 32 : 16) | (ih1Var.h(zf1Var) ? 256 : 128) | (ih1Var.h(zf1Var2) ? 2048 : 1024);
        if (ih1Var.U(i2 & 1, (i2 & 1171) != 1170)) {
            if (z) {
                ih1Var.d0(591214);
                n63.a(false, zf1Var2, ih1Var, (i2 >> 6) & 112, 1);
            } else {
                ih1Var.d0(18356466);
            }
            ih1Var.q(false);
            b33.f(z, null, false, d7.I(446841912, new e12(zf1Var2, zf1Var, si1Var), ih1Var), ih1Var, (i2 & 14) | 3072, 6);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new e24(z, si1Var, zf1Var, zf1Var2, i, (byte) 0);
        }
    }
}
