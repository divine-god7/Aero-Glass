package defpackage;

import android.content.res.Configuration;
import android.icu.text.MeasureFormat;
import android.icu.util.Measure;
import android.icu.util.MeasureUnit;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class m74 {
    public static final long a = x92.c(4278879487L);
    public static final List b = w70.R(6, 18);
    public static final List c = w70.R(6, 12, 18);

    public static final void a(go goVar, Locale locale, long j, ih1 ih1Var, int i) {
        s32 s32Var;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(428697592);
        int i2 = i | (ih1Var2.f(goVar) ? 4 : 2) | (ih1Var2.f(locale) ? 32 : 16) | (ih1Var2.e(j) ? 256 : 128);
        if (ih1Var2.U(i2 & 1, (i2 & 147) != 146)) {
            u44 a2 = t44.a(new np(8.0f, true, new kp((byte) 0)), g70.z, ih1Var2, 54);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            d53 d53Var = d53.a;
            g53 U = w70.U(ih1Var2, d53Var);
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
            if (goVar == null) {
                ih1Var2.d0(1952207608);
                wz.a(b33.p(th4.k(d53Var, 20.0f), b80.b(0.3f, j), new qe0(5.0f)), ih1Var2, 0);
                nv4.b("--", null, j, 0L, 0L, null, 0L, 0, false, 1, 0, uo.k, ih1Var, (i2 & 896) | 6, 24576, 114682);
                ih1Var2 = ih1Var;
                ih1Var2.q(false);
            } else {
                ih1Var2.d0(1952425724);
                bk bkVar = goVar.a;
                ot2 ot2Var = (ot2) ih1Var2.j(ps1.a);
                if (ot2Var == null || (s32Var = ot2Var.e) == null) {
                    s32Var = av1.v;
                }
                rk.a(bkVar, s32Var, null, 20.0f, false, ih1Var2, 3072, 20);
                nv4.b(e(goVar.b, locale), null, j, 0L, 0L, null, 0L, 0, false, 1, 0, uo.k, ih1Var, i2 & 896, 24576, 114682);
                ih1Var2 = ih1Var;
                ih1Var2.q(false);
            }
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new o7((Object) goVar, (Object) locale, j, i, (byte) 4);
        }
    }

    public static final void b(ZonedDateTime zonedDateTime, ih1 ih1Var, int i) {
        ih1 ih1Var2;
        ih1Var.e0(-344354419);
        int i2 = (ih1Var.f(zonedDateTime) ? 4 : 2) | i;
        if (ih1Var.U(i2 & 1, (i2 & 3) != 2)) {
            ot2 ot2Var = (ot2) ih1Var.j(ps1.a);
            ne0 ne0Var = null;
            q72 q72Var = ot2Var != null ? ot2Var.g : null;
            int b0 = ps1.b0(ih1Var);
            Boolean bool = Boolean.TRUE;
            Integer valueOf = Integer.valueOf(b0);
            boolean h = ih1Var.h(q72Var);
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (h || P == g70Var) {
                P = new p((Object) q72Var, ne0Var, (byte) 25);
                ih1Var.m0(P);
            }
            pg1 pg1Var = (pg1) P;
            ih1Var2 = ih1Var;
            w83 Q = or4.Q(bool, q72Var, valueOf, pg1Var, ih1Var2, 6);
            j74 j74Var = j74.d;
            Boolean bool2 = (Boolean) Q.getValue();
            bool2.booleanValue();
            Object[] objArr = {q72Var, bool2, zonedDateTime, Integer.valueOf(b0)};
            boolean h2 = ih1Var2.h(q72Var) | ((i2 & 14) == 4);
            Object P2 = ih1Var2.P();
            if (h2 || P2 == g70Var) {
                P2 = new o9(q72Var, zonedDateTime, (ne0) null, (byte) 14);
                ih1Var2.m0(P2);
            }
            c((j74) or4.S(j74Var, objArr, (pg1) P2, ih1Var2).getValue(), ((Boolean) Q.getValue()).booleanValue(), ih1Var2, 0);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new yq1(zonedDateTime, i, (byte) 3);
        }
    }

    public static final void c(j74 j74Var, boolean z, ih1 ih1Var, int i) {
        j74 j74Var2;
        boolean z2;
        ih1 ih1Var2;
        j74Var.getClass();
        ih1Var.e0(-624171829);
        int i2 = (ih1Var.f(j74Var) ? 4 : 2) | i | (ih1Var.g(z) ? 32 : 16);
        if (ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            j74Var2 = j74Var;
            z2 = z;
            ih1Var2 = ih1Var;
            ux5.a(th4.c, null, d7.I(286083745, new k74(z, b80.b(0.6f, ((b80) ih1Var.j(vd0.a)).a), j74Var2, ((Configuration) ih1Var.j(e7.a)).getLocales().get(0)), ih1Var), ih1Var2, 3078, 6);
        } else {
            j74Var2 = j74Var;
            z2 = z;
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new rz4(j74Var2, z2, i, (byte) 6);
        }
    }

    public static final void d(List list, List list2, g53 g53Var, ih1 ih1Var, int i) {
        sf2 sf2Var;
        eb0 eb0Var;
        eb0 eb0Var2;
        List list3;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-772836553);
        int i2 = i | (ih1Var2.f(list) ? 4 : 2) | (ih1Var2.f(list2) ? 32 : 16) | (ih1Var2.f(g53Var) ? 256 : 128);
        if (ih1Var2.U(i2 & 1, (i2 & 147) != 146)) {
            boolean b2 = ly4.b(ih1Var2);
            Locale locale = ((Configuration) ih1Var2.j(e7.a)).getLocales().get(0);
            long j = ((b80) ih1Var2.j(vd0.a)).a;
            iw4 a2 = iw4.a(uo.l, b80.b(0.6f, j), 0L, null, null, 0L, null, 0L, null, 0, 16777214);
            boolean f = ih1Var2.f(locale) | ih1Var2.g(b2);
            Object P = ih1Var2.P();
            g70 g70Var = yb0.a;
            if (f || P == g70Var) {
                P = DateTimeFormatter.ofPattern(b2 ? "H:mm" : "h a", locale);
                ih1Var2.m0(P);
            }
            DateTimeFormatter dateTimeFormatter = (DateTimeFormatter) P;
            lp lpVar = x92.b;
            fy fyVar = g70.B;
            y80 a3 = w80.a(lpVar, fyVar, ih1Var2, 0);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            g53 U = w70.U(ih1Var2, g53Var);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z = ih1Var2.S;
            sf2 sf2Var2 = gl2.g0;
            if (z) {
                ih1Var2.k(sf2Var2);
            } else {
                ih1Var2.p0();
            }
            eb0 eb0Var3 = c53.t;
            lo4.d(eb0Var3, ih1Var2, a3);
            eb0 eb0Var4 = c53.s;
            lo4.d(eb0Var4, ih1Var2, l);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var5 = c53.u;
            lo4.d(eb0Var5, ih1Var2, valueOf);
            lo4.c(ih1Var2);
            eb0 eb0Var6 = c53.r;
            lo4.d(eb0Var6, ih1Var2, U);
            DateTimeFormatter dateTimeFormatter2 = dateTimeFormatter;
            g53 d = th4.d(new wl2(1.0f, true), 1.0f);
            u44 a4 = t44.a(x92.a, g70.y, ih1Var2, 0);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, d);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var2);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var3, ih1Var2, a4);
            lo4.d(eb0Var4, ih1Var2, l2);
            ru3.u(hashCode2, ih1Var2, eb0Var5, ih1Var2);
            lo4.d(eb0Var6, ih1Var2, U2);
            g53 b3 = th4.b(new wl2(1.0f, true), 1.0f);
            boolean e = ih1Var2.e(j) | ((i2 & 112) == 32) | ((i2 & 14) == 4);
            Object P2 = ih1Var2.P();
            if (e || P2 == g70Var) {
                sf2Var = sf2Var2;
                eb0Var = eb0Var4;
                eb0Var2 = eb0Var3;
                in inVar = new in((byte) 5, j, list2, list);
                list3 = list2;
                ih1Var2.m0(inVar);
                P2 = inVar;
            } else {
                sf2Var = sf2Var2;
                eb0Var = eb0Var4;
                list3 = list2;
                eb0Var2 = eb0Var3;
            }
            boolean z2 = false;
            n63.b(b3, (bg1) P2, ih1Var2, 0);
            d53 d53Var = d53.a;
            g53 G = u42.G(th4.b(d53Var, 1.0f), 4.0f, 0.0f, 0.0f, 0.0f, 14);
            y80 a5 = w80.a(x92.f, fyVar, ih1Var2, 6);
            int hashCode3 = Long.hashCode(ih1Var2.T);
            to3 l3 = ih1Var2.l();
            g53 U3 = w70.U(ih1Var2, G);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var2, ih1Var2, a5);
            lo4.d(eb0Var, ih1Var2, l3);
            ru3.u(hashCode3, ih1Var2, eb0Var5, ih1Var2);
            lo4.d(eb0Var6, ih1Var2, U3);
            ih1Var2.d0(1025515864);
            for (Iterator it = w70.R("60m", "30m", "0").iterator(); it.hasNext(); it = it) {
                ih1 ih1Var3 = ih1Var2;
                nv4.b((String) it.next(), null, 0L, 0L, 0L, null, 0L, 0, false, 1, 0, a2, ih1Var3, 0, 24576, 114686);
                dateTimeFormatter2 = dateTimeFormatter2;
                z2 = z2;
                ih1Var2 = ih1Var3;
            }
            ge.n(ih1Var2, z2, true, true);
            ux5.a(u42.G(th4.d(d53Var, 1.0f), 0.0f, 2.0f, 0.0f, 0.0f, 13), null, d7.I(-279462165, new hk1(list3, dateTimeFormatter2, a2, (byte) 8), ih1Var2), ih1Var2, 3078, 6);
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new l74((byte) 0, i, list, list2, g53Var);
        }
    }

    public static final String e(long j, Locale locale) {
        locale.getClass();
        long j2 = j / 60000;
        MeasureFormat measureFormat = MeasureFormat.getInstance(locale, MeasureFormat.FormatWidth.NARROW);
        long j3 = j2 / 60;
        long j4 = j2 % 60;
        if (j3 > 0) {
            String formatMeasures = measureFormat.formatMeasures(new Measure(Long.valueOf(j3), MeasureUnit.HOUR), new Measure(Long.valueOf(j4), MeasureUnit.MINUTE));
            formatMeasures.getClass();
            return formatMeasures;
        }
        String formatMeasures2 = measureFormat.formatMeasures(new Measure(Long.valueOf(j4), MeasureUnit.MINUTE));
        formatMeasures2.getClass();
        return formatMeasures2;
    }
}
