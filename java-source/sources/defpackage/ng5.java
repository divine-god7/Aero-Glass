package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class ng5 {
    public static final t11 a = new t11(new ut2((byte) 23), (byte) 1);
    public static final float b = 12.0f;
    public static final lm4 c = or4.c0(0.6f, 500.0f, null, 4);
    public static final lm4 d = or4.c0(0.8f, 400.0f, null, 4);

    public static final void a(a01 a01Var, yy0 yy0Var, long j, zf1 zf1Var, si1 si1Var, s32 s32Var, float f, zz0 zz0Var, ih1 ih1Var, int i) {
        int i2;
        yy0 yy0Var2;
        ih1 ih1Var2;
        Object mg0Var;
        int i3;
        re reVar;
        long floatToRawIntBits;
        int i4;
        int i5;
        ed5 ed5Var;
        a01Var.getClass();
        zf1Var.getClass();
        s32Var.getClass();
        ih1Var.e0(1839632392);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(a01Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.f(yy0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.e(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var.h(zf1Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ih1Var.f(si1Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ih1Var.f(s32Var) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= ih1Var.c(f) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= ih1Var.f(zz0Var) ? 8388608 : 4194304;
        }
        if (ih1Var.U(i2 & 1, (i2 & 4793491) != 4793490)) {
            boolean booleanValue = ((Boolean) ih1Var.j(zy3.a)).booleanValue();
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (P == obj) {
                P = u42.a(booleanValue ? 1.12f : 1.0f);
                ih1Var.m0(P);
            }
            re reVar2 = (re) P;
            boolean h = ih1Var.h(reVar2);
            Object P2 = ih1Var.P();
            ne0 ne0Var = null;
            if (h || P2 == obj) {
                P2 = new ty2(reVar2, ne0Var, (byte) 4);
                ih1Var.m0(P2);
            }
            kp0.n((pg1) P2, ih1Var, t45.a);
            Object P3 = ih1Var.P();
            if (P3 == obj) {
                P3 = u42.a(0.0f);
                ih1Var.m0(P3);
            }
            re reVar3 = (re) P3;
            Long c2 = a01Var.c();
            int i6 = i2 & 14;
            boolean h2 = ih1Var.h(reVar3) | (i6 == 4) | ih1Var.g(booleanValue);
            Object P4 = ih1Var.P();
            if (h2 || P4 == obj) {
                i3 = i6;
                mg0Var = new mg0((Object) reVar3, (Object) a01Var, booleanValue, (ne0) null, (byte) 9);
                reVar = reVar3;
                ih1Var.m0(mg0Var);
            } else {
                mg0Var = P4;
                i3 = i6;
                reVar = reVar3;
            }
            kp0.n((pg1) mg0Var, ih1Var, c2);
            tu0 tu0Var = (tu0) ih1Var.j(qc0.h);
            ed5 ed5Var2 = (ed5) zz0Var.e.get(Long.valueOf(a01Var.e().getId()));
            if (ed5Var2 != null) {
                floatToRawIntBits = ed5Var2.a.e();
            } else {
                float D = tu0Var.D(f);
                floatToRawIntBits = (Float.floatToRawIntBits(tu0Var.D(f)) & 4294967295L) | (Float.floatToRawIntBits(D) << 32);
            }
            long j2 = floatToRawIntBits;
            int i7 = i2 & 112;
            boolean h3 = (i3 == 4) | ((i2 & 7168) == 2048) | (i7 == 32) | ((i2 & 896) == 256) | ((29360128 & i2) == 8388608) | ih1Var.h(reVar) | ih1Var.e(j2);
            Object P5 = ih1Var.P();
            if (h3 || P5 == obj) {
                i4 = i2;
                i5 = i7;
                ed5Var = ed5Var2;
                Object p95Var = new p95(yy0Var, zf1Var, j, a01Var, reVar, j2, zz0Var);
                yy0Var2 = yy0Var;
                ih1Var.m0(p95Var);
                P5 = p95Var;
            } else {
                yy0Var2 = yy0Var;
                i4 = i2;
                i5 = i7;
                ed5Var = ed5Var2;
            }
            d53 d53Var = d53.a;
            g53 V = kp0.V(ux5.y(d53Var, (bg1) P5), "homeDragged");
            boolean h4 = ih1Var.h(reVar2) | (i5 == 32);
            Object P6 = ih1Var.P();
            if (h4 || P6 == obj) {
                P6 = new le4(reVar2, yy0Var2, (byte) 14);
                ih1Var.m0(P6);
            }
            g53 C = n63.C(V, (bg1) P6);
            i33 c3 = wz.c(g70.p, false);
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
            lo4.d(c53.t, ih1Var, c3);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            if (ed5Var != null) {
                ih1Var.d0(1216643612);
                long A = tu0Var.A(ed5Var.a.e());
                c81 c81Var = th4.a;
                g53 l2 = th4.l(d53Var, iy0.b(A), iy0.a(A));
                boolean h5 = ih1Var.h(ed5Var);
                Object P7 = ih1Var.P();
                if (h5 || P7 == obj) {
                    P7 = new h05(ed5Var, (byte) 1);
                    ih1Var.m0(P7);
                }
                wz.a(d7.p(l2, (bg1) P7), ih1Var, 0);
                ih1Var.q(false);
                ih1Var2 = ih1Var;
            } else {
                ih1Var.d0(1216778586);
                ih1Var2 = ih1Var;
                li5.k(a01Var.e(), si1Var, s32Var, f, null, null, ih1Var2, (i4 >> 9) & 8176, 48);
                ih1Var2.q(false);
            }
            ih1Var2.q(true);
        } else {
            yy0Var2 = yy0Var;
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new ff0(a01Var, yy0Var2, j, zf1Var, si1Var, s32Var, f, zz0Var, i);
        }
    }

    public static final void b(a01 a01Var, zz0 zz0Var, si1 si1Var, g53 g53Var, ih1 ih1Var, int i) {
        g53 g53Var2;
        ih1 ih1Var2 = ih1Var;
        a01Var.getClass();
        zz0Var.getClass();
        ih1Var2.e0(-1902692821);
        si1 si1Var2 = si1Var;
        int i2 = i | (ih1Var2.f(a01Var) ? 4 : 2) | (ih1Var2.f(si1Var2) ? 256 : 128) | 3072;
        if (ih1Var2.U(i2 & 1, (i2 & 1171) != 1170)) {
            d53 d53Var = d53.a;
            g53 V = kp0.V(d53Var, "homeDropActions");
            u44 a2 = t44.a(new np(8.0f, true, new kp((byte) 0)), g70.y, ih1Var2, 6);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            g53 U = w70.U(ih1Var2, V);
            sb0.d.getClass();
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(gl2.g0);
            } else {
                ih1Var2.p0();
            }
            lo4.d(c53.t, ih1Var2, a2);
            lo4.d(c53.s, ih1Var2, l);
            lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
            lo4.c(ih1Var2);
            lo4.d(c53.r, ih1Var2, U);
            ih1Var2.d0(-40437240);
            for (m11 m11Var : a01Var.a()) {
                hn4 b2 = te.b(x92.j(a01Var.b(), new k22(m11Var)) ? 1.1f : 1.0f, or4.c0(0.0f, 0.0f, null, 7), "action", ih1Var2, 3120, 20);
                boolean d2 = ih1Var2.d(m11Var.ordinal());
                Object P = ih1Var2.P();
                g70 g70Var = yb0.a;
                if (d2 || P == g70Var) {
                    P = new le4(zz0Var, m11Var, (byte) 15);
                    ih1Var2.m0(P);
                }
                g53 F = d7.F(d53Var, (bg1) P);
                boolean f = ih1Var2.f(b2);
                Object P2 = ih1Var2.P();
                if (f || P2 == g70Var) {
                    P2 = new dl(b2, (byte) 12);
                    ih1Var2.m0(P2);
                }
                hj1.c(si1Var2, n63.C(F, (bg1) P2), null, null, false, d7.I(1434593366, new fr1(m11Var, (byte) 19), ih1Var2), ih1Var, ((i2 >> 6) & 14) | 196608, 28);
                ih1Var2 = ih1Var;
                si1Var2 = si1Var;
            }
            ih1Var2.q(false);
            ih1Var2.q(true);
            g53Var2 = d53Var;
        } else {
            ih1Var2.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new px4(a01Var, zz0Var, si1Var, g53Var2, i, (byte) 4);
        }
    }

    public static final List c(p12 p12Var, List list, p12 p12Var2, pg1 pg1Var, ih1 ih1Var, int i) {
        int i2;
        int i3;
        String str;
        list.getClass();
        pg1Var.getClass();
        ih1Var.d0(-2126072009);
        List list2 = list;
        ArrayList arrayList = new ArrayList(w70.s(list2, 10));
        Iterator it = list2.iterator();
        while (true) {
            byte b2 = 4;
            boolean z = true;
            if (!it.hasNext()) {
                ih1Var.q(false);
                w83 F = ux5.F(pg1Var, ih1Var);
                boolean z2 = (((i & 14) ^ 6) > 4 && ih1Var.f(p12Var)) || (i & 6) == 4;
                if ((((i & 112) ^ 48) <= 32 || !ih1Var.f(list)) && (i & 48) != 32) {
                    z = false;
                }
                boolean f = z2 | z | ih1Var.f(arrayList);
                Object P = ih1Var.P();
                if (f || P == yb0.a) {
                    Iterator it2 = list2.iterator();
                    Iterator it3 = arrayList.iterator();
                    ArrayList arrayList2 = new ArrayList(Math.min(w70.s(list2, 10), w70.s(arrayList, 10)));
                    while (it2.hasNext() && it3.hasNext()) {
                        arrayList2.add(new bl0((String) it3.next(), new f9(p12Var, (fy4) it2.next(), F, b2)));
                    }
                    ih1Var.m0(arrayList2);
                    P = arrayList2;
                }
                return (List) P;
            }
            int ordinal = ((fy4) it.next()).ordinal();
            if (ordinal == 0) {
                i2 = 1357378964;
                i3 = 2131755507;
            } else if (ordinal == 1) {
                i2 = 1357381904;
                i3 = 2131755505;
            } else if (ordinal == 2) {
                i2 = 1357384654;
                i3 = 2131755508;
            } else if (ordinal != 3) {
                if (ordinal == 4) {
                    ih1Var.d0(1357390901);
                    if (p12Var2 instanceof md1) {
                        ih1Var.d0(-870531808);
                        str = ho4.e(2131755504, new Object[]{((md1) p12Var2).b}, ih1Var);
                        ih1Var.q(false);
                    } else {
                        ih1Var.d0(-870424331);
                        String a2 = p12Var2 != null ? p12Var2.a() : null;
                        if (a2 == null) {
                            a2 = "";
                        }
                        str = ho4.e(2131755503, new Object[]{a2}, ih1Var);
                        ih1Var.q(false);
                    }
                    ih1Var.q(false);
                    arrayList.add(str);
                } else {
                    if (ordinal != 5) {
                        ih1Var.d0(1357378004);
                        ih1Var.q(false);
                        kp.r();
                        return null;
                    }
                    i2 = 1357399725;
                    i3 = 2131755495;
                }
            } else {
                i2 = 1357387474;
                i3 = 2131755506;
            }
            str = ru3.l(ih1Var, i2, i3, ih1Var, false);
            arrayList.add(str);
        }
    }
}
