package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pm implements rg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ List p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ lg1 s;

    public pm(List list, String str, s32 s32Var, bg1 bg1Var) {
        this.o = (byte) 1;
        this.p = list;
        this.r = str;
        this.q = s32Var;
        this.s = bg1Var;
    }

    @Override // defpackage.rg1
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.o;
        zf1 zf1Var = gl2.g0;
        Object obj5 = yb0.a;
        t45 t45Var = t45.a;
        Object obj6 = this.r;
        Object obj7 = this.q;
        List list = this.p;
        Object obj8 = this.s;
        byte b2 = 1;
        switch (b) {
            case u42.s /* 0 */:
                jm2 jm2Var = (jm2) obj;
                int intValue = ((Number) obj2).intValue();
                ih1 ih1Var = (ih1) obj3;
                int intValue2 = ((Number) obj4).intValue();
                int i = (intValue2 & 6) == 0 ? intValue2 | (ih1Var.f(jm2Var) ? 4 : 2) : intValue2;
                if ((intValue2 & 48) == 0) {
                    i |= ih1Var.d(intValue) ? 32 : 16;
                }
                if (ih1Var.U(i & 1, (i & 147) != 146)) {
                    bk bkVar = (bk) list.get(intValue);
                    ih1Var.d0(-1448782341);
                    qm.i(bkVar, (s32) obj7, (pg1) obj6, (pg1) obj8, ih1Var, 0);
                    ih1Var.q(false);
                    break;
                } else {
                    ih1Var.X();
                    break;
                }
            case 1:
                Object obj9 = (jm2) obj;
                int intValue3 = ((Number) obj2).intValue();
                ih1 ih1Var2 = (ih1) obj3;
                int intValue4 = ((Number) obj4).intValue();
                String str = (String) obj6;
                Object obj10 = (bg1) obj8;
                int i2 = (intValue4 & 6) == 0 ? intValue4 | (ih1Var2.f(obj9) ? (byte) 4 : (byte) 2) : intValue4;
                if ((intValue4 & 48) == 0) {
                    i2 |= ih1Var2.d(intValue3) ? 32 : 16;
                }
                if (ih1Var2.U(i2 & 1, (i2 & 147) != 146)) {
                    String str2 = (String) list.get(intValue3);
                    ih1Var2.d0(-457215237);
                    Object obj11 = ko4.S(so4.o(str2, '_', ' ')).toString();
                    d53 d53Var = d53.a;
                    g53 d = th4.d(d53Var, 1.0f);
                    i33 c = wz.c(g70.t, false);
                    int hashCode = Long.hashCode(ih1Var2.T);
                    to3 l = ih1Var2.l();
                    g53 U = w70.U(ih1Var2, d);
                    sb0.d.getClass();
                    ih1Var2.g0();
                    if (ih1Var2.S) {
                        ih1Var2.k(zf1Var);
                    } else {
                        ih1Var2.p0();
                    }
                    lo4.d(c53.t, ih1Var2, c);
                    lo4.d(c53.s, ih1Var2, l);
                    lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
                    lo4.c(ih1Var2);
                    lo4.d(c53.r, ih1Var2, U);
                    s32 s32Var = (s32) obj7;
                    boolean f = ih1Var2.f(obj10) | ih1Var2.f(str) | ih1Var2.f(str2);
                    Object P = ih1Var2.P();
                    if (f || P == obj5) {
                        P = new lm(obj10, str, str2, b2);
                        ih1Var2.m0(P);
                    }
                    g53 p = e44.p(d53Var, false, null, null, (zf1) P, 15);
                    boolean f2 = ih1Var2.f(obj11);
                    Object P2 = ih1Var2.P();
                    if (f2 || P2 == obj5) {
                        P2 = new ya(obj11, (byte) 3);
                        ih1Var2.m0(P2);
                    }
                    rk.c(str, str2, s32Var, va4.b(p, false, (bg1) P2), 0.0f, ih1Var2, 0);
                    ih1Var2.q(true);
                    ih1Var2.q(false);
                    break;
                } else {
                    ih1Var2.X();
                    break;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                cn2 cn2Var = (cn2) obj;
                int intValue5 = ((Number) obj2).intValue();
                ih1 ih1Var3 = (ih1) obj3;
                int intValue6 = ((Number) obj4).intValue();
                qg1 qg1Var = (qg1) obj8;
                y4 y4Var = (y4) obj6;
                int i3 = (intValue6 & 6) == 0 ? intValue6 | (ih1Var3.f(cn2Var) ? 4 : 2) : intValue6;
                if ((intValue6 & 48) == 0) {
                    i3 |= ih1Var3.d(intValue5) ? 32 : 16;
                }
                if (ih1Var3.U(i3 & 1, (i3 & 147) != 146)) {
                    vy4 vy4Var = (vy4) list.get(intValue5);
                    ih1Var3.d0(1328058908);
                    uz4 uz4Var = (uz4) obj7;
                    boolean h = ih1Var3.h(y4Var) | ih1Var3.f(qg1Var) | ih1Var3.h(vy4Var);
                    Object P3 = ih1Var3.P();
                    if (h || P3 == obj5) {
                        P3 = new lm(y4Var, qg1Var, vy4Var, r15);
                        ih1Var3.m0(P3);
                    }
                    ih6.g(vy4Var, uz4Var, (zf1) P3, ih1Var3, 0);
                    ih1Var3.q(false);
                    break;
                } else {
                    ih1Var3.X();
                    break;
                }
            default:
                cn2 cn2Var2 = (cn2) obj;
                int intValue7 = ((Number) obj2).intValue();
                ih1 ih1Var4 = (ih1) obj3;
                int intValue8 = ((Number) obj4).intValue();
                qg1 qg1Var2 = (qg1) obj8;
                int i4 = (intValue8 & 6) == 0 ? intValue8 | (ih1Var4.f(cn2Var2) ? 4 : 2) : intValue8;
                if ((intValue8 & 48) == 0) {
                    i4 |= ih1Var4.d(intValue7) ? 32 : 16;
                }
                if (ih1Var4.U(i4 & 1, (i4 & 147) != 146)) {
                    List<bz4> list2 = (List) ((ArrayList) list).get(intValue7);
                    ih1Var4.d0(-336677447);
                    g53 G = u42.G(u42.E(d53.a, 16.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 12.0f, 7);
                    u44 a = t44.a(new np(12.0f, true, new kp((byte) 0)), g70.y, ih1Var4, 6);
                    int hashCode2 = Long.hashCode(ih1Var4.T);
                    to3 l2 = ih1Var4.l();
                    g53 U2 = w70.U(ih1Var4, G);
                    sb0.d.getClass();
                    ih1Var4.g0();
                    if (ih1Var4.S) {
                        ih1Var4.k(zf1Var);
                    } else {
                        ih1Var4.p0();
                    }
                    lo4.d(c53.t, ih1Var4, a);
                    lo4.d(c53.s, ih1Var4, l2);
                    lo4.d(c53.u, ih1Var4, Integer.valueOf(hashCode2));
                    lo4.c(ih1Var4);
                    lo4.d(c53.r, ih1Var4, U2);
                    ih1Var4.d0(-890205257);
                    for (bz4 bz4Var : list2) {
                        Set set = (Set) obj7;
                        uz4 uz4Var2 = (uz4) obj6;
                        boolean f3 = ih1Var4.f(qg1Var2) | ih1Var4.d(bz4Var.ordinal());
                        Object P4 = ih1Var4.P();
                        if (f3 || P4 == obj5) {
                            P4 = new na(qg1Var2, bz4Var, (byte) 11);
                            ih1Var4.m0(P4);
                        }
                        ih6.b(bz4Var, set, uz4Var2, (bg1) P4, new wl2(1.0f, true), ih1Var4, 0);
                    }
                    ih1Var4.q(false);
                    if (list2.size() == 1) {
                        ih1Var4.d0(-890193755);
                        ik4.a(ih1Var4, new wl2(1.0f, true));
                    } else {
                        ih1Var4.d0(-1826176680);
                    }
                    ih1Var4.q(false);
                    ih1Var4.q(true);
                    ih1Var4.q(false);
                    break;
                } else {
                    ih1Var4.X();
                    break;
                }
        }
        return t45Var;
    }

    public /* synthetic */ pm(List list, Object obj, Object obj2, lg1 lg1Var, byte b) {
        this.o = b;
        this.p = list;
        this.q = obj;
        this.r = obj2;
        this.s = lg1Var;
    }
}
