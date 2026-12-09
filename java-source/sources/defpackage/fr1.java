package defpackage;

import android.media.MediaCodecInfo;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.siddastic.launcher.HomeActivity;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class fr1 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ fr1(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        long j;
        String e;
        int i;
        byte b = this.o;
        zf1 zf1Var = gl2.g0;
        t31 t31Var = t31.o;
        g70 g70Var = yb0.a;
        byte b2 = 18;
        d53 d53Var = d53.a;
        String str = null;
        t45 t45Var = t45.a;
        Object obj4 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                eb0 eb0Var = c53.r;
                eb0 eb0Var2 = c53.u;
                eb0 eb0Var3 = c53.s;
                eb0 eb0Var4 = c53.t;
                List list = (List) obj4;
                e00 e00Var = (e00) obj;
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                e00Var.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= ih1Var.f(e00Var) ? 4 : 2;
                }
                if (!ih1Var.U(intValue & 1, (intValue & 19) != 18)) {
                    ih1Var.X();
                } else if (ey0.a(e00Var.c(), e00Var.b() * 1.3f) >= 0) {
                    ih1Var.d0(287918483);
                    float c = e00Var.c() * 0.063f;
                    float f = 2.0f * c;
                    float f2 = ((ey0) or4.J(new ey0(e00Var.b() * 0.405f), new ey0(ru3.B(ps1.b0, 3.0f, e00Var.c() - f, 4.0f)))).o;
                    float B = ru3.B(f2, 4.0f, e00Var.c() - f, 3.0f);
                    g53 G = u42.G(u42.E(th4.d(d53Var, 1.0f), c, 0.0f, 2), 0.0f, e00Var.b() * 0.155f, 0.0f, 0.0f, 13);
                    u44 a = t44.a(new np(B, true, new kp((byte) 0)), g70.y, ih1Var, 0);
                    int hashCode = Long.hashCode(ih1Var.T);
                    to3 l = ih1Var.l();
                    g53 U = w70.U(ih1Var, G);
                    sb0.d.getClass();
                    ih1Var.g0();
                    if (ih1Var.S) {
                        ih1Var.k(zf1Var);
                    } else {
                        ih1Var.p0();
                    }
                    lo4.d(eb0Var4, ih1Var, a);
                    lo4.d(eb0Var3, ih1Var, l);
                    ru3.u(hashCode, ih1Var, eb0Var2, ih1Var);
                    lo4.d(eb0Var, ih1Var, U);
                    ih1Var.d0(394366239);
                    Iterator it = v70.K0(list, 4).iterator();
                    while (it.hasNext()) {
                        ps1.l((i61) it.next(), f2, ih1Var, 0);
                    }
                    ge.n(ih1Var, false, true, false);
                } else {
                    ih1Var.d0(288658143);
                    float f3 = ((ey0) or4.J(new ey0(e00Var.c()), new ey0(e00Var.b()))).o * 0.47f;
                    c81 c81Var = th4.c;
                    i33 c2 = wz.c(g70.t, false);
                    int hashCode2 = Long.hashCode(ih1Var.T);
                    to3 l2 = ih1Var.l();
                    g53 U2 = w70.U(ih1Var, c81Var);
                    sb0.d.getClass();
                    ih1Var.g0();
                    if (ih1Var.S) {
                        ih1Var.k(zf1Var);
                    } else {
                        ih1Var.p0();
                    }
                    lo4.d(eb0Var4, ih1Var, c2);
                    lo4.d(eb0Var3, ih1Var, l2);
                    ru3.u(hashCode2, ih1Var, eb0Var2, ih1Var);
                    lo4.d(eb0Var, ih1Var, U2);
                    ps1.l((i61) v70.v0(list), f3, ih1Var, 0);
                    ih1Var.q(true);
                    ih1Var.q(false);
                }
                return t45Var;
            case 1:
                Integer num = (Integer) obj4;
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                ((w44) obj).getClass();
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 17) != 16)) {
                    nv4.b(ho4.d(num.intValue(), ih1Var2), null, 0L, 0L, 0L, null, 0L, 0, false, 1, 0, null, ih1Var2, 0, 24576, 245758);
                } else {
                    ih1Var2.X();
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((iz1) obj4).k((Throwable) obj);
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                mh0 mh0Var = (mh0) obj4;
                int intValue3 = ((Integer) obj).intValue();
                int intValue4 = ((Integer) obj2).intValue();
                boolean booleanValue = ((Boolean) obj3).booleanValue();
                if (!booleanValue) {
                    mh0Var.I.b(intValue3);
                }
                if (!booleanValue) {
                    mh0Var.I.b(intValue4);
                }
                if (mh0Var.H) {
                    long j2 = mh0Var.F.b;
                    int i2 = aw4.c;
                    if (intValue3 != ((int) (j2 >> 32)) || intValue4 != ((int) (j2 & 4294967295L))) {
                        int min = Math.min(intValue3, intValue4);
                        nu1 nu1Var = nu1.o;
                        if (min >= 0 && Math.max(intValue3, intValue4) <= mh0Var.F.a.p.length()) {
                            if (booleanValue || intValue3 == intValue4) {
                                tu4 tu4Var = mh0Var.J;
                                tu4Var.u(false);
                                tu4Var.r(nu1Var);
                            } else {
                                mh0Var.J.e(true);
                            }
                            mh0Var.G.v.k(new bv4(mh0Var.F.a, im4.a(intValue3, intValue4), (aw4) null));
                            return Boolean.valueOf(r14);
                        }
                        tu4 tu4Var2 = mh0Var.J;
                        tu4Var2.u(false);
                        tu4Var2.r(nu1Var);
                    }
                }
                r14 = false;
                return Boolean.valueOf(r14);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((bg1) obj4).k(new qc3(((xs3) obj2).c));
                return t45Var;
            case 5:
                g4 g4Var = (g4) obj4;
                ih1 ih1Var3 = (ih1) obj2;
                int intValue5 = ((Integer) obj3).intValue();
                ((w44) obj).getClass();
                if (ih1Var3.U(intValue5 & 1, (intValue5 & 17) != 16)) {
                    String str2 = g4Var.a;
                    iw4 a2 = iw4.a(uo.f, 0L, 0L, qe1.u, null, 0L, null, 0L, null, 0, 16777211);
                    if (g4Var.c) {
                        ih1Var3.d0(-1140341167);
                        j = ml1.a(ih1Var3).f;
                        ih1Var3.q(false);
                    } else {
                        ih1Var3.d0(-1140340214);
                        ih1Var3.q(false);
                        j = b80.l;
                    }
                    nv4.b(str2, null, j, 0L, 0L, null, 0L, 2, false, 1, 0, a2, ih1Var3, 0, 24960, 110586);
                } else {
                    ih1Var3.X();
                }
                return t45Var;
            case 6:
                al1 al1Var = (al1) obj4;
                ih1 ih1Var4 = (ih1) obj2;
                int intValue6 = ((Integer) obj3).intValue();
                ((cn2) obj).getClass();
                if (ih1Var4.U(intValue6 & 1, (intValue6 & 17) != 16)) {
                    float h = al1Var.b.h();
                    List list2 = ui1.a;
                    j70 j70Var = new j70(0.0f, w70.G(list2));
                    Object P = ih1Var4.P();
                    if (P == g70Var) {
                        P = qk1.v;
                        ih1Var4.m0(P);
                    }
                    bg1 bg1Var = (bg1) ((ah1) P);
                    boolean f4 = ih1Var4.f(al1Var);
                    Object P2 = ih1Var4.P();
                    if (f4 || P2 == g70Var) {
                        P2 = new w((Object) al1Var, (byte) 27);
                        ih1Var4.m0(P2);
                    }
                    zk1.c(2131756131, h, j70Var, bg1Var, (bg1) P2, null, list2.size() - 2, ih1Var4, 3072, 32);
                } else {
                    ih1Var4.X();
                }
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                if1 if1Var = (if1) obj4;
                ih1 ih1Var5 = (ih1) obj2;
                int intValue7 = ((Integer) obj3).intValue();
                ((w44) obj).getClass();
                if (ih1Var5.U(intValue7 & 1, (intValue7 & 17) != 16)) {
                    if (if1Var == null) {
                        ih1Var5.d0(1718866606);
                    } else {
                        ih1Var5.d0(1718866607);
                        str = ho4.e(2131756129, new Object[]{Integer.valueOf(if1Var.a), Float.valueOf(if1Var.b), Float.valueOf(if1Var.c), Float.valueOf(if1Var.d), Integer.valueOf(if1Var.e)}, ih1Var5);
                    }
                    ih1Var5.q(false);
                    if (str == null) {
                        str = ru3.l(ih1Var5, 1302374126, 2131756130, ih1Var5, false);
                    } else {
                        ih1Var5.d0(1302372917);
                        ih1Var5.q(false);
                    }
                    nv4.b(str, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, ih1Var5, 0, 0, 262142);
                } else {
                    ih1Var5.X();
                }
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                g53 g53Var = (g53) obj4;
                qg1 qg1Var = (qg1) obj;
                ih1 ih1Var6 = (ih1) obj2;
                int intValue8 = ((Integer) obj3).intValue();
                qg1Var.getClass();
                if ((intValue8 & 6) == 0) {
                    intValue8 |= ih1Var6.h(qg1Var) ? 4 : 2;
                }
                if (ih1Var6.U(intValue8 & 1, (intValue8 & 19) != 18)) {
                    g53 E = u42.E(b33.p(d7.g(th4.g(th4.d(g53Var, 1.0f), 44.0f, 0.0f, 2), q44.a), x92.H(((b80) ih1Var6.j(vd0.a)).a) > 0.5f ? ro.s : ro.r, e44.c), 14.0f, 0.0f, 2);
                    int i3 = ((intValue8 << 9) & 7168) | 432;
                    u44 a3 = t44.a(new np(8.0f, true, new kp((byte) 0)), g70.z, ih1Var6, 54);
                    int hashCode3 = Long.hashCode(ih1Var6.T);
                    to3 l3 = ih1Var6.l();
                    g53 U3 = w70.U(ih1Var6, E);
                    sb0.d.getClass();
                    ih1Var6.g0();
                    if (ih1Var6.S) {
                        ih1Var6.k(zf1Var);
                    } else {
                        ih1Var6.p0();
                    }
                    lo4.d(c53.t, ih1Var6, a3);
                    lo4.d(c53.s, ih1Var6, l3);
                    lo4.d(c53.u, ih1Var6, Integer.valueOf(hashCode3));
                    lo4.c(ih1Var6);
                    lo4.d(c53.r, ih1Var6, U3);
                    qg1Var.e(x44.a, ih1Var6, Integer.valueOf(((i3 >> 6) & 112) | 6));
                    ih1Var6.q(true);
                } else {
                    ih1Var6.X();
                }
                return t45Var;
            case 9:
                HomeActivity homeActivity = (HomeActivity) obj4;
                ic5 ic5Var = (ic5) obj;
                jk4 jk4Var = (jk4) obj2;
                int intValue9 = ((Integer) obj3).intValue();
                int i4 = HomeActivity.J0;
                ic5Var.getClass();
                jk4Var.getClass();
                y4 u = homeActivity.u();
                Map singletonMap = Collections.singletonMap("kind", "android");
                singletonMap.getClass();
                u.a(new c5("widget_add", singletonMap));
                f44 f44Var = homeActivity.t0;
                if (f44Var != null) {
                    homeActivity.t(f44Var.h(ic5Var, jk4Var, intValue9, null));
                    return t45Var;
                }
                x92.g0("widgetAdder");
                throw null;
            case 10:
                hs3 hs3Var = (hs3) obj4;
                ih1 ih1Var7 = (ih1) obj2;
                int intValue10 = ((Integer) obj3).intValue();
                ((z80) obj).getClass();
                if (!ih1Var7.U(intValue10 & 1, (intValue10 & 17) != 16)) {
                    ih1Var7.X();
                } else if (hs3Var.equals(es3.a)) {
                    ih1Var7.d0(-1093611735);
                    ih1Var7.q(false);
                } else if (hs3Var instanceof fs3) {
                    ih1Var7.d0(457841421);
                    Float f5 = ((fs3) hs3Var).a;
                    Integer valueOf = f5 != null ? Integer.valueOf(b33.W(f5.floatValue() * 100.0f)) : null;
                    if (valueOf == null) {
                        e = ru3.l(ih1Var7, 457976674, 2131756306, ih1Var7, false);
                    } else {
                        ih1Var7.d0(458073425);
                        e = ho4.e(2131756307, new Object[]{valueOf}, ih1Var7);
                        ih1Var7.q(false);
                    }
                    nv4.b(e, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.g, ih1Var7, 0, 0, 131070);
                    ih1Var7.q(false);
                } else {
                    if (!hs3Var.equals(gs3.a)) {
                        throw ge.e(-1093612930, ih1Var7, false);
                    }
                    ih1Var7.d0(-1093594805);
                    nv4.b(ho4.d(2131756310, ih1Var7), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.g, ih1Var7, 0, 0, 131070);
                    ih1Var7.q(false);
                }
                return t45Var;
            case 11:
                k33 k33Var = (k33) obj;
                d33 d33Var = (d33) obj2;
                k33Var.getClass();
                d33Var.getClass();
                ar3 e2 = d33Var.e(((od0) obj3).a);
                return k33Var.z0(e2.o, b33.W(((Number) ((re) obj4).d()).floatValue() * e2.p), t31Var, new eq(e2, (byte) 5));
            case w17.c /* 12 */:
                w83 w83Var = (w83) obj4;
                ih1 ih1Var8 = (ih1) obj2;
                int intValue11 = ((Integer) obj3).intValue();
                ((z80) obj).getClass();
                if (ih1Var8.U(intValue11 & 1, (intValue11 & 17) != 16)) {
                    cz2 cz2Var = (cz2) w83Var.getValue();
                    Object P3 = ih1Var8.P();
                    if (P3 == g70Var) {
                        P3 = new uw1(w83Var, (byte) 11);
                        ih1Var8.m0(P3);
                    }
                    sx2.f(cz2Var, (bg1) P3, ih1Var8, 48);
                } else {
                    ih1Var8.X();
                }
                return t45Var;
            case 13:
                return Boolean.valueOf(((MediaCodecInfo.VideoCapabilities) obj4).areSizeAndRateSupported(((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Integer) obj3).intValue()));
            case 14:
                k33 k33Var2 = (k33) obj;
                d33 d33Var2 = (d33) obj2;
                od0 od0Var = (od0) obj3;
                k33Var2.getClass();
                d33Var2.getClass();
                int h2 = ((qm3) obj4).h();
                int i5 = h2 < 1 ? 1 : h2;
                ar3 e3 = d33Var2.e(od0.a(od0Var.a, i5, i5, 0, 0, 12));
                return k33Var2.z0(e3.o, e3.p, t31Var, new eq(e3, (byte) 6));
            case ho4.e /* 15 */:
                lo loVar = (lo) obj4;
                ih1 ih1Var9 = (ih1) obj2;
                ((Integer) obj3).getClass();
                ih1Var9.d0(-102778667);
                Object P4 = ih1Var9.P();
                Object obj5 = P4;
                if (P4 == g70Var) {
                    ai0 y = kp0.y(ih1Var9);
                    ih1Var9.m0(y);
                    obj5 = y;
                }
                ai0 ai0Var = (ai0) obj5;
                Object P5 = ih1Var9.P();
                Object obj6 = P5;
                if (P5 == g70Var) {
                    tm3 x = ux5.x(null);
                    ih1Var9.m0(x);
                    obj6 = x;
                }
                w83 w83Var2 = (w83) obj6;
                w83 F = ux5.F(loVar, ih1Var9);
                boolean f6 = ih1Var9.f(null);
                Object P6 = ih1Var9.P();
                Object obj7 = P6;
                if (f6 || P6 == g70Var) {
                    he4 he4Var = new he4(w83Var2, (byte) 7);
                    ih1Var9.m0(he4Var);
                    obj7 = he4Var;
                }
                kp0.i(null, (bg1) obj7, ih1Var9);
                boolean h3 = ih1Var9.h(ai0Var) | ih1Var9.f(null) | ih1Var9.f(F);
                Object P7 = ih1Var9.P();
                Object obj8 = P7;
                if (h3 || P7 == g70Var) {
                    ag0 ag0Var = new ag0(ai0Var, w83Var2, F);
                    ih1Var9.m0(ag0Var);
                    obj8 = ag0Var;
                }
                g53 a4 = tq4.a(d53Var, null, (PointerInputEventHandler) obj8);
                ih1Var9.q(false);
                return a4;
            case 16:
                tu4 tu4Var3 = (tu4) obj4;
                g53 g53Var2 = (g53) obj;
                ih1 ih1Var10 = (ih1) obj2;
                ((Integer) obj3).getClass();
                ih1Var10.d0(1980580247);
                tu0 tu0Var = (tu0) ih1Var10.j(qc0.h);
                Object P8 = ih1Var10.P();
                Object obj9 = P8;
                if (P8 == g70Var) {
                    tm3 x2 = ux5.x(new b92(0L));
                    ih1Var10.m0(x2);
                    obj9 = x2;
                }
                w83 w83Var3 = (w83) obj9;
                boolean h4 = ih1Var10.h(tu4Var3);
                Object P9 = ih1Var10.P();
                Object obj10 = P9;
                if (h4 || P9 == g70Var) {
                    qq3 qq3Var = new qq3((Object) tu4Var3, (Object) w83Var3, (byte) 12);
                    ih1Var10.m0(qq3Var);
                    obj10 = qq3Var;
                }
                zf1 zf1Var2 = (zf1) obj10;
                boolean f7 = ih1Var10.f(tu0Var);
                Object P10 = ih1Var10.P();
                Object obj11 = P10;
                if (f7 || P10 == g70Var) {
                    wu4 wu4Var = new wu4(tu0Var, w83Var3, r5 ? (byte) 1 : (byte) 0);
                    ih1Var10.m0(wu4Var);
                    obj11 = wu4Var;
                }
                ig igVar = qa4.a;
                g53 u2 = w70.u(g53Var2, new my2(zf1Var2, (bg1) obj11, b2));
                ih1Var10.q(false);
                return u2;
            case 17:
                os0 os0Var = (os0) obj4;
                fu0 fu0Var = (fu0) obj;
                ih1 ih1Var11 = (ih1) obj2;
                int intValue12 = ((Integer) obj3).intValue();
                fu0Var.getClass();
                if ((intValue12 & 6) == 0) {
                    intValue12 |= ih1Var11.f(fu0Var) ? 4 : 2;
                }
                if (ih1Var11.U(intValue12 & 1, (intValue12 & 19) != 18)) {
                    ez4.a(fu0Var, os0Var, ih1Var11, intValue12 & 14);
                } else {
                    ih1Var11.X();
                }
                return t45Var;
            case 18:
                uz4 uz4Var = (uz4) obj4;
                ih1 ih1Var12 = (ih1) obj2;
                int intValue13 = ((Integer) obj3).intValue();
                ((cn2) obj).getClass();
                if (ih1Var12.U(intValue13 & 1, (intValue13 & 17) != 16)) {
                    nv4.b(ho4.d(2131755889, ih1Var12), u42.G(u42.C(th4.d(d53Var, 1.0f), 16.0f), 0.0f, 24.0f, 0.0f, 0.0f, 13), uz4Var.f, 0L, 0L, null, 0L, 0, false, 0, 0, uo.f, ih1Var12, 48, 0, 131064);
                } else {
                    ih1Var12.X();
                }
                return t45Var;
            case 19:
                m11 m11Var = (m11) obj4;
                ih1 ih1Var13 = (ih1) obj2;
                int intValue14 = ((Integer) obj3).intValue();
                ((w44) obj).getClass();
                if (ih1Var13.U(intValue14 & 1, (intValue14 & 17) != 16)) {
                    int ordinal = m11Var.ordinal();
                    if (ordinal == 0) {
                        i = 2131755402;
                    } else if (ordinal == 1) {
                        i = 2131755401;
                    } else {
                        if (ordinal != 2) {
                            g24.c();
                            return null;
                        }
                        i = 2131755403;
                    }
                    nv4.b(ho4.d(i, ih1Var13), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, ih1Var13, 0, 0, 262142);
                } else {
                    ih1Var13.X();
                }
                return t45Var;
            default:
                d52 d52Var = (d52) obj4;
                ih1 ih1Var14 = (ih1) obj2;
                int intValue15 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var14.U(intValue15 & 1, (intValue15 & 17) != 16)) {
                    r32.a(d52Var, null, th4.k(d53Var, tg5.f), 0L, ih1Var14, 432, 8);
                } else {
                    ih1Var14.X();
                }
                return t45Var;
        }
    }
}
