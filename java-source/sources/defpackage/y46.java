package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class y46 {
    public static final zd3 a = new zd3((byte) 20);
    public static final cb0 b = new cb0((byte) 3);

    public static final void a(g53 g53Var, ab0 ab0Var, ih1 ih1Var, int i) {
        ih1Var.e0(-1854833411);
        int i2 = (ih1Var.f(g53Var) ? 4 : 2) | i;
        if (ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            Object P = ih1Var.P();
            if (P == yb0.a) {
                P = ab.d;
                ih1Var.m0(P);
            }
            i33 i33Var = (i33) P;
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, g53Var);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, i33Var);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            ab0Var.f(ih1Var, 6);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new dm2(g53Var, ab0Var, i, (byte) 12);
        }
    }
}
