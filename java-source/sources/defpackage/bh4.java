package defpackage;

import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class bh4 {
    public static final t11 a = new t11(new sr3((byte) 9), (byte) 1);
    public static final String b;
    public static final List c;
    public static final float d;
    public static final float e;
    public static final float f;
    public static final float g;
    public static final float h;
    public static final float i;
    public static final float j;
    public static final float k;

    static {
        String lowerCase = "SHORTCUTS".toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        b = lowerCase;
        c = w70.R(new b80(x92.c(4282345426L)), new b80(x92.c(4287341966L)), new b80(x92.c(4294074735L)), new b80(x92.c(4294935910L)), new b80(x92.c(4286406614L)), new b80(x92.c(4282361288L)), new b80(x92.c(4293436218L)), new b80(x92.c(4292108190L)));
        d = 7.0f;
        e = 8.0f;
        f = 20.0f;
        g = 13.0f;
        h = 60.0f;
        i = 240.0f;
        j = 22.0f;
        k = 5.0f;
    }

    public static final void a(vg4 vg4Var, long j2, kd5 kd5Var, g53 g53Var, ih1 ih1Var, int i2) {
        ih1 ih1Var2;
        int i3;
        String d2;
        g53 g53Var2;
        ih1Var.e0(-1212917897);
        int i4 = i2 | (ih1Var.f(vg4Var) ? 4 : 2) | (ih1Var.e(j2) ? 32 : 16) | (ih1Var.f(kd5Var) ? 256 : 128) | (ih1Var.f(g53Var) ? 2048 : 1024);
        if (ih1Var.U(i4 & 1, (i4 & 1171) != 1170)) {
            y4 y4Var = (y4) ih1Var.j(g5.a);
            if (vg4Var instanceof tg4) {
                ih1Var.d0(-1677954596);
                ih1Var.q(false);
                d2 = ((tg4) vg4Var).e;
            } else {
                if (!(vg4Var instanceof ug4)) {
                    throw ge.e(-1677956165, ih1Var, false);
                }
                ih1Var.d0(-1677953257);
                int ordinal = ((ug4) vg4Var).a.ordinal();
                if (ordinal == 0) {
                    i3 = 2131755191;
                } else if (ordinal == 1) {
                    i3 = 2131755244;
                } else if (ordinal == 2) {
                    i3 = 2131755245;
                } else {
                    if (ordinal != 3) {
                        g24.c();
                        return;
                    }
                    i3 = 2131755243;
                }
                d2 = ho4.d(i3, ih1Var);
                ih1Var.q(false);
            }
            String str = d2;
            g53 p = b33.p(d7.g(g53Var, new qe0(f)), j2, e44.c);
            d53 d53Var = d53.a;
            if (kd5Var != null) {
                ih1Var.d0(-476711874);
                t34 t34Var = new t34(0);
                boolean h2 = ih1Var.h(y4Var) | ((i4 & 14) == 4) | ((i4 & 896) == 256);
                Object P = ih1Var.P();
                if (h2 || P == yb0.a) {
                    P = new sf3(y4Var, vg4Var, kd5Var, (byte) 6);
                    ih1Var.m0(P);
                }
                g53Var2 = e44.p(d53Var, false, str, t34Var, (zf1) P, 9);
                ih1Var.q(false);
            } else {
                ih1Var.d0(-476489573);
                ih1Var.q(false);
                g53Var2 = d53Var;
            }
            g53 C = u42.C(p.f(g53Var2), g);
            hy hyVar = g70.p;
            i33 c2 = wz.c(hyVar, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, C);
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
            b00 b00Var = b00.a;
            c(vg4Var, kd5Var, b00Var.a(d53Var, hyVar), ih1Var, ((i4 >> 3) & 112) | (i4 & 14));
            nv4.b(str, b00Var.a(d53Var, g70.v), b80.d, 0L, 0L, null, 0L, 2, false, 2, 0, iw4.a(uo.j, 0L, 0L, qe1.v, null, 0L, null, 0L, null, 0, 16777211), ih1Var, 384, 24960, 110584);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new jj1(vg4Var, j2, kd5Var, g53Var, i2);
        }
    }

    public static final void b(final jd5 jd5Var, final kd5 kd5Var, ih1 ih1Var, final int i2) {
        final int i3;
        final jd5 jd5Var2;
        final byte b2;
        ih1Var.e0(-957966634);
        int i4 = i2 | (ih1Var.f(jd5Var) ? 4 : 2) | (ih1Var.f(kd5Var) ? 32 : 16);
        if (!ih1Var.U(i4 & 1, (i4 & 19) != 18)) {
            i3 = i2;
            jd5Var2 = jd5Var;
            b2 = 1;
            ih1Var.X();
        } else {
            if (jd5Var.a.isEmpty()) {
                ih1Var.d0(1273814412);
                g53 C = u42.C(th4.c, 16.0f);
                y80 a2 = w80.a(new np(4.0f, true, new kp((byte) 0)), g70.B, ih1Var, 6);
                int hashCode = Long.hashCode(ih1Var.T);
                to3 l = ih1Var.l();
                g53 U = w70.U(ih1Var, C);
                sb0.d.getClass();
                ih1Var.g0();
                if (ih1Var.S) {
                    ih1Var.k(gl2.g0);
                } else {
                    ih1Var.p0();
                }
                lo4.d(c53.t, ih1Var, a2);
                lo4.d(c53.s, ih1Var, l);
                lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
                lo4.c(ih1Var);
                lo4.d(c53.r, ih1Var, U);
                nv4.b(ho4.d(2131755275, ih1Var), null, ((b80) c.get(0)).a, 0L, 0L, null, 0L, 0, false, 0, 0, uo.e, ih1Var, 0, 0, 131066);
                nv4.b(ho4.d(2131755239, ih1Var), null, b80.b(0.6f, ((b80) ih1Var.j(vd0.a)).a), 0L, 0L, null, 0L, 0, false, 0, 0, uo.h, ih1Var, 0, 0, 131066);
                ih1Var.q(true);
                final byte b3 = 0;
                ih1Var.q(false);
                ey3 u = ih1Var.u();
                if (u != null) {
                    u.d = new pg1(jd5Var, kd5Var, i2, b3) { // from class: ah4
                        public final /* synthetic */ byte o;
                        public final /* synthetic */ jd5 p;
                        public final /* synthetic */ kd5 q;

                        {
                            this.o = b3;
                        }

                        @Override // defpackage.pg1
                        public final Object f(Object obj, Object obj2) {
                            byte b4 = this.o;
                            t45 t45Var = t45.a;
                            kd5 kd5Var2 = this.q;
                            jd5 jd5Var3 = this.p;
                            ih1 ih1Var2 = (ih1) obj;
                            ((Integer) obj2).getClass();
                            switch (b4) {
                                case u42.s /* 0 */:
                                    bh4.b(jd5Var3, kd5Var2, ih1Var2, e44.Z(1));
                                    break;
                                default:
                                    bh4.b(jd5Var3, kd5Var2, ih1Var2, e44.Z(1));
                                    break;
                            }
                            return t45Var;
                        }
                    };
                    return;
                }
                return;
            }
            i3 = i2;
            jd5Var2 = jd5Var;
            b2 = 1;
            ih1Var.d0(1274275692);
            ih1Var.q(false);
            ux5.a(u42.C(th4.c, d), null, d7.I(952852928, new my2(jd5Var2, kd5Var, b2), ih1Var), ih1Var, 3078, 6);
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pg1(jd5Var2, kd5Var, i3, b2) { // from class: ah4
                public final /* synthetic */ byte o;
                public final /* synthetic */ jd5 p;
                public final /* synthetic */ kd5 q;

                {
                    this.o = b2;
                }

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    byte b4 = this.o;
                    t45 t45Var = t45.a;
                    kd5 kd5Var2 = this.q;
                    jd5 jd5Var3 = this.p;
                    ih1 ih1Var2 = (ih1) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case u42.s /* 0 */:
                            bh4.b(jd5Var3, kd5Var2, ih1Var2, e44.Z(1));
                            break;
                        default:
                            bh4.b(jd5Var3, kd5Var2, ih1Var2, e44.Z(1));
                            break;
                    }
                    return t45Var;
                }
            };
        }
    }

    public static final void c(vg4 vg4Var, kd5 kd5Var, g53 g53Var, ih1 ih1Var, int i2) {
        int i3;
        boolean z;
        boolean z2;
        d52 g2;
        ih1Var.e0(1651201742);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(vg4Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? ih1Var.f(kd5Var) : ih1Var.h(kd5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.f(g53Var) ? 256 : 128;
        }
        int i4 = i3;
        if (ih1Var.U(i4 & 1, (i4 & 147) != 146)) {
            boolean z3 = vg4Var instanceof ug4;
            float f2 = j;
            if (z3) {
                ih1Var.d0(690808627);
                int ordinal = ((ug4) vg4Var).a.ordinal();
                if (ordinal == 0) {
                    g2 = uf2.g();
                } else if (ordinal == 1) {
                    g2 = uf2.j();
                } else if (ordinal == 2) {
                    g2 = uf2.r();
                } else {
                    if (ordinal != 3) {
                        g24.c();
                        return;
                    }
                    g2 = (d52) uf2.h0.getValue();
                }
                r32.a(g2, null, th4.k(g53Var, f2), b80.d, ih1Var, 3120, 0);
                ih1Var.q(false);
            } else {
                if (!(vg4Var instanceof tg4)) {
                    throw ge.e(1961945716, ih1Var, false);
                }
                ih1Var.d0(691010313);
                int d0 = ((tu0) ih1Var.j(qc0.h)).d0(f2);
                boolean d2 = ((i4 & 112) == 32 || ((i4 & 64) != 0 && ih1Var.h(kd5Var))) | ((i4 & 14) == 4) | ih1Var.d(d0);
                Object P = ih1Var.P();
                if (d2 || P == yb0.a) {
                    z = false;
                    qk qkVar = new qk((Object) kd5Var, (Object) vg4Var, d0, (ne0) null, (byte) 2);
                    ih1Var.m0(qkVar);
                    P = qkVar;
                } else {
                    z = false;
                }
                int i5 = i4 << 3;
                z8 z8Var = (z8) or4.Q(null, vg4Var, kd5Var, (pg1) P, ih1Var, (i5 & 112) | 6 | (i5 & 896)).getValue();
                if (z8Var == null) {
                    ih1Var.d0(691196436);
                    ih1Var.q(z);
                    z2 = z;
                } else {
                    ih1Var.d0(691196437);
                    z2 = z;
                    o35.e(z8Var, d7.g(th4.k(g53Var, f2), q44.a(k)), null, 0.0f, null, ih1Var, 48, 248);
                    ih1Var.q(z2);
                }
                ih1Var.q(z2);
            }
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new kb((byte) 14, i2, vg4Var, kd5Var, g53Var);
        }
    }

    public static final t11 d() {
        return a;
    }
}
