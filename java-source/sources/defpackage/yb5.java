package defpackage;

import android.content.res.Configuration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class yb5 {
    public static final iw4 a;
    public static final iw4 b;
    public static final iw4 c;
    public static final float d;
    public static final float e;
    public static final float f;
    public static final float g;
    public static final float h;
    public static final float i;
    public static final float j;
    public static final float k;
    public static final float l;
    public static final float m;
    public static final float n;
    public static final float o;
    public static final float p;
    public static final float q;
    public static final float r;
    public static final float s;
    public static final long t;
    public static final long u;
    public static final long v;
    public static final long w;

    static {
        iw4 iw4Var = uo.a;
        long f2 = wn4.f(42);
        long f3 = wn4.f(46);
        qe1 qe1Var = qe1.t;
        a = iw4.a(iw4Var, 0L, f2, qe1Var, null, 0L, null, f3, null, 0, 16646137);
        b = iw4.a(uo.c, 0L, 0L, qe1Var, null, 0L, null, 0L, null, 0, 16777211);
        c = iw4.a(uo.j, 0L, 0L, qe1.v, null, 0L, null, 0L, null, 0, 16777211);
        d = 16.0f;
        e = 250.0f;
        f = 250.0f;
        g = 14.0f;
        h = 20.0f;
        i = 24.0f;
        j = 6.0f;
        k = 10.0f;
        l = 52.0f;
        m = 24.0f;
        n = 40.0f;
        o = 8.0f;
        p = 4.0f;
        q = 8.0f;
        r = 10.0f;
        s = 40.0f;
        t = ro.m;
        u = ro.a;
        v = x92.c(4284139770L);
        w = ro.k;
    }

    public static final void a(int i2, ih1 ih1Var) {
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(97147750);
        if (ih1Var2.U(i2 & 1, i2 != 0)) {
            g53 C = u42.C(th4.c, d);
            y80 a2 = w80.a(x92.d, g70.C, ih1Var2, 54);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U = w70.U(ih1Var2, C);
            sb0.d.getClass();
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(gl2.g0);
            } else {
                ih1Var2.p0();
            }
            lo4.d(c53.t, ih1Var2, a2);
            lo4.d(c53.s, ih1Var2, l2);
            lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
            lo4.c(ih1Var2);
            lo4.d(c53.r, ih1Var2, U);
            float f2 = s;
            d53 d53Var = d53.a;
            j(qb5.q, true, th4.k(d53Var, f2), ih1Var2, 438);
            ik4.a(ih1Var2, th4.e(d53Var, j));
            nv4.b(ho4.d(2131755278, ih1Var2), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.e, ih1Var, 0, 0, 131070);
            nv4.b(ho4.d(2131755249, ih1Var), null, l(ih1Var), 0L, 0L, null, 0L, 0, false, 0, 0, uo.j, ih1Var, 0, 0, 131066);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new sk4(i2, (byte) 5);
        }
    }

    public static final void b(List list, Map map, ih1 ih1Var, int i2) {
        String e2;
        Map map2 = map;
        ih1 ih1Var2 = ih1Var;
        eb0 eb0Var = c53.r;
        eb0 eb0Var2 = c53.u;
        eb0 eb0Var3 = c53.s;
        eb0 eb0Var4 = c53.t;
        fy fyVar = g70.B;
        ih1Var2.e0(1928683597);
        int i3 = i2 | (ih1Var2.f(list) ? 4 : 2) | (ih1Var2.f(map2) ? 32 : 16);
        boolean z = true;
        if (ih1Var2.U(i3 & 1, (i3 & 19) != 18)) {
            d53 d53Var = d53.a;
            float f2 = 1.0f;
            g53 d2 = th4.d(d53Var, 1.0f);
            y80 a2 = w80.a(new np(q, true, new kp((byte) 0)), fyVar, ih1Var2, 6);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U = w70.U(ih1Var2, d2);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z2 = ih1Var2.S;
            sf2 sf2Var = gl2.g0;
            if (z2) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var4, ih1Var2, a2);
            lo4.d(eb0Var3, ih1Var2, l2);
            ru3.u(hashCode, ih1Var2, eb0Var2, ih1Var2);
            lo4.d(eb0Var, ih1Var2, U);
            ih1Var2.d0(386350273);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                pb5 pb5Var = (pb5) it.next();
                ve1 ve1Var = (ve1) map2.get(pb5Var);
                g53 d3 = th4.d(d53Var, f2);
                u44 a3 = t44.a(x92.a, g70.z, ih1Var2, 48);
                int hashCode2 = Long.hashCode(ih1Var2.T);
                to3 l3 = ih1Var2.l();
                g53 U2 = w70.U(ih1Var2, d3);
                sb0.d.getClass();
                ih1Var2.g0();
                if (ih1Var2.S) {
                    ih1Var2.k(sf2Var);
                } else {
                    ih1Var2.p0();
                }
                lo4.d(eb0Var4, ih1Var2, a3);
                lo4.d(eb0Var3, ih1Var2, l3);
                ru3.u(hashCode2, ih1Var2, eb0Var2, ih1Var2);
                lo4.d(eb0Var, ih1Var2, U2);
                wl2 wl2Var = new wl2(1.0f, true);
                y80 a4 = w80.a(x92.b, fyVar, ih1Var2, 0);
                int hashCode3 = Long.hashCode(ih1Var2.T);
                to3 l4 = ih1Var2.l();
                g53 U3 = w70.U(ih1Var2, wl2Var);
                ih1Var2.g0();
                if (ih1Var2.S) {
                    ih1Var2.k(sf2Var);
                } else {
                    ih1Var2.p0();
                }
                lo4.d(eb0Var4, ih1Var2, a4);
                lo4.d(eb0Var3, ih1Var2, l4);
                ru3.u(hashCode3, ih1Var2, eb0Var2, ih1Var2);
                lo4.d(eb0Var, ih1Var2, U3);
                eb0 eb0Var5 = eb0Var;
                eb0 eb0Var6 = eb0Var2;
                eb0 eb0Var7 = eb0Var3;
                eb0 eb0Var8 = eb0Var4;
                fy fyVar2 = fyVar;
                d53 d53Var2 = d53Var;
                sf2 sf2Var2 = sf2Var;
                ih1 ih1Var3 = ih1Var2;
                nv4.b(pb5Var.a, null, 0L, 0L, 0L, null, 0L, 2, false, 1, 0, uo.i, ih1Var3, 0, 24960, 110590);
                if (ve1Var == null) {
                    ih1Var3.d0(739524172);
                    ih1Var3.q(false);
                    e2 = null;
                } else {
                    ih1Var3.d0(739524173);
                    e2 = ho4.e(2131755254, new Object[]{k(ve1Var.e), k(ve1Var.f)}, ih1Var3);
                    ih1Var3.q(false);
                }
                if (e2 == null) {
                    e2 = ru3.l(ih1Var3, -1500159495, 2131755261, ih1Var3, false);
                } else {
                    ih1Var3.d0(-1500165261);
                    ih1Var3.q(false);
                }
                nv4.b(e2, null, l(ih1Var3), 0L, 0L, null, 0L, 0, false, 1, 0, uo.j, ih1Var, 0, 24576, 114682);
                ih1Var2 = ih1Var;
                ih1Var2.q(true);
                if (ve1Var != null) {
                    ih1Var2.d0(395163198);
                    j(ve1Var.c, ve1Var.d, th4.k(d53Var2, m), ih1Var2, 384);
                    nv4.b(k(ve1Var.b), u42.G(d53Var2, r, 0.0f, 0.0f, 0.0f, 14), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, b, ih1Var2, 48, 12582912, 131068);
                    ih1Var2 = ih1Var2;
                    ih1Var2.q(false);
                } else {
                    ih1Var2.d0(395490899);
                    ih1Var2.q(false);
                }
                ih1Var2.q(true);
                map2 = map;
                z = true;
                fyVar = fyVar2;
                eb0Var = eb0Var5;
                eb0Var2 = eb0Var6;
                f2 = 1.0f;
                sf2Var = sf2Var2;
                eb0Var3 = eb0Var7;
                eb0Var4 = eb0Var8;
                d53Var = d53Var2;
            }
            ih1Var2.q(false);
            ih1Var2.q(z);
        } else {
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new dm2(list, map, i2, (byte) 21);
        }
    }

    public static final void c(final int i2, ih1 ih1Var, final ArrayList arrayList) {
        final byte b2;
        boolean z;
        String displayName;
        ih1 ih1Var2 = ih1Var;
        eb0 eb0Var = c53.r;
        eb0 eb0Var2 = c53.u;
        eb0 eb0Var3 = c53.s;
        eb0 eb0Var4 = c53.t;
        ih1Var2.e0(1990877391);
        int i3 = (ih1Var.f(arrayList) ? 4 : 2) | i2;
        final byte b3 = 0;
        if (ih1Var2.U(i3 & 1, (i3 & 3) != 2)) {
            List K0 = v70.K0(arrayList, 5);
            if (K0.isEmpty()) {
                ey3 u2 = ih1Var2.u();
                if (u2 != null) {
                    u2.d = new pg1(arrayList, i2, b3) { // from class: vb5
                        public final /* synthetic */ byte o;
                        public final /* synthetic */ ArrayList p;

                        {
                            this.o = b3;
                        }

                        @Override // defpackage.pg1
                        public final Object f(Object obj, Object obj2) {
                            byte b4 = this.o;
                            t45 t45Var = t45.a;
                            ArrayList arrayList2 = this.p;
                            ih1 ih1Var3 = (ih1) obj;
                            ((Integer) obj2).getClass();
                            switch (b4) {
                                case u42.s /* 0 */:
                                    yb5.c(e44.Z(1), ih1Var3, arrayList2);
                                    break;
                                default:
                                    yb5.c(e44.Z(1), ih1Var3, arrayList2);
                                    break;
                            }
                            return t45Var;
                        }
                    };
                    return;
                }
                return;
            }
            List<hp0> list = K0;
            Iterator it = list.iterator();
            if (!it.hasNext()) {
                kp.u();
                return;
            }
            int i4 = ((hp0) it.next()).c;
            while (it.hasNext()) {
                int i5 = ((hp0) it.next()).c;
                if (i4 > i5) {
                    i4 = i5;
                }
            }
            Iterator it2 = list.iterator();
            if (!it2.hasNext()) {
                kp.u();
                return;
            }
            int i6 = ((hp0) it2.next()).d;
            while (it2.hasNext()) {
                int i7 = ((hp0) it2.next()).d;
                if (i6 < i7) {
                    i6 = i7;
                }
            }
            LocalDate localDate = ((hp0) v70.v0(K0)).a;
            d53 d53Var = d53.a;
            g53 d2 = th4.d(d53Var, 1.0f);
            y80 a2 = w80.a(new np(k, true, new kp((byte) 0)), g70.B, ih1Var2, 6);
            eb0 eb0Var5 = eb0Var;
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U = w70.U(ih1Var2, d2);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z2 = ih1Var2.S;
            sf2 sf2Var = gl2.g0;
            if (z2) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var4, ih1Var2, a2);
            lo4.d(eb0Var3, ih1Var2, l2);
            ru3.u(hashCode, ih1Var2, eb0Var2, ih1Var2);
            lo4.d(eb0Var5, ih1Var2, U);
            ih1Var2.d0(1025309052);
            for (hp0 hp0Var : list) {
                g53 d3 = th4.d(d53Var, 1.0f);
                u44 a3 = t44.a(x92.a, g70.z, ih1Var2, 48);
                int hashCode2 = Long.hashCode(ih1Var2.T);
                to3 l3 = ih1Var2.l();
                g53 U2 = w70.U(ih1Var2, d3);
                sb0.d.getClass();
                ih1Var2.g0();
                int i8 = i4;
                if (ih1Var2.S) {
                    ih1Var2.k(sf2Var);
                } else {
                    ih1Var2.p0();
                }
                lo4.d(eb0Var4, ih1Var2, a3);
                lo4.d(eb0Var3, ih1Var2, l3);
                ru3.u(hashCode2, ih1Var2, eb0Var2, ih1Var2);
                lo4.d(eb0Var5, ih1Var2, U2);
                LocalDate localDate2 = hp0Var.a;
                if (localDate2.equals(localDate)) {
                    z = false;
                    displayName = ru3.l(ih1Var2, -1866541676, 2131755260, ih1Var2, false);
                } else {
                    z = false;
                    ih1Var2.d0(-198756395);
                    displayName = localDate2.getDayOfWeek().getDisplayName(TextStyle.SHORT, ((Configuration) ih1Var2.j(e7.a)).getLocales().get(0));
                    displayName.getClass();
                    ih1Var2.q(false);
                }
                iw4 iw4Var = uo.i;
                LocalDate localDate3 = localDate;
                d53 d53Var2 = d53Var;
                int i9 = i6;
                nv4.b(displayName, th4.m(d53Var, l), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, iw4Var, ih1Var, 48, 0, 131068);
                j(hp0Var.b, true, th4.k(d53Var2, m), ih1Var, 432);
                String k2 = k(hp0Var.c);
                long l4 = l(ih1Var);
                float f2 = n;
                g53 m2 = th4.m(d53Var2, f2);
                float f3 = o;
                nv4.b(k2, u42.G(m2, f3, 0.0f, 0.0f, 0.0f, 14), l4, 0L, 0L, null, 0L, 0, false, 0, 0, iw4Var, ih1Var, 48, 0, 131064);
                g(hp0Var.c, hp0Var.d, i8, i9, th4.e(new wl2(1.0f, true), p), ih1Var, 0);
                nv4.b(k(hp0Var.d), u42.G(th4.m(d53Var2, f2), f3, 0.0f, 0.0f, 0.0f, 14), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, iw4Var, ih1Var, 48, 0, 131068);
                ih1Var2 = ih1Var;
                ih1Var2.q(true);
                eb0Var3 = eb0Var3;
                eb0Var4 = eb0Var4;
                localDate = localDate3;
                sf2Var = sf2Var;
                d53Var = d53Var2;
                eb0Var5 = eb0Var5;
                i6 = i9;
                i4 = i8;
                eb0Var2 = eb0Var2;
            }
            b2 = 1;
            ih1Var2.q(false);
            ih1Var2.q(true);
        } else {
            b2 = 1;
            ih1Var2.X();
        }
        ey3 u3 = ih1Var2.u();
        if (u3 != null) {
            u3.d = new pg1(arrayList, i2, b2) { // from class: vb5
                public final /* synthetic */ byte o;
                public final /* synthetic */ ArrayList p;

                {
                    this.o = b2;
                }

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    byte b4 = this.o;
                    t45 t45Var = t45.a;
                    ArrayList arrayList2 = this.p;
                    ih1 ih1Var3 = (ih1) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case u42.s /* 0 */:
                            yb5.c(e44.Z(1), ih1Var3, arrayList2);
                            break;
                        default:
                            yb5.c(e44.Z(1), ih1Var3, arrayList2);
                            break;
                    }
                    return t45Var;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(List list, ih1 ih1Var, int i2) {
        ih1 ih1Var2 = ih1Var;
        eb0 eb0Var = c53.r;
        eb0 eb0Var2 = c53.u;
        eb0 eb0Var3 = c53.s;
        eb0 eb0Var4 = c53.t;
        ih1Var2.e0(1317228083);
        int i3 = i2 | (ih1Var2.f(list) ? 4 : 2);
        byte b2 = 0;
        boolean z = true;
        if (ih1Var2.U(i3 & 1, (i3 & 3) != 2)) {
            DateTimeFormatter ofPattern = DateTimeFormatter.ofPattern(ly4.b(ih1Var2) ? "HH" : "ha", ((Configuration) ih1Var2.j(e7.a)).getLocales().get(0));
            d53 d53Var = d53.a;
            g53 d2 = th4.d(d53Var, 1.0f);
            u44 a2 = t44.a(x92.f, g70.y, ih1Var2, 6);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U = w70.U(ih1Var2, d2);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z2 = ih1Var2.S;
            sf2 sf2Var = gl2.g0;
            if (z2) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var4, ih1Var2, a2);
            lo4.d(eb0Var3, ih1Var2, l2);
            lo4.d(eb0Var2, ih1Var2, Integer.valueOf(hashCode));
            lo4.c(ih1Var2);
            lo4.d(eb0Var, ih1Var2, U);
            ih1Var2.d0(-1895833625);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                j22 j22Var = (j22) it.next();
                y80 a3 = w80.a(new np(j, z, new kp(b2)), g70.C, ih1Var2, 54);
                int hashCode2 = Long.hashCode(ih1Var2.T);
                to3 l3 = ih1Var2.l();
                g53 U2 = w70.U(ih1Var2, d53Var);
                sb0.d.getClass();
                ih1Var2.g0();
                if (ih1Var2.S) {
                    ih1Var2.k(sf2Var);
                } else {
                    ih1Var2.p0();
                }
                lo4.d(eb0Var4, ih1Var2, a3);
                lo4.d(eb0Var3, ih1Var2, l3);
                lo4.d(eb0Var2, ih1Var2, Integer.valueOf(hashCode2));
                lo4.c(ih1Var2);
                lo4.d(eb0Var, ih1Var2, U2);
                String format = j22Var.a.format(ofPattern);
                format.getClass();
                d53 d53Var2 = d53Var;
                nv4.b(format, null, l(ih1Var2), 0L, 0L, null, 0L, 0, false, 0, 0, iw4.a(uo.k, 0L, 0L, qe1.v, null, 0L, null, 0L, null, 0, 16777211), ih1Var, 0, 0, 131066);
                j(j22Var.c, j22Var.d, th4.k(d53Var2, i), ih1Var, 384);
                nv4.b(k(j22Var.b), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.i, ih1Var, 0, 0, 131070);
                ih1Var2 = ih1Var;
                ih1Var2.q(true);
                b2 = 0;
                z = true;
                eb0Var4 = eb0Var4;
                eb0Var2 = eb0Var2;
                eb0Var3 = eb0Var3;
                eb0Var = eb0Var;
                sf2Var = sf2Var;
                ofPattern = ofPattern;
                d53Var = d53Var2;
            }
            ih1Var2.q(b2);
            ih1Var2.q(z);
        } else {
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new iz4(list, i2, (byte) 7);
        }
    }

    public static final void e(ob5 ob5Var, ih1 ih1Var, int i2) {
        ob5 ob5Var2;
        boolean contains;
        ih1Var.e0(711379421);
        int i3 = (ih1Var.f(ob5Var) ? 4 : 2) | i2;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            ot2 ot2Var = (ot2) ih1Var.j(ps1.a);
            sg3 sg3Var = ot2Var != null ? ot2Var.f : null;
            er2 h2 = ((br2) ih1Var.j(vt2.a)).h();
            Boolean bool = (Boolean) ih1Var.j(ly4.b);
            if (bool != null) {
                contains = bool.booleanValue();
            } else {
                Set set = rb5.a;
                Locale locale = Locale.getDefault();
                locale.getClass();
                contains = rb5.a.contains(locale.getCountry());
            }
            boolean z = contains;
            Object[] objArr = {sg3Var, ob5Var, h2, Boolean.valueOf(z)};
            int i4 = i3 & 14;
            boolean g2 = ih1Var.g(z) | ih1Var.h(sg3Var) | (i4 == 4) | ih1Var.h(h2);
            Object P = ih1Var.P();
            if (g2 || P == yb0.a) {
                ob5Var2 = ob5Var;
                Object xb5Var = new xb5(sg3Var, ob5Var2, h2, z, (ne0) null);
                ih1Var.m0(xb5Var);
                P = xb5Var;
            } else {
                ob5Var2 = ob5Var;
            }
            i(ob5Var2, (Map) or4.S(t31.o, objArr, (pg1) P, ih1Var).getValue(), ih1Var, i4);
        } else {
            ob5Var2 = ob5Var;
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new qx4(ob5Var2, i2, (byte) 5);
        }
    }

    public static final void f(pb5 pb5Var, ve1 ve1Var, boolean z, ih1 ih1Var, int i2) {
        int i3;
        String str;
        String e2;
        String str2;
        String str3;
        boolean z2;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-1300146830);
        int i4 = i2 | (ih1Var2.f(pb5Var) ? 4 : 2) | (ih1Var2.f(ve1Var) ? 32 : 16);
        if (ih1Var2.U(i4 & 1, (i4 & 147) != 146)) {
            if (ve1Var == null) {
                ih1Var2.d0(-659043612);
                ih1Var2.q(false);
                str = null;
            } else {
                ih1Var2.d0(-659043611);
                qb5 qb5Var = ve1Var.c;
                boolean z3 = ve1Var.d;
                switch (qb5Var.ordinal()) {
                    case u42.s /* 0 */:
                        if (!z3) {
                            i3 = 2131755250;
                            break;
                        } else {
                            i3 = 2131755258;
                            break;
                        }
                    case 1:
                        i3 = 2131755255;
                        break;
                    case su3.FLOAT_FIELD_NUMBER /* 2 */:
                        i3 = 2131755251;
                        break;
                    case su3.INTEGER_FIELD_NUMBER /* 3 */:
                        i3 = 2131755253;
                        break;
                    case su3.LONG_FIELD_NUMBER /* 4 */:
                        i3 = 2131755252;
                        break;
                    case 5:
                        i3 = 2131755256;
                        break;
                    case 6:
                        i3 = 2131755257;
                        break;
                    case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                        i3 = 2131755259;
                        break;
                    default:
                        g24.c();
                        return;
                }
                String d2 = ho4.d(i3, ih1Var2);
                ih1Var2.q(false);
                str = d2;
            }
            if (ve1Var == null) {
                ih1Var2.d0(-658970669);
                ih1Var2.q(false);
                e2 = null;
            } else {
                ih1Var2.d0(-658970668);
                e2 = ho4.e(2131755254, new Object[]{k(ve1Var.e), k(ve1Var.f)}, ih1Var2);
                ih1Var2.q(false);
            }
            String d3 = ho4.d(2131755261, ih1Var2);
            String str4 = pb5Var.a;
            String k2 = ve1Var != null ? k(ve1Var.b) : null;
            if (str != null) {
                d3 = str;
            }
            String A0 = v70.A0(aq.u0(new String[]{str4, k2, d3, e2}), ", ", null, null, null, 62);
            g53 d4 = th4.d(d53.a, 1.0f);
            boolean f2 = ih1Var2.f(A0);
            Object P = ih1Var2.P();
            if (f2 || P == yb0.a) {
                P = new ab2(A0, (byte) 15);
                ih1Var2.m0(P);
            }
            g53 a2 = va4.a(d4, (bg1) P);
            u44 a3 = t44.a(x92.a, g70.y, ih1Var2, 0);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U = w70.U(ih1Var2, a2);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z4 = ih1Var2.S;
            sf2 sf2Var = gl2.g0;
            if (z4) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var2, a3);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var2, l2);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var2, valueOf);
            lo4.c(ih1Var2);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var2, U);
            wl2 wl2Var = new wl2(1.0f, true);
            lp lpVar = x92.b;
            fy fyVar = g70.B;
            y80 a4 = w80.a(lpVar, fyVar, ih1Var2, 0);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l3 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, wl2Var);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var, ih1Var2, a4);
            lo4.d(eb0Var2, ih1Var2, l3);
            ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var4, ih1Var2, U2);
            String str5 = e2;
            nv4.b(pb5Var.a, null, 0L, 0L, 0L, null, 0L, 2, false, 1, 0, uo.i, ih1Var, 0, 24960, 110590);
            nv4.b(ve1Var != null ? k(ve1Var.b) : "--", null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, a, ih1Var, 0, 12582912, 131070);
            ih1Var2 = ih1Var;
            if (z) {
                str2 = str;
                str3 = str5;
                z2 = false;
                ih1Var2.d0(-1216018230);
                ih1Var2.q(false);
            } else {
                ih1Var2.d0(-1216137394);
                ik4.a(ih1Var2, new wl2(1.0f, true));
                str2 = str;
                str3 = str5;
                h(ve1Var, str2, str3, fyVar, ih1Var2, ((i4 >> 3) & 14) | 3072);
                z2 = false;
                ih1Var2.q(false);
            }
            ih1Var2.q(true);
            if (z) {
                ih1Var2.d0(-361265284);
                h(ve1Var, str2, str3, g70.D, ih1Var2, ((i4 >> 3) & 14) | 3072);
            } else {
                ih1Var2.d0(1685722292);
            }
            ih1Var2.q(z2);
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new dk((Object) pb5Var, (Object) ve1Var, z, i2, (byte) 8);
        }
    }

    public static final void g(final int i2, final int i3, final int i4, final int i5, final g53 g53Var, ih1 ih1Var, final int i6) {
        ih1Var.e0(1062208413);
        int i7 = i6 | (ih1Var.d(i2) ? 4 : 2) | (ih1Var.d(i3) ? 32 : 16) | (ih1Var.d(i4) ? 256 : 128) | (ih1Var.d(i5) ? 2048 : 1024) | (ih1Var.f(g53Var) ? 16384 : 8192);
        if (ih1Var.U(i7 & 1, (i7 & 9363) != 9362)) {
            final long b2 = b80.b(0.2f, ((b80) ih1Var.j(vd0.a)).a);
            boolean e2 = ((i7 & 14) == 4) | ((i7 & 896) == 256) | ((i7 & 7168) == 2048) | ih1Var.e(b2) | ((i7 & 112) == 32);
            Object P = ih1Var.P();
            if (e2 || P == yb0.a) {
                bg1 bg1Var = new bg1() { // from class: sb5
                    @Override // defpackage.bg1
                    public final Object k(Object obj) {
                        h01 h01Var = (h01) obj;
                        h01Var.getClass();
                        int i8 = i5 - i4;
                        if (i8 < 1) {
                            i8 = 1;
                        }
                        float f2 = i8;
                        float intBitsToFloat = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) / 2.0f;
                        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L);
                        h01.J(h01Var, b2, 0L, 0L, floatToRawIntBits, null, 246);
                        float intBitsToFloat2 = (Float.intBitsToFloat((int) (h01Var.d() >> 32)) * (i2 - r12)) / f2;
                        float intBitsToFloat3 = (Float.intBitsToFloat((int) (h01Var.d() >> 32)) * (i3 - r12)) / f2;
                        bs2 m2 = o63.m(w70.R(new b80(yb5.v), new b80(yb5.w)), Float.intBitsToFloat((int) (h01Var.d() >> 32)), 8);
                        long floatToRawIntBits2 = (Float.floatToRawIntBits(intBitsToFloat2) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L);
                        float f3 = intBitsToFloat3 - intBitsToFloat2;
                        float intBitsToFloat4 = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L));
                        if (f3 < intBitsToFloat4) {
                            f3 = intBitsToFloat4;
                        }
                        float intBitsToFloat5 = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L));
                        h01.y(h01Var, m2, floatToRawIntBits2, (Float.floatToRawIntBits(intBitsToFloat5) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32), floatToRawIntBits, null, 240);
                        return t45.a;
                    }
                };
                ih1Var.m0(bg1Var);
                P = bg1Var;
            }
            n63.b(g53Var, (bg1) P, ih1Var, (i7 >> 12) & 14);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pg1(i2, i3, i4, i5, g53Var, i6) { // from class: tb5
                public final /* synthetic */ int o;
                public final /* synthetic */ int p;
                public final /* synthetic */ int q;
                public final /* synthetic */ int r;
                public final /* synthetic */ g53 s;

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(1);
                    yb5.g(this.o, this.p, this.q, this.r, this.s, (ih1) obj, Z);
                    return t45.a;
                }
            };
        }
    }

    public static final void h(ve1 ve1Var, String str, String str2, fy fyVar, ih1 ih1Var, int i2) {
        int i3;
        ih1 ih1Var2;
        boolean z;
        ih1Var.e0(2082487982);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(ve1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.f(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.f(str2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.f(fyVar) ? 2048 : 1024;
        }
        if (ih1Var.U(i3 & 1, (i3 & 1171) != 1170)) {
            y80 a2 = w80.a(x92.b, fyVar, ih1Var, (((i3 >> 3) & 896) >> 3) & 112);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            d53 d53Var = d53.a;
            g53 U = w70.U(ih1Var, d53Var);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, a2);
            lo4.d(c53.s, ih1Var, l2);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            ih1Var.d0(710034625);
            if (ve1Var == null) {
                ih1Var.d0(710048481);
                z = false;
                nv4.b(ho4.d(2131755261, ih1Var), null, l(ih1Var), 0L, 0L, null, 0L, 0, false, 0, 0, uo.j, ih1Var, 0, 0, 131066);
                ih1Var2 = ih1Var;
                ih1Var2.q(false);
            } else {
                z = false;
                ih1Var.d0(710199358);
                ih1Var.q(false);
                j(ve1Var.c, ve1Var.d, th4.k(d53Var, h), ih1Var, 384);
                String str3 = str == null ? "" : str;
                iw4 iw4Var = c;
                nv4.b(str3, null, 0L, 0L, 0L, null, 0L, 2, false, 1, 0, iw4Var, ih1Var, 0, 12607872, 110590);
                nv4.b(str2 == null ? "" : str2, null, 0L, 0L, 0L, null, 0L, 0, false, 1, 0, iw4Var, ih1Var, 0, 12607488, 114686);
                ih1Var2 = ih1Var;
            }
            ih1Var2.q(z);
            ih1Var2.q(true);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new xa0((Object) ve1Var, (Object) str, (Object) str2, (Object) fyVar, i2, (byte) 6);
        }
    }

    public static final void i(final ob5 ob5Var, final Map map, ih1 ih1Var, final int i2) {
        ih1 ih1Var2;
        ey3 u2;
        pg1 pg1Var;
        map.getClass();
        ih1Var.e0(-263238410);
        byte b2 = 2;
        int i3 = (ih1Var.f(ob5Var) ? 4 : 2) | i2 | (ih1Var.f(map) ? 32 : 16);
        final byte b3 = 0;
        final byte b4 = 1;
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            pb5 pb5Var = (pb5) v70.w0(ob5Var.a);
            if (pb5Var == null) {
                ih1Var.d0(474957345);
                a(0, ih1Var);
                ih1Var.q(false);
                u2 = ih1Var.u();
                if (u2 != null) {
                    pg1Var = new pg1(ob5Var, map, i2, b3) { // from class: ub5
                        public final /* synthetic */ byte o;
                        public final /* synthetic */ ob5 p;
                        public final /* synthetic */ Map q;

                        {
                            this.o = b3;
                        }

                        @Override // defpackage.pg1
                        public final Object f(Object obj, Object obj2) {
                            byte b5 = this.o;
                            t45 t45Var = t45.a;
                            Map map2 = this.q;
                            ob5 ob5Var2 = this.p;
                            ih1 ih1Var3 = (ih1) obj;
                            ((Integer) obj2).getClass();
                            switch (b5) {
                                case u42.s /* 0 */:
                                    yb5.i(ob5Var2, map2, ih1Var3, e44.Z(1));
                                    break;
                                default:
                                    yb5.i(ob5Var2, map2, ih1Var3, e44.Z(1));
                                    break;
                            }
                            return t45Var;
                        }
                    };
                    u2.d = pg1Var;
                }
                return;
            }
            ih1Var.d0(474998668);
            ih1Var.q(false);
            ih1Var2 = ih1Var;
            ux5.a(u42.C(th4.c, d), null, d7.I(1137329100, new hk1(ob5Var, map, pb5Var, b2), ih1Var), ih1Var2, 3078, 6);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        u2 = ih1Var2.u();
        if (u2 != null) {
            pg1Var = new pg1(ob5Var, map, i2, b4) { // from class: ub5
                public final /* synthetic */ byte o;
                public final /* synthetic */ ob5 p;
                public final /* synthetic */ Map q;

                {
                    this.o = b4;
                }

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    byte b5 = this.o;
                    t45 t45Var = t45.a;
                    Map map2 = this.q;
                    ob5 ob5Var2 = this.p;
                    ih1 ih1Var3 = (ih1) obj;
                    ((Integer) obj2).getClass();
                    switch (b5) {
                        case u42.s /* 0 */:
                            yb5.i(ob5Var2, map2, ih1Var3, e44.Z(1));
                            break;
                        default:
                            yb5.i(ob5Var2, map2, ih1Var3, e44.Z(1));
                            break;
                    }
                    return t45Var;
                }
            };
            u2.d = pg1Var;
        }
    }

    public static final void j(final qb5 qb5Var, final boolean z, final g53 g53Var, ih1 ih1Var, final int i2) {
        List<dm3> Q;
        ih1Var.e0(-1751247316);
        int i3 = (i2 & 6) == 0 ? (ih1Var.d(qb5Var.ordinal()) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.g(z) ? 32 : 16;
        }
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            long j2 = ((b80) ih1Var.j(vd0.a)).a;
            i33 c2 = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U = w70.U(ih1Var, g53Var);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c2);
            lo4.d(c53.s, ih1Var, l2);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            ih1Var.d0(1149326970);
            int ordinal = qb5Var.ordinal();
            long j3 = t;
            switch (ordinal) {
                case u42.s /* 0 */:
                    Q = w70.Q(z ? new dm3(uf2.p(), new b80(j3)) : new dm3(uf2.j(), null));
                    break;
                case 1:
                    Q = w70.R(z ? new dm3((d52) uf2.F0.getValue(), new b80(j3)) : new dm3((d52) uf2.G0.getValue(), null), new dm3((d52) uf2.E0.getValue(), null));
                    break;
                case su3.FLOAT_FIELD_NUMBER /* 2 */:
                    Q = w70.Q(new dm3((d52) uf2.C0.getValue(), null));
                    break;
                case su3.INTEGER_FIELD_NUMBER /* 3 */:
                    Q = w70.Q(new dm3((d52) uf2.K0.getValue(), null));
                    break;
                case su3.LONG_FIELD_NUMBER /* 4 */:
                case 5:
                    Q = w70.R(new dm3((d52) uf2.D0.getValue(), null), new dm3((d52) uf2.H0.getValue(), new b80(u)));
                    break;
                case 6:
                    Q = w70.R(new dm3((d52) uf2.D0.getValue(), null), new dm3((d52) uf2.I0.getValue(), null));
                    break;
                case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                    Q = w70.R(new dm3((d52) uf2.D0.getValue(), null), new dm3((d52) uf2.J0.getValue(), new b80(j3)));
                    break;
                default:
                    g24.c();
                    return;
            }
            for (dm3 dm3Var : Q) {
                d52 d52Var = (d52) dm3Var.o;
                b80 b80Var = (b80) dm3Var.p;
                r32.a(d52Var, null, b00.a.b(d53.a), b80Var != null ? b80Var.a : j2, ih1Var, 48, 0);
            }
            ih1Var.q(false);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: wb5
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(i2 | 1);
                    yb5.j(qb5.this, z, g53Var, (ih1) obj, Z);
                    return t45.a;
                }
            };
        }
    }

    public static final String k(int i2) {
        return i2 + "°";
    }

    public static final long l(ih1 ih1Var) {
        return b80.b(0.6f, ((b80) ih1Var.j(vd0.a)).a);
    }
}
