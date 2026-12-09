package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ih6 {
    public static final void a(String str, long j, zf1 zf1Var, ih1 ih1Var, int i) {
        ih1 ih1Var2;
        ih1Var.e0(1503307974);
        int i2 = i | (ih1Var.f(str) ? 4 : 2) | (ih1Var.e(j) ? 32 : 16) | (ih1Var.h(zf1Var) ? 256 : 128);
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            g53 p = e44.p(b33.p(d7.g(th4.e(th4.d(d53.a, 1.0f), 50.0f), q44.a), j, e44.c), false, null, new t34(0), zf1Var, 11);
            i33 c = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, p);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            nv4.b(str, null, b80.d, 0L, 0L, null, 0L, 0, false, 0, 0, uo.e, ih1Var, (i2 & 14) | 384, 0, 131066);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new o7((Object) str, j, (Object) zf1Var, i, (byte) 5);
        }
    }

    public static final void b(bz4 bz4Var, Set set, uz4 uz4Var, bg1 bg1Var, g53 g53Var, ih1 ih1Var, int i) {
        Set set2;
        int i2;
        uz4 uz4Var2 = uz4Var;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(1541459054);
        int i3 = i | (ih1Var2.d(bz4Var.ordinal()) ? 4 : 2) | (ih1Var2.f(set) ? 32 : 16) | (ih1Var2.f(uz4Var2) ? 256 : 128) | (ih1Var2.h(bg1Var) ? 2048 : 1024) | (ih1Var2.f(g53Var) ? 16384 : 8192);
        if (ih1Var2.U(i3 & 1, (i3 & 9363) != 9362)) {
            boolean z = (i3 & 14) == 4;
            Object P = ih1Var2.P();
            g70 g70Var = yb0.a;
            if (z || P == g70Var) {
                P = r(bz4Var);
                ih1Var2.m0(P);
            }
            List list = (List) P;
            Object P2 = ih1Var2.P();
            if (P2 == g70Var) {
                P2 = ux5.x(null);
                ih1Var2.m0(P2);
            }
            w83 w83Var = (w83) P2;
            g53 p = p(g53Var, uz4Var2);
            Object P3 = ih1Var2.P();
            if (P3 == g70Var) {
                P3 = new he4(w83Var, (byte) 9);
                ih1Var2.m0(P3);
            }
            g53 F = d7.F(p, new ml((bg1) P3, (byte) 13));
            t34 t34Var = new t34(0);
            boolean z2 = (i3 & 7168) == 2048;
            Object P4 = ih1Var2.P();
            if (z2 || P4 == g70Var) {
                P4 = new uj(bg1Var, w83Var, (byte) 8);
                ih1Var2.m0(P4);
            }
            g53 p2 = e44.p(F, false, null, t34Var, (zf1) P4, 11);
            lp lpVar = x92.b;
            fy fyVar = g70.B;
            y80 a = w80.a(lpVar, fyVar, ih1Var2, 0);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            g53 U = w70.U(ih1Var2, p2);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z3 = ih1Var2.S;
            sf2 sf2Var = gl2.g0;
            if (z3) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var2, a);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var2, l);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var2, valueOf);
            lo4.c(ih1Var2);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var2, U);
            long j = bz4Var.p;
            d53 d53Var = d53.a;
            c(j, uz4Var, sv0.b(th4.d(d53Var, 1.0f), 1.05f), d7.I(223682955, new iz4(list, (byte) 0), ih1Var2), ih1Var2, ((i3 >> 3) & 112) | 3456);
            g53 C = u42.C(d53Var, 12.0f);
            y80 a2 = w80.a(lpVar, fyVar, ih1Var2, 0);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, C);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var, ih1Var2, a2);
            lo4.d(eb0Var2, ih1Var2, l2);
            ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var4, ih1Var2, U2);
            u44 a3 = t44.a(x92.a, g70.z, ih1Var2, 48);
            int hashCode3 = Long.hashCode(ih1Var2.T);
            to3 l3 = ih1Var2.l();
            g53 U3 = w70.U(ih1Var2, d53Var);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var, ih1Var2, a3);
            lo4.d(eb0Var2, ih1Var2, l3);
            ru3.u(hashCode3, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var4, ih1Var2, U3);
            nv4.b(q(bz4Var, ih1Var2), new wl2(1.0f, true), 0L, 0L, 0L, null, 0L, 0, false, 2, 0, uo.e, ih1Var2, 0, 24576, 114684);
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it = list2.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if (set.contains(((vy4) it.next()).a) && (i2 = i2 + 1) < 0) {
                        w70.f0();
                        throw null;
                    }
                }
            }
            set2 = set;
            ih1Var2 = ih1Var;
            f(i2, list.size(), bz4Var.p, uz4Var, ih1Var2, (i3 << 3) & 7168);
            uz4Var2 = uz4Var;
            ih1Var2.q(true);
            nv4.b(ho4.c(2131623948, list.size(), new Object[]{Integer.valueOf(list.size())}, ih1Var2), u42.G(d53Var, 0.0f, 2.0f, 0.0f, 0.0f, 13), uz4Var2.f, 0L, 0L, null, 0L, 0, false, 0, 0, uo.j, ih1Var2, 48, 0, 131064);
            ih1Var2.q(true);
            ih1Var2.q(true);
        } else {
            set2 = set;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new jz4(bz4Var, set2, uz4Var2, bg1Var, g53Var, i, (byte) 0);
        }
    }

    public static final void c(final long j, final uz4 uz4Var, final g53 g53Var, final ab0 ab0Var, ih1 ih1Var, final int i) {
        int i2;
        ih1Var.e0(209589695);
        if ((i & 6) == 0) {
            i2 = (ih1Var.e(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.f(uz4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.f(g53Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var.h(ab0Var) ? 2048 : 1024;
        }
        if (ih1Var.U(i2 & 1, (i2 & 1171) != 1170)) {
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32);
            Object P = ih1Var.P();
            if (z || P == yb0.a) {
                P = new cs0(j, (Object) uz4Var, (byte) 10);
                ih1Var.m0(P);
            }
            g53 p = d7.p(g53Var, (bg1) P);
            i33 c = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, p);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            ab0Var.f(ih1Var, Integer.valueOf((i2 >> 9) & 14));
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: nz4
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ih6.c(j, uz4Var, g53Var, ab0Var, (ih1) obj, e44.Z(i | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final void d(final Set set, final uz4 uz4Var, final bg1 bg1Var, final g53 g53Var, ih1 ih1Var, final int i) {
        Set set2;
        List list;
        Throwable th;
        int i2;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(1158466045);
        int i3 = i | (ih1Var2.f(set) ? 4 : 2) | (ih1Var2.f(uz4Var) ? 32 : 16) | (ih1Var2.h(bg1Var) ? 256 : 128);
        if (ih1Var2.U(i3 & 1, (i3 & 1171) != 1170)) {
            Object P = ih1Var2.P();
            Object obj = yb0.a;
            if (P == obj) {
                P = r(bz4.r);
                ih1Var2.m0(P);
            }
            List list2 = (List) P;
            if (list2.isEmpty()) {
                ey3 u = ih1Var2.u();
                if (u != null) {
                    final byte b = 0;
                    u.d = new pg1(set, uz4Var, bg1Var, g53Var, i, b) { // from class: qz4
                        public final /* synthetic */ byte o;
                        public final /* synthetic */ Set p;
                        public final /* synthetic */ uz4 q;
                        public final /* synthetic */ bg1 r;
                        public final /* synthetic */ g53 s;

                        {
                            this.o = b;
                        }

                        @Override // defpackage.pg1
                        public final Object f(Object obj2, Object obj3) {
                            byte b2 = this.o;
                            t45 t45Var = t45.a;
                            switch (b2) {
                                case u42.s /* 0 */:
                                    ((Integer) obj3).getClass();
                                    int Z = e44.Z(3073);
                                    ih6.d(this.p, this.q, this.r, this.s, (ih1) obj2, Z);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    int Z2 = e44.Z(3073);
                                    ih6.d(this.p, this.q, this.r, this.s, (ih1) obj2, Z2);
                                    break;
                            }
                            return t45Var;
                        }
                    };
                    return;
                }
                return;
            }
            Object P2 = ih1Var2.P();
            if (P2 == obj) {
                P2 = ux5.x(null);
                ih1Var2.m0(P2);
            }
            w83 w83Var = (w83) P2;
            Object P3 = ih1Var2.P();
            if (P3 == obj) {
                P3 = ru3.f(0, ih1Var2);
            }
            qm3 qm3Var = (qm3) P3;
            Boolean bool = (Boolean) ih1Var2.j(zy3.a);
            boolean booleanValue = bool.booleanValue();
            boolean g = ih1Var2.g(booleanValue) | ih1Var2.h(list2);
            Object P4 = ih1Var2.P();
            if (g || P4 == obj) {
                mg0 mg0Var = new mg0(booleanValue, list2, qm3Var, (ne0) null, (byte) 7);
                list = list2;
                th = null;
                ih1Var2.m0(mg0Var);
                P4 = mg0Var;
            } else {
                list = list2;
                th = null;
            }
            kp0.o(list, bool, (pg1) P4, ih1Var2);
            long j = bz4.r.p;
            g53 p = p(th4.d(g53Var, 1.0f), uz4Var);
            Object P5 = ih1Var2.P();
            if (P5 == obj) {
                P5 = new he4(w83Var, (byte) 11);
                ih1Var2.m0(P5);
            }
            g53 F = d7.F(p, new ml((bg1) P5, (byte) 13));
            t34 t34Var = new t34(0);
            boolean z = (i3 & 896) == 256;
            Object P6 = ih1Var2.P();
            if (z || P6 == obj) {
                P6 = new uj(bg1Var, w83Var, (byte) 10);
                ih1Var2.m0(P6);
            }
            g53 p2 = e44.p(F, false, null, t34Var, (zf1) P6, 11);
            lp lpVar = x92.b;
            fy fyVar = g70.B;
            y80 a = w80.a(lpVar, fyVar, ih1Var2, 0);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            g53 U = w70.U(ih1Var2, p2);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z2 = ih1Var2.S;
            sf2 sf2Var = gl2.g0;
            if (z2) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var2, a);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var2, l);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var2, valueOf);
            lo4.c(ih1Var2);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var2, U);
            d53 d53Var = d53.a;
            c(j, uz4Var, th4.e(th4.d(d53Var, 1.0f), 300.0f), d7.I(59183002, new dm2(list, qm3Var, (byte) 18), ih1Var2), ih1Var2, (i3 & 112) | 3456);
            g53 C = u42.C(d53Var, 16.0f);
            y80 a2 = w80.a(lpVar, fyVar, ih1Var2, 0);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, C);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var, ih1Var2, a2);
            lo4.d(eb0Var2, ih1Var2, l2);
            ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var4, ih1Var2, U2);
            String upperCase = ho4.d(2131755836, ih1Var2).toUpperCase(Locale.ROOT);
            upperCase.getClass();
            List list3 = list;
            nv4.b(upperCase, null, j, 0L, 0L, null, 0L, 0, false, 0, 0, iw4.a(uo.j, 0L, 0L, qe1.v, null, 0L, null, 0L, null, 0, 16777211), ih1Var, 0, 0, 131066);
            nv4.b(ho4.d(2131755946, ih1Var), u42.G(d53Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, iw4.a(uo.c, 0L, 0L, qe1.w, null, 0L, null, 0L, null, 0, 16777211), ih1Var, 48, 0, 131068);
            g53 G = u42.G(d53Var, 0.0f, 4.0f, 0.0f, 0.0f, 13);
            u44 a3 = t44.a(x92.a, g70.z, ih1Var, 48);
            int hashCode3 = Long.hashCode(ih1Var.T);
            to3 l3 = ih1Var.l();
            g53 U3 = w70.U(ih1Var, G);
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(sf2Var);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var, ih1Var, a3);
            lo4.d(eb0Var2, ih1Var, l3);
            ru3.u(hashCode3, ih1Var, eb0Var3, ih1Var);
            lo4.d(eb0Var4, ih1Var, U3);
            nv4.b(ho4.c(2131623948, list3.size(), new Object[]{Integer.valueOf(list3.size())}, ih1Var), new wl2(1.0f, true), uz4Var.f, 0L, 0L, null, 0L, 0, false, 0, 0, uo.h, ih1Var, 0, 0, 131064);
            List list4 = list3;
            if ((list4 instanceof Collection) && list4.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it = list4.iterator();
                int i4 = 0;
                while (it.hasNext()) {
                    if (set.contains(((vy4) it.next()).a) && (i4 = i4 + 1) < 0) {
                        w70.f0();
                        throw th;
                    }
                }
                i2 = i4;
            }
            set2 = set;
            ih1Var2 = ih1Var;
            f(i2, list3.size(), j, uz4Var, ih1Var2, (i3 << 6) & 7168);
            ge.n(ih1Var2, true, true, true);
        } else {
            set2 = set;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            final byte b2 = 1;
            final Set set3 = set2;
            u2.d = new pg1(set3, uz4Var, bg1Var, g53Var, i, b2) { // from class: qz4
                public final /* synthetic */ byte o;
                public final /* synthetic */ Set p;
                public final /* synthetic */ uz4 q;
                public final /* synthetic */ bg1 r;
                public final /* synthetic */ g53 s;

                {
                    this.o = b2;
                }

                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    byte b22 = this.o;
                    t45 t45Var = t45.a;
                    switch (b22) {
                        case u42.s /* 0 */:
                            ((Integer) obj3).getClass();
                            int Z = e44.Z(3073);
                            ih6.d(this.p, this.q, this.r, this.s, (ih1) obj2, Z);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int Z2 = e44.Z(3073);
                            ih6.d(this.p, this.q, this.r, this.s, (ih1) obj2, Z2);
                            break;
                    }
                    return t45Var;
                }
            };
        }
    }

    public static final void e(int i, int i2, long j, uz4 uz4Var, ih1 ih1Var, int i3) {
        ey3 u;
        hz4 hz4Var;
        ih1Var.e0(-1581400651);
        int i4 = i3 | (ih1Var.d(i) ? 4 : 2) | (ih1Var.d(i2) ? 32 : 16) | (ih1Var.e(j) ? 256 : 128) | (ih1Var.f(uz4Var) ? 2048 : 1024);
        if (!ih1Var.U(i4 & 1, (i4 & 1171) != 1170)) {
            ih1Var.X();
        } else {
            if (i < 2) {
                u = ih1Var.u();
                if (u != null) {
                    hz4Var = new hz4(i, i2, j, uz4Var, i3, (byte) 0);
                    u.d = hz4Var;
                }
                return;
            }
            d53 d53Var = d53.a;
            g53 E = u42.E(or4.K(th4.d(d53Var, 1.0f)), 0.0f, 10.0f, 1);
            u44 a = t44.a(x92.d, g70.y, ih1Var, 6);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, E);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, a);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            ih1Var.d0(-2048268488);
            int i5 = 0;
            while (i5 < i) {
                wz.a(b33.p(th4.k(u42.E(d53Var, 4.0f, 0.0f, 2), i5 == i2 ? 8.0f : 6.0f), i5 == i2 ? j : uz4Var.g, q44.a), ih1Var, 0);
                i5++;
            }
            ih1Var.q(false);
            ih1Var.q(true);
        }
        u = ih1Var.u();
        if (u != null) {
            hz4Var = new hz4(i, i2, j, uz4Var, i3, (byte) 1);
            u.d = hz4Var;
        }
    }

    public static final void f(final int i, final int i2, final long j, final uz4 uz4Var, ih1 ih1Var, final int i3) {
        int i4;
        uz4 uz4Var2;
        int i5;
        int i6;
        ih1 ih1Var2;
        g53 g53Var;
        ih1Var.e0(1410410113);
        if ((i3 & 6) == 0) {
            i4 = (ih1Var.d(i) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= ih1Var.d(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= ih1Var.e(j) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            uz4Var2 = uz4Var;
            i4 |= ih1Var.f(uz4Var2) ? 2048 : 1024;
        } else {
            uz4Var2 = uz4Var;
        }
        int i7 = i4;
        if (ih1Var.U(i7 & 1, (i7 & 1171) != 1170)) {
            d53 d53Var = d53.a;
            g53 k = th4.k(d53Var, 22.0f);
            boolean z = ((i7 & 14) == 4) | ((i7 & 112) == 32) | ((i7 & 7168) == 2048) | ((i7 & 896) == 256);
            Object P = ih1Var.P();
            if (z || P == yb0.a) {
                g53Var = k;
                final uz4 uz4Var3 = uz4Var2;
                bg1 bg1Var = new bg1() { // from class: oz4
                    @Override // defpackage.bg1
                    public final Object k(Object obj) {
                        int i8;
                        h01 h01Var = (h01) obj;
                        h01Var.getClass();
                        float D = h01Var.D(3.0f);
                        h01.a0(h01Var, uz4.this.g, (rh4.b(h01Var.d()) / 2.0f) - (D / 2.0f), 0L, 0.0f, new to4(D, 0.0f, 0, 0, 30), 108);
                        int i9 = i2;
                        if (i9 > 0 && (i8 = i) > 0) {
                            h01.u(h01Var, j, -90.0f, (i8 * 360.0f) / i9, false, (Float.floatToRawIntBits(r9) << 32) | (Float.floatToRawIntBits(r9) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var.d() >> 32)) - D) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) - D) & 4294967295L), new to4(D, 0.0f, 1, 0, 26), 832);
                        }
                        return t45.a;
                    }
                };
                i6 = i2;
                i5 = i;
                ih1Var.m0(bg1Var);
                P = bg1Var;
            } else {
                g53Var = k;
                i5 = i;
                i6 = i2;
            }
            g53 p = d7.p(g53Var, (bg1) P);
            i33 c = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, p);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            if (i6 <= 0 || i5 < i6) {
                ih1Var2 = ih1Var;
                ih1Var2.d0(1141417275);
                ih1Var2.q(false);
            } else {
                ih1Var.d0(1141308372);
                ih1Var2 = ih1Var;
                r32.a(uf2.e(), null, th4.k(d53Var, 12.0f), j, ih1Var2, ((i7 << 3) & 7168) | 432, 0);
                ih1Var2.q(false);
            }
            ih1Var2.q(true);
        } else {
            i5 = i;
            i6 = i2;
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            final int i8 = i5;
            final int i9 = i6;
            u.d = new pg1() { // from class: pz4
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ih6.f(i8, i9, j, uz4Var, (ih1) obj, e44.Z(i3 | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final void g(vy4 vy4Var, uz4 uz4Var, zf1 zf1Var, ih1 ih1Var, int i) {
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(237497319);
        int i2 = i | (ih1Var2.f(vy4Var) ? 4 : 2) | (ih1Var2.f(uz4Var) ? 32 : 16) | (ih1Var2.h(zf1Var) ? 256 : 128);
        if (ih1Var2.U(i2 & 1, (i2 & 147) != 146)) {
            d53 d53Var = d53.a;
            g53 D = u42.D(e44.p(th4.d(d53Var, 1.0f), false, null, new t34(0), zf1Var, 11), 16.0f, 12.0f);
            u44 a = t44.a(x92.a, g70.z, ih1Var2, 48);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            g53 U = w70.U(ih1Var2, D);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z = ih1Var2.S;
            sf2 sf2Var = gl2.g0;
            if (z) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var2, a);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var2, l);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var2, valueOf);
            lo4.c(ih1Var2);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var2, U);
            wz.a(b33.p(th4.k(d53Var, 6.0f), vy4Var.b.p, q44.a), ih1Var2, 0);
            g53 f = u42.G(d53Var, 12.0f, 0.0f, 0.0f, 0.0f, 14).f(new wl2(1.0f, true));
            y80 a2 = w80.a(x92.b, g70.B, ih1Var2, 0);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, f);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var, ih1Var2, a2);
            lo4.d(eb0Var2, ih1Var2, l2);
            ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var4, ih1Var2, U2);
            nv4.b(ho4.d(vy4Var.c, ih1Var2), null, 0L, 0L, 0L, null, 0L, 2, false, 1, 0, uo.e, ih1Var, 0, 24960, 110590);
            nv4.b(q(vy4Var.b, ih1Var), null, uz4Var.f, 0L, 0L, null, 0L, 0, false, 0, 0, uo.h, ih1Var, 0, 0, 131066);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
            r32.a((d52) uf2.l.getValue(), null, th4.k(d53Var, 18.0f), uz4Var.f, ih1Var2, 432, 0);
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new l74((byte) 9, i, vy4Var, uz4Var, zf1Var);
        }
    }

    public static final void h(String str, bg1 bg1Var, uz4 uz4Var, g53 g53Var, ih1 ih1Var, int i) {
        int i2;
        boolean z;
        String str2;
        d53 d53Var;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(1036399514);
        int i3 = i | (ih1Var2.f(str) ? 4 : 2) | (ih1Var2.h(bg1Var) ? 32 : 16) | (ih1Var2.f(uz4Var) ? 256 : 128);
        if (ih1Var2.U(i3 & 1, (i3 & 1171) != 1170)) {
            String d = ho4.d(2131755904, ih1Var2);
            g53 E = u42.E(b33.p(d7.g(th4.e(th4.d(g53Var, 1.0f), 36.0f), new qe0(10.0f)), uz4Var.g, e44.c), 8.0f, 0.0f, 2);
            u44 a = t44.a(x92.a, g70.z, ih1Var2, 48);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            g53 U = w70.U(ih1Var2, E);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z2 = ih1Var2.S;
            sf2 sf2Var = gl2.g0;
            if (z2) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var2, a);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var2, l);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var2, valueOf);
            lo4.c(ih1Var2);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var2, U);
            d52 m = uf2.m();
            long j = uz4Var.f;
            d53 d53Var2 = d53.a;
            r32.a(m, null, th4.k(d53Var2, 18.0f), j, ih1Var2, 432, 0);
            g53 G = u42.G(new wl2(1.0f, true), 6.0f, 0.0f, 0.0f, 0.0f, 14);
            i33 c = wz.c(g70.p, false);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, G);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var, ih1Var2, c);
            lo4.d(eb0Var2, ih1Var2, l2);
            ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var4, ih1Var2, U2);
            if (str.length() == 0) {
                ih1Var2.d0(-1061421066);
                str2 = d;
                i2 = i3;
                d53Var = d53Var2;
                z = false;
                nv4.b(str2, null, uz4Var.f, 0L, 0L, null, 0L, 0, false, 0, 0, uo.f, ih1Var, 0, 0, 131066);
                ih1Var2 = ih1Var;
            } else {
                i2 = i3;
                z = false;
                str2 = d;
                d53Var = d53Var2;
                ih1Var2.d0(-1061363406);
            }
            ih1Var2.q(z);
            iw4 a2 = iw4.a(uo.f, uz4Var.e, 0L, null, null, 0L, null, 0L, null, 0, 16777214);
            ck4 ck4Var = new ck4(uz4Var.e);
            g53 d2 = th4.d(d53Var, 1.0f);
            boolean f = ih1Var2.f(str2);
            Object P = ih1Var2.P();
            if (f || P == yb0.a) {
                P = new ab2(str2, (byte) 14);
                ih1Var2.m0(P);
            }
            qx.b(str, bg1Var, va4.b(d2, z, (bg1) P), false, a2, null, null, true, 0, 0, null, null, ck4Var, null, ih1Var, (i2 & 14) | 100663296 | (i2 & 112));
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new px4(str, bg1Var, uz4Var, g53Var, i, (byte) 3);
        }
    }

    public static final void i(final vy4 vy4Var, final boolean z, final uz4 uz4Var, final boolean z2, final pg1 pg1Var, final bg1 bg1Var, ih1 ih1Var, int i) {
        ih1Var.e0(-760379511);
        int i2 = i | (ih1Var.f(vy4Var) ? 4 : 2) | (ih1Var.g(z) ? 32 : 16) | (ih1Var.f(uz4Var) ? 256 : 128) | (ih1Var.g(z2) ? 2048 : 1024) | (ih1Var.h(pg1Var) ? 16384 : 8192) | (ih1Var.h(bg1Var) ? 131072 : 65536);
        if (ih1Var.U(i2 & 1, (74899 & i2) != 74898)) {
            final long j = vy4Var.b.p;
            c81 c81Var = th4.c;
            gk3 gk3Var = new gk3(16.0f, 16.0f, 16.0f, 16.0f);
            boolean e = ((i2 & 14) == 4) | ((i2 & 896) == 256) | ih1Var.e(j) | ((i2 & 7168) == 2048) | ((458752 & i2) == 131072) | ((57344 & i2) == 16384) | ((i2 & 112) == 32);
            Object P = ih1Var.P();
            if (e || P == yb0.a) {
                bg1 bg1Var2 = new bg1() { // from class: lz4
                    @Override // defpackage.bg1
                    public final Object k(Object obj) {
                        ro2 ro2Var = (ro2) obj;
                        ro2Var.getClass();
                        long j2 = j;
                        uz4 uz4Var2 = uz4Var;
                        vy4 vy4Var2 = vy4.this;
                        ro2.c0(ro2Var, null, new ab0(-276614508, true, new k74(j2, uz4Var2, vy4Var2, z2)), 3);
                        ro2.c0(ro2Var, null, new ab0(1707530493, true, new as1((byte) 1, j2, vy4Var2, uz4Var2)), 3);
                        ro2Var.d0(vy4Var2.e.size(), null, xa.x, new ab0(-1973584725, true, new z50(j2, vy4Var2, (byte) 1)));
                        ro2.c0(ro2Var, null, new ab0(670413916, true, new ix2(vy4Var2, j2, bg1Var, pg1Var, z)), 3);
                        return t45.a;
                    }
                };
                ih1Var.m0(bg1Var2);
                P = bg1Var2;
            }
            f27.a(390, 506, null, null, null, (bg1) P, ih1Var, null, c81Var, null, gk3Var, false);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new vv1(vy4Var, z, uz4Var, z2, pg1Var, bg1Var, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v0, types: [ih1] */
    /* JADX WARN: Type inference failed for: r2v39, types: [tg3] */
    public static final void j(Set set, pg1 pg1Var, zf1 zf1Var, bg1 bg1Var, g53 g53Var, bz4 bz4Var, ih1 ih1Var, int i) {
        zf1 zf1Var2;
        g53 g53Var2;
        set.getClass();
        pg1Var.getClass();
        zf1Var.getClass();
        bg1Var.getClass();
        ih1Var.e0(788689469);
        int i2 = i | (ih1Var.f(set) ? 4 : 2) | (ih1Var.h(pg1Var) ? 32 : 16) | (ih1Var.h(bg1Var) ? 2048 : 1024) | 24576 | (ih1Var.d(bz4Var == null ? -1 : bz4Var.ordinal()) ? 131072 : 65536);
        if (ih1Var.U(i2 & 1, (74899 & i2) != 74898)) {
            y4 y4Var = (y4) ih1Var.j(g5.a);
            boolean h = ((i2 & 458752) == 131072) | ih1Var.h(y4Var);
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (h || P == obj) {
                P = new fj2(y4Var, bz4Var, r9, (byte) 13);
                ih1Var.m0(P);
            }
            kp0.n((pg1) P, ih1Var, t45.a);
            float H = x92.H(((o80) ih1Var.j(p80.a)).n);
            ri1 ri1Var = ri1.q;
            boolean z = ((H > 0.5f ? 1 : (H == 0.5f ? 0 : -1)) < 0 ? ri1Var : ri1.p) == ri1Var;
            boolean g = ih1Var.g(z);
            Object P2 = ih1Var.P();
            if (g || P2 == obj) {
                P2 = new uz4(z);
                ih1Var.m0(P2);
            }
            uz4 uz4Var = (uz4) P2;
            Object P3 = ih1Var.P();
            if (P3 == obj) {
                P3 = ux5.x(bz4Var != null ? new tg3(bz4Var, null, null) : null);
                ih1Var.m0(P3);
            }
            w83 w83Var = (w83) P3;
            Object P4 = ih1Var.P();
            if (P4 == obj) {
                P4 = u42.a(bz4Var != null ? 1.0f : 0.0f);
                ih1Var.m0(P4);
            }
            re reVar = (re) P4;
            boolean booleanValue = ((Boolean) ih1Var.j(zy3.a)).booleanValue();
            Object P5 = ih1Var.P();
            if (P5 == obj) {
                P5 = kp0.y(ih1Var);
                ih1Var.m0(P5);
            }
            ai0 ai0Var = (ai0) P5;
            boolean h2 = ih1Var.h(ai0Var) | ih1Var.g(booleanValue) | ih1Var.h(reVar);
            Object P6 = ih1Var.P();
            if (h2 || P6 == obj) {
                P6 = new lx2(ai0Var, booleanValue, reVar, w83Var);
                ih1Var.m0(P6);
            }
            zf1 zf1Var3 = (zf1) P6;
            boolean f = ih1Var.f(zf1Var3);
            Object P7 = ih1Var.P();
            if (f || P7 == obj) {
                zf1Var2 = zf1Var;
                P7 = new fm(zf1Var3, zf1Var2, w83Var, (byte) 1);
                ih1Var.m0(P7);
            } else {
                zf1Var2 = zf1Var;
            }
            n63.a(false, (zf1) P7, ih1Var, 0, 1);
            b33.a(vd0.a.a(new b80(uz4Var.e)), d7.I(-900385411, new i12(y4Var, reVar, ai0Var, zf1Var3, bg1Var, pg1Var, w83Var, uz4Var, set, booleanValue), ih1Var), ih1Var, 56);
            g53Var2 = d53.a;
        } else {
            zf1Var2 = zf1Var;
            ih1Var.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new vf0(set, pg1Var, zf1Var2, bg1Var, g53Var2, bz4Var, i);
        }
    }

    public static final void k(Set set, uz4 uz4Var, boolean z, qg1 qg1Var, ih1 ih1Var, int i) {
        Iterator it;
        Map map;
        boolean z2;
        ih1Var.e0(-1915294263);
        int i2 = i | (ih1Var.f(set) ? 4 : 2) | (ih1Var.f(uz4Var) ? 32 : 16) | (ih1Var.g(z) ? 256 : 128) | (ih1Var.h(qg1Var) ? 2048 : 1024);
        boolean z3 = false;
        if (ih1Var.U(i2 & 1, (i2 & 1171) != 1170)) {
            Object obj = (kc1) ih1Var.j(qc0.i);
            Object obj2 = (yj4) ih1Var.j(qc0.q);
            boolean h = ((i2 & 7168) == 2048) | ih1Var.h(obj) | ih1Var.f(obj2);
            Object P = ih1Var.P();
            Object obj3 = yb0.a;
            if (h || P == obj3) {
                P = new hk1(obj, obj2, qg1Var, (byte) 13);
                ih1Var.m0(P);
            }
            qg1 qg1Var2 = (qg1) P;
            Object[] objArr = new Object[0];
            Object P2 = ih1Var.P();
            if (P2 == obj3) {
                P2 = new sr3((byte) 19);
                ih1Var.m0(P2);
            }
            w83 w83Var = (w83) ux5.C(objArr, (zf1) P2, ih1Var, 48);
            Object[] objArr2 = new Object[0];
            Object P3 = ih1Var.P();
            if (P3 == obj3) {
                P3 = new sr3((byte) 20);
                ih1Var.m0(P3);
            }
            w83 w83Var2 = (w83) ux5.C(objArr2, (zf1) P3, ih1Var, 48);
            y4 y4Var = (y4) ih1Var.j(g5.a);
            List list = tz4.a;
            ih1Var.d0(-1884386935);
            List<vy4> list2 = list;
            ArrayList arrayList = new ArrayList(w70.s(list2, 10));
            for (vy4 vy4Var : list2) {
                int i3 = i2;
                arrayList.add(ho4.d(vy4Var.c, ih1Var) + " " + ho4.d(vy4Var.d, ih1Var) + " " + q(vy4Var.b, ih1Var));
                z3 = false;
                i2 = i3;
            }
            int i4 = i2;
            ih1Var.q(z3);
            boolean f = ih1Var.f(arrayList);
            Object P4 = ih1Var.P();
            if (f || P4 == obj3) {
                ArrayList arrayList2 = new ArrayList(w70.s(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((vy4) it2.next()).a);
                }
                P4 = v23.b0(v70.R0(arrayList2, arrayList));
                ih1Var.m0(P4);
            }
            Map map2 = (Map) P4;
            boolean f2 = ih1Var.f((String) w83Var.getValue()) | ih1Var.f(map2);
            Object P5 = ih1Var.P();
            if (f2 || P5 == obj3) {
                String lowerCase = ((String) w83Var.getValue()).toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                List K = ko4.K(lowerCase, new char[]{' '}, 6);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : K) {
                    if (!ko4.C((String) obj4)) {
                        arrayList3.add(obj4);
                    }
                }
                if (arrayList3.isEmpty()) {
                    P5 = s31.o;
                } else {
                    List list3 = tz4.a;
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        String str = (String) map2.get(((vy4) next).a);
                        if (str == null) {
                            str = "";
                        }
                        String lowerCase2 = str.toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                        if (arrayList3.isEmpty()) {
                            it = it3;
                        } else {
                            int size = arrayList3.size();
                            it = it3;
                            int i5 = 0;
                            while (i5 < size) {
                                Object obj5 = arrayList3.get(i5);
                                int i6 = i5 + 1;
                                String str2 = (String) obj5;
                                map = map2;
                                if (!ko4.t(lowerCase2, str2, false)) {
                                    break;
                                }
                                map2 = map;
                                i5 = i6;
                            }
                        }
                        map = map2;
                        arrayList4.add(next);
                        it3 = it;
                        map2 = map;
                    }
                    P5 = arrayList4;
                }
                ih1Var.m0(P5);
            }
            List list4 = (List) P5;
            c81 c81Var = th4.c;
            g53 g53Var = d53.a;
            if (z) {
                ih1Var.d0(1943215360);
                Object P6 = ih1Var.P();
                if (P6 == obj3) {
                    P6 = new gv4((byte) 6);
                    ih1Var.m0(P6);
                }
                g53Var = va4.a(g53Var, (bg1) P6);
                z2 = false;
            } else {
                z2 = false;
                ih1Var.d0(1943216273);
            }
            ih1Var.q(z2);
            g53 f3 = c81Var.f(g53Var);
            gk3 c = u42.c(0.0f, 40.0f, 7);
            boolean f4 = ih1Var.f(w83Var) | ih1Var.f(w83Var2) | ih1Var.h(y4Var) | ((i4 & 112) == 32 ? true : z2) | ih1Var.h(list4) | ih1Var.f(qg1Var2) | ((i4 & 14) != 4 ? z2 : true);
            Object P7 = ih1Var.P();
            if (f4 || P7 == obj3) {
                Object li1Var = new li1(list4, w83Var, w83Var2, y4Var, uz4Var, qg1Var2, set);
                ih1Var.m0(li1Var);
                P7 = li1Var;
            }
            f27.a(384, 506, null, null, null, (bg1) P7, ih1Var, null, f3, null, c, false);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new ll0((Object) set, (Object) uz4Var, z, (Object) qg1Var, i, (byte) 9);
        }
    }

    public static final void l(bz4 bz4Var, String str, final Set set, final uz4 uz4Var, zf1 zf1Var, zf1 zf1Var2, final pg1 pg1Var, final bg1 bg1Var, ih1 ih1Var, int i) {
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-598937493);
        int i2 = i | (ih1Var2.d(bz4Var.ordinal()) ? 4 : 2) | (ih1Var2.f(str) ? 32 : 16) | (ih1Var2.f(set) ? 256 : 128) | (ih1Var2.f(uz4Var) ? 2048 : 1024) | (ih1Var2.h(zf1Var) ? 16384 : 8192) | (ih1Var2.h(zf1Var2) ? 131072 : 65536) | (ih1Var2.h(pg1Var) ? 1048576 : 524288) | (ih1Var2.h(bg1Var) ? 8388608 : 4194304);
        if (ih1Var2.U(i2 & 1, (4793491 & i2) != 4793490)) {
            boolean z = (i2 & 14) == 4;
            Object P = ih1Var2.P();
            Object obj = yb0.a;
            if (z || P == obj) {
                P = r(bz4Var);
                ih1Var2.m0(P);
            }
            final List list = (List) P;
            Iterator it = list.iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                } else if (x92.j(((vy4) it.next()).a, str)) {
                    break;
                } else {
                    i3++;
                }
            }
            int i4 = i3 < 0 ? 0 : i3;
            boolean h = ih1Var2.h(list);
            Object P2 = ih1Var2.P();
            if (h || P2 == obj) {
                P2 = new iq0(list, (byte) 1);
                ih1Var2.m0(P2);
            }
            final jq0 b = wl3.b(i4, (zf1) P2, ih1Var2, 2);
            kl3 kl3Var = b.d;
            y4 y4Var = (y4) ih1Var2.j(g5.a);
            boolean f = ih1Var2.f(b) | ih1Var2.h(list) | ih1Var2.h(y4Var);
            Object P3 = ih1Var2.P();
            if (f || P3 == obj) {
                P3 = new oj4(b, list, y4Var, null, (byte) 7);
                ih1Var2.m0(P3);
            }
            kp0.o(b, list, (pg1) P3, ih1Var2);
            c81 c81Var = th4.c;
            boolean z2 = (57344 & i2) == 16384;
            Object P4 = ih1Var2.P();
            if (z2 || P4 == obj) {
                P4 = new eg3(zf1Var, (byte) 11);
                ih1Var2.m0(P4);
            }
            g53 C = n63.C(c81Var, (bg1) P4);
            lp lpVar = x92.b;
            y80 a = w80.a(lpVar, g70.B, ih1Var2, 0);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            g53 U = w70.U(ih1Var2, C);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z3 = ih1Var2.S;
            sf2 sf2Var = gl2.g0;
            if (z3) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var2, a);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var2, l);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var2, valueOf);
            lo4.c(ih1Var2);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var2, U);
            d53 d53Var = d53.a;
            g53 e = th4.e(or4.e0(th4.d(d53Var, 1.0f)), 52.0f);
            i33 c = wz.c(g70.p, false);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, e);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var, ih1Var2, c);
            lo4.d(eb0Var2, ih1Var2, l2);
            ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var4, ih1Var2, U2);
            hy hyVar = g70.s;
            b00 b00Var = b00.a;
            g53 p = e44.p(b33.p(d7.g(th4.k(u42.G(b00Var.a(d53Var, hyVar), 16.0f, 0.0f, 0.0f, 0.0f, 14), 44.0f), q44.a), uz4Var.g, e44.c), false, null, new t34(0), zf1Var2, 11);
            hy hyVar2 = g70.t;
            i33 c2 = wz.c(hyVar2, false);
            int hashCode3 = Long.hashCode(ih1Var2.T);
            to3 l3 = ih1Var2.l();
            g53 U3 = w70.U(ih1Var2, p);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var, ih1Var2, c2);
            lo4.d(eb0Var2, ih1Var2, l3);
            ru3.u(hashCode3, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var4, ih1Var2, U3);
            r32.a((d52) uf2.k.getValue(), ho4.d(2131755778, ih1Var2), th4.k(d53Var, 18.0f), 0L, ih1Var2, 384, 8);
            ih1Var2.q(true);
            g53 a2 = b00Var.a(d53Var, hyVar2);
            y80 a3 = w80.a(lpVar, g70.C, ih1Var2, 48);
            int hashCode4 = Long.hashCode(ih1Var2.T);
            to3 l4 = ih1Var2.l();
            g53 U4 = w70.U(ih1Var2, a2);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var, ih1Var2, a3);
            lo4.d(eb0Var2, ih1Var2, l4);
            ru3.u(hashCode4, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var4, ih1Var2, U4);
            String q = q(bz4Var, ih1Var2);
            iw4 iw4Var = uo.e;
            Object P5 = ih1Var2.P();
            if (P5 == obj) {
                P5 = new gv4((byte) 7);
                ih1Var2.m0(P5);
            }
            nv4.b(q, va4.b(d53Var, false, (bg1) P5), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, iw4Var, ih1Var2, 0, 0, 131068);
            nv4.b(ho4.e(2131755892, new Object[]{Integer.valueOf(kl3Var.b.h() + 1), Integer.valueOf(list.size())}, ih1Var2), null, uz4Var.f, 0L, 0L, null, 0L, 0, false, 0, 0, uo.k, ih1Var, 0, 0, 131066);
            ih1Var.q(true);
            ih1Var.q(true);
            o35.c(b, new wl2(1.0f, true), null, null, 0, null, null, false, null, null, null, null, d7.I(145394722, new rg1() { // from class: fz4
                @Override // defpackage.rg1
                public final Object n(Object obj2, Object obj3, Object obj4, Object obj5) {
                    int intValue = ((Integer) obj3).intValue();
                    ih1 ih1Var3 = (ih1) obj4;
                    int intValue2 = ((Integer) obj5).intValue();
                    ((jl3) obj2).getClass();
                    if ((intValue2 & 48) == 0) {
                        intValue2 |= ih1Var3.d(intValue) ? 32 : 16;
                    }
                    if (ih1Var3.U(intValue2 & 1, (intValue2 & 145) != 144)) {
                        List list2 = list;
                        ih6.i((vy4) list2.get(intValue), set.contains(((vy4) list2.get(intValue)).a), uz4Var, b.d.b.h() == intValue, pg1Var, bg1Var, ih1Var3, 0);
                    } else {
                        ih1Var3.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, 0, 16380);
            ih1Var2 = ih1Var;
            e(list.size(), kl3Var.b.h(), bz4Var.p, uz4Var, ih1Var2, i2 & 7168);
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new uj1(bz4Var, str, set, uz4Var, zf1Var, zf1Var2, pg1Var, bg1Var, i, (byte) 4);
        }
    }

    public static final void m(bz4 bz4Var, Set set, uz4 uz4Var, bg1 bg1Var, g53 g53Var, ih1 ih1Var, int i) {
        ey3 u;
        jz4 jz4Var;
        int i2;
        int i3;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-1518836381);
        int i4 = i | (ih1Var2.f(set) ? 32 : 16) | (ih1Var2.f(uz4Var) ? 256 : 128) | (ih1Var2.h(bg1Var) ? 2048 : 1024);
        if (ih1Var2.U(i4 & 1, (i4 & 9363) != 9362)) {
            Object P = ih1Var2.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = r(bz4Var);
                ih1Var2.m0(P);
            }
            List list = (List) P;
            if (list.isEmpty()) {
                u = ih1Var2.u();
                if (u != null) {
                    jz4Var = new jz4(bz4Var, set, uz4Var, bg1Var, g53Var, i, (byte) 1);
                    u.d = jz4Var;
                }
                return;
            }
            Object P2 = ih1Var2.P();
            if (P2 == g70Var) {
                P2 = ux5.x(null);
                ih1Var2.m0(P2);
            }
            w83 w83Var = (w83) P2;
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it = list2.iterator();
                int i5 = 0;
                while (it.hasNext()) {
                    if (set.contains(((vy4) it.next()).a) && (i5 = i5 + 1) < 0) {
                        w70.f0();
                        throw null;
                    }
                }
                i2 = i5;
            }
            g53 p = p(th4.e(th4.d(g53Var, 1.0f), 168.0f), uz4Var);
            Object P3 = ih1Var2.P();
            if (P3 == g70Var) {
                P3 = new he4(w83Var, (byte) 10);
                ih1Var2.m0(P3);
            }
            g53 F = d7.F(p, new ml((bg1) P3, (byte) 13));
            t34 t34Var = new t34(0);
            boolean z = (i4 & 7168) == 2048;
            Object P4 = ih1Var2.P();
            if (z || P4 == g70Var) {
                P4 = new uj(bg1Var, w83Var, (byte) 9);
                ih1Var2.m0(P4);
            }
            g53 p2 = e44.p(F, false, null, t34Var, (zf1) P4, 11);
            rx0 rx0Var = x92.a;
            u44 a = t44.a(rx0Var, g70.y, ih1Var2, 0);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            g53 U = w70.U(ih1Var2, p2);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z2 = ih1Var2.S;
            sf2 sf2Var = gl2.g0;
            if (z2) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var2, a);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var2, l);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var2, valueOf);
            lo4.c(ih1Var2);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var2, U);
            long j = bz4Var.p;
            d53 d53Var = d53.a;
            c(j, uz4Var, th4.m(d53Var, 132.0f).f(th4.c), d7.I(-2147017646, new iz4(list, (byte) 1), ih1Var2), ih1Var2, ((i4 >> 3) & 112) | 3456);
            g53 C = u42.C(new wl2(1.0f, true), 16.0f);
            y80 a2 = w80.a(x92.d, g70.B, ih1Var2, 6);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, C);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var, ih1Var2, a2);
            lo4.d(eb0Var2, ih1Var2, l2);
            ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var4, ih1Var2, U2);
            nv4.b(q(bz4Var, ih1Var2), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, iw4.a(uo.d, 0L, 0L, qe1.w, null, 0L, null, 0L, null, 0, 16777211), ih1Var, 0, 0, 131070);
            switch (bz4Var.ordinal()) {
                case u42.s /* 0 */:
                    i3 = 2131755800;
                    break;
                case 1:
                    i3 = 2131755812;
                    break;
                case su3.FLOAT_FIELD_NUMBER /* 2 */:
                    i3 = 2131755802;
                    break;
                case su3.INTEGER_FIELD_NUMBER /* 3 */:
                    i3 = 2131755798;
                    break;
                case su3.LONG_FIELD_NUMBER /* 4 */:
                    i3 = 2131755804;
                    break;
                case 5:
                    i3 = 2131755794;
                    break;
                case 6:
                    i3 = 2131755810;
                    break;
                case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                    i3 = 2131755814;
                    break;
                case su3.BYTES_FIELD_NUMBER /* 8 */:
                    i3 = 2131755796;
                    break;
                case 9:
                    i3 = 2131755808;
                    break;
                case 10:
                    i3 = 2131755806;
                    break;
                default:
                    g24.c();
                    return;
            }
            nv4.b(ho4.d(i3, ih1Var), u42.G(d53Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), uz4Var.f, 0L, 0L, null, 0L, 0, false, 0, 0, uo.h, ih1Var, 48, 0, 131064);
            g53 G = u42.G(d53Var, 0.0f, 12.0f, 0.0f, 0.0f, 13);
            u44 a3 = t44.a(rx0Var, g70.z, ih1Var, 48);
            int hashCode3 = Long.hashCode(ih1Var.T);
            to3 l3 = ih1Var.l();
            g53 U3 = w70.U(ih1Var, G);
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(sf2Var);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var, ih1Var, a3);
            lo4.d(eb0Var2, ih1Var, l3);
            ru3.u(hashCode3, ih1Var, eb0Var3, ih1Var);
            lo4.d(eb0Var4, ih1Var, U3);
            int i6 = i2;
            f(i6, list.size(), bz4Var.p, uz4Var, ih1Var, (i4 << 3) & 7168);
            nv4.b(ho4.e(2131755897, new Object[]{Integer.valueOf(i6), Integer.valueOf(list.size())}, ih1Var), u42.G(d53Var, 12.0f, 0.0f, 0.0f, 0.0f, 14), uz4Var.f, 0L, 0L, null, 0L, 0, false, 0, 0, uo.j, ih1Var, 48, 0, 131064);
            ih1Var2 = ih1Var;
            ge.n(ih1Var2, true, true, true);
        } else {
            ih1Var2.X();
        }
        u = ih1Var2.u();
        if (u != null) {
            jz4Var = new jz4(bz4Var, set, uz4Var, bg1Var, g53Var, i, (byte) 2);
            u.d = jz4Var;
        }
    }

    public static final void n(vy3 vy3Var, vy3 vy3Var2, zf1 zf1Var, uz4 uz4Var, ab0 ab0Var, ih1 ih1Var, int i) {
        ab0 ab0Var2;
        ih1Var.e0(709216253);
        int i2 = i | (ih1Var.f(vy3Var) ? 4 : 2) | (ih1Var.f(vy3Var2) ? 32 : 16) | (ih1Var.h(zf1Var) ? 256 : 128) | (ih1Var.f(uz4Var) ? 2048 : 1024);
        if (ih1Var.U(i2 & 1, (i2 & 9363) != 9362)) {
            tu0 tu0Var = (tu0) ih1Var.j(qc0.h);
            vy3 h = vy3Var == null ? o35.h(((vy3Var2.c - vy3Var2.a) * 0.2f) / 2.0f, vy3Var2.c()) : vy3Var;
            boolean f = ((i2 & 14) == 4) | ((i2 & 112) == 32) | ((i2 & 896) == 256) | ih1Var.f(h) | ih1Var.f(tu0Var);
            Object P = ih1Var.P();
            if (f || P == yb0.a) {
                tt0 tt0Var = new tt0(zf1Var, h, vy3Var2, tu0Var, vy3Var, (byte) 7);
                ih1Var.m0(tt0Var);
                P = tt0Var;
            }
            g53 p = b33.p(u42.z(d53.a, (qg1) P), uz4Var.b, e44.c);
            i33 c = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, p);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            ab0Var2 = ab0Var;
            ab0Var2.f(ih1Var, 6);
            ih1Var.q(true);
        } else {
            ab0Var2 = ab0Var;
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new nl(vy3Var, vy3Var2, zf1Var, uz4Var, ab0Var2, i, (byte) 15);
        }
    }

    public static final Object o(t67 t67Var, j82 j82Var) {
        if (!t67Var.i()) {
            x30 x30Var = new x30(1, n63.E(j82Var));
            x30Var.u();
            t67Var.a(jw0.p, new b34(x30Var));
            return x30Var.t();
        }
        Exception g = t67Var.g();
        if (g != null) {
            throw g;
        }
        if (!t67Var.d) {
            return t67Var.h();
        }
        throw new CancellationException("Task " + t67Var + " was cancelled normally.");
    }

    public static final g53 p(g53 g53Var, uz4 uz4Var) {
        return zo6.a(b33.p(d7.g(g53Var, new qe0(26.0f)), uz4Var.c, e44.c), 0.5f, uz4Var.d, new qe0(26.0f));
    }

    public static final String q(bz4 bz4Var, ih1 ih1Var) {
        int i;
        bz4Var.getClass();
        switch (bz4Var.ordinal()) {
            case u42.s /* 0 */:
                i = 2131755799;
                break;
            case 1:
                i = 2131755811;
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                i = 2131755801;
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                i = 2131755797;
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                i = 2131755803;
                break;
            case 5:
                i = 2131755793;
                break;
            case 6:
                i = 2131755809;
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                i = 2131755813;
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                i = 2131755795;
                break;
            case 9:
                i = 2131755807;
                break;
            case 10:
                i = 2131755805;
                break;
            default:
                g24.c();
                return null;
        }
        return ho4.d(i, ih1Var);
    }

    public static final ArrayList r(bz4 bz4Var) {
        bz4Var.getClass();
        bz4 bz4Var2 = bz4.r;
        if (bz4Var == bz4Var2) {
            List list = tz4.a;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((vy4) obj).h) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        List list2 = tz4.a;
        if (bz4Var == bz4Var2) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (((vy4) obj2).h) {
                    arrayList2.add(obj2);
                }
            }
            return arrayList2;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list2) {
            if (((vy4) obj3).b == bz4Var) {
                arrayList3.add(obj3);
            }
        }
        return arrayList3;
    }
}
