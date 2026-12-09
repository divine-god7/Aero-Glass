package defpackage;

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class rj1 {
    public static final t11 a = new t11(new oc0((byte) 12), (byte) 1);
    public static final float b = 8.0f;
    public static final float c = 12.0f;
    public static final float d = 18.0f;

    public static final void a(String str, boolean z, si1 si1Var, yf yfVar, ih1 ih1Var, int i) {
        int i2;
        si1 si1Var2;
        g53 b2;
        ih1Var.e0(1349081600);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            si1Var2 = si1Var;
            i2 |= ih1Var.f(si1Var2) ? 256 : 128;
        } else {
            si1Var2 = si1Var;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? ih1Var.f(yfVar) : ih1Var.h(yfVar) ? 2048 : 1024;
        }
        byte b3 = 0;
        if (ih1Var.U(i2 & 1, (i2 & 1171) != 1170)) {
            ih1Var.d0(-612701552);
            lm4 c2 = to.c();
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new b71((byte) 8);
                ih1Var.m0(P);
            }
            n35 n35Var = o41.a;
            t41 a2 = new t41(new z15((d61) null, new yh4(new n41((bg1) P, (byte) 1), c2), (t40) null, (s64) null, (LinkedHashMap) null, 125)).a(o41.c(to.c(), 2));
            lm4 d2 = to.d();
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new b71((byte) 9);
                ih1Var.m0(P2);
            }
            b2 = yfVar.b(d53.a, a2, new u51(new z15((d61) null, new yh4(new n41((bg1) P2, (byte) 3), d2), (t40) null, (s64) null, (LinkedHashMap) null, 125)).a(o41.d(to.d(), 2)));
            ih1Var.q(false);
            Object P3 = ih1Var.P();
            if (P3 == g70Var) {
                P3 = new b71((byte) 10);
                ih1Var.m0(P3);
            }
            d7.b(si1Var2, va4.b(b2, false, (bg1) P3), un1.a, b33.Z(ih1Var), null, null, b33.d0(ih1Var), null, d7.I(-1680793181, new qj1(b3, str, z), ih1Var), ih1Var, ((i2 >> 6) & 14) | 100663680, 176);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new df0((Object) str, (Object) si1Var, (Object) yfVar, z, i, (byte) 2);
        }
    }

    public static final void b(final b32 b32Var, final si1 si1Var, g53 g53Var, ih1 ih1Var, int i) {
        g53 g53Var2;
        ih1Var.e0(1592963545);
        int i2 = i | (ih1Var.f(b32Var) ? 4 : 2) | (ih1Var.f(si1Var) ? 32 : 16) | 384;
        byte b2 = 1;
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            Integer valueOf = Integer.valueOf(b32Var.c.h());
            boolean z = (i2 & 14) == 4;
            Object P = ih1Var.P();
            if (z || P == yb0.a) {
                P = new ko0(b32Var, (ne0) null, b2);
                ih1Var.m0(P);
            }
            kp0.n((pg1) P, ih1Var, valueOf);
            g53 G = u42.G(or4.e0(th4.c), 0.0f, b, 0.0f, 0.0f, 13);
            i33 c2 = wz.c(g70.q, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, G);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c2);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            b33.e((String) b32Var.a.getValue(), null, false, d7.I(-1740797432, new rg1() { // from class: pj1
                @Override // defpackage.rg1
                public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
                    int i3;
                    yf yfVar = (yf) obj;
                    String str = (String) obj2;
                    ih1 ih1Var2 = (ih1) obj3;
                    int intValue = ((Integer) obj4).intValue();
                    yfVar.getClass();
                    str.getClass();
                    if ((intValue & 6) == 0) {
                        i3 = ((intValue & 8) == 0 ? ih1Var2.f(yfVar) : ih1Var2.h(yfVar) ? 4 : 2) | intValue;
                    } else {
                        i3 = intValue;
                    }
                    if ((intValue & 48) == 0) {
                        i3 |= ih1Var2.f(str) ? 32 : 16;
                    }
                    if (ih1Var2.U(i3 & 1, (i3 & 147) != 146)) {
                        rj1.a(str, ((Boolean) b32.this.b.getValue()).booleanValue(), si1Var, yfVar, ih1Var2, ((i3 >> 3) & 14) | ((i3 << 9) & 7168));
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, 3072, 6);
            ih1Var.q(true);
            g53Var2 = d53.a;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new q4((byte) 2, i, b32Var, si1Var, g53Var2);
        }
    }
}
