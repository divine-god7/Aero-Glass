package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class gz6 {
    public static final void a(int i, ih1 ih1Var, g53 g53Var, boolean z) {
        g53 g53Var2;
        ih1Var.e0(1023863346);
        int i2 = (ih1Var.g(z) ? 4 : 2) | i | 384;
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            long j = ((b80) ih1Var.j(vd0.a)).a;
            long j2 = x92.H(j) > 0.5f ? ro.d : ro.c;
            if (!z) {
                j2 = b80.b(0.3f, j);
            }
            hn4 a = ph4.a(j2, null, "track", ih1Var, 10);
            hn4 a2 = te.a(z ? 22.0f : 0.0f, or4.c0(0.0f, 0.0f, null, 7), "knob", ih1Var, 432);
            g53Var2 = d53.a;
            g53 l = th4.l(g53Var2, 63.0f, 28.0f);
            p44 p44Var = q44.a;
            g53 C = u42.C(b33.p(d7.g(l, p44Var), ((b80) a.getValue()).a, e44.c).f(g53Var2), 2.0f);
            i33 c = wz.c(g70.s, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U = w70.U(ih1Var, C);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c);
            lo4.d(c53.s, ih1Var, l2);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            boolean f = ih1Var.f(a2);
            Object P = ih1Var.P();
            if (f || P == yb0.a) {
                P = new dl(a2, (byte) 3);
                ih1Var.m0(P);
            }
            wz.a(b33.p(q46.a(th4.l(ux5.y(g53Var2, (bg1) P), 37.0f, 24.0f), 2.0f, p44Var, 0L, 0L, 28), b80.d, p44Var), ih1Var, 0);
            ih1Var.q(true);
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new p7(z, g53Var2, i, (byte) 4);
        }
    }
}
