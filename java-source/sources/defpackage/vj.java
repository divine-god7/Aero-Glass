package defpackage;

import android.text.format.DateFormat;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class vj implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ vj(f94 f94Var, nu nuVar, bm4 bm4Var, s32 s32Var) {
        this.o = (byte) 11;
        this.p = f94Var;
        this.r = nuVar;
        this.s = bm4Var;
        this.q = s32Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        int i;
        boolean z;
        boolean z2;
        Object obj4;
        byte b = this.o;
        sf2 sf2Var = gl2.g0;
        g70 g70Var = yb0.a;
        byte b2 = 17;
        t45 t45Var = t45.a;
        Object obj5 = this.s;
        Object obj6 = this.q;
        Object obj7 = this.p;
        Object obj8 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                bk bkVar = (bk) obj7;
                s32 s32Var = (s32) obj6;
                w83 w83Var = (w83) obj8;
                bg1 bg1Var = (bg1) obj5;
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((z80) obj).getClass();
                if (ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                    d53 d53Var = d53.a;
                    g53 d = th4.d(d53Var, 1.0f);
                    y80 a = w80.a(x92.b, g70.C, ih1Var, 48);
                    int hashCode = Long.hashCode(ih1Var.T);
                    to3 l = ih1Var.l();
                    g53 U = w70.U(ih1Var, d);
                    sb0.d.getClass();
                    ih1Var.g0();
                    if (ih1Var.S) {
                        ih1Var.k(sf2Var);
                    } else {
                        ih1Var.p0();
                    }
                    lo4.d(c53.t, ih1Var, a);
                    lo4.d(c53.s, ih1Var, l);
                    lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
                    lo4.c(ih1Var);
                    lo4.d(c53.r, ih1Var, U);
                    rk.a(bkVar, s32Var, u42.E(d53Var, 0.0f, 12.0f, 1), 96.0f, false, ih1Var, 3456, 16);
                    vl1.d(null, null, ho4.d(2131755231, ih1Var), 0.0f, d7.I(1264622678, new kk3((Object) w83Var, (Object) bkVar, (byte) 6), ih1Var), ih1Var, 24576, 11);
                    String str = bkVar.h;
                    if (str == null) {
                        ih1Var.d0(979883723);
                        ih1Var.q(false);
                    } else {
                        ih1Var.d0(979883724);
                        vl1.d(u42.G(d53Var, 0.0f, 16.0f, 0.0f, 0.0f, 13), null, null, 0.0f, d7.I(8154060, new yj(str, bg1Var, (byte) 0), ih1Var), ih1Var, 24582, 14);
                        ih1Var.q(false);
                    }
                    ih1Var.q(true);
                } else {
                    ih1Var.X();
                }
                return t45Var;
            case 1:
                pg1 pg1Var = (pg1) obj7;
                he0 he0Var = (he0) obj6;
                qg1 qg1Var = (qg1) obj8;
                zf1 zf1Var = (zf1) obj5;
                ge0 ge0Var = (ge0) obj;
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= ih1Var2.f(ge0Var) ? 4 : 2;
                }
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 19) != 18)) {
                    String str2 = (String) pg1Var.f(ih1Var2, 0);
                    if (ko4.C(str2)) {
                        k72.c("Label must not be blank");
                    }
                    he0Var.getClass();
                    rw5.a.b(str2, Boolean.TRUE, ge0Var, qg1Var, zf1Var, ih1Var2, Integer.valueOf((intValue2 << 9) & 7168));
                } else {
                    ih1Var2.X();
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                kg0 kg0Var = (kg0) obj7;
                si1 si1Var = (si1) obj6;
                te0 te0Var = (te0) obj5;
                w83 w83Var2 = (w83) obj8;
                yf yfVar = (yf) obj;
                ih1 ih1Var3 = (ih1) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                yfVar.getClass();
                if ((intValue3 & 6) == 0) {
                    intValue3 |= (intValue3 & 8) == 0 ? ih1Var3.f(yfVar) : ih1Var3.h(yfVar) ? 4 : 2;
                }
                if (ih1Var3.U(intValue3 & 1, (intValue3 & 19) != 18)) {
                    Set set = kg0Var.d;
                    boolean f = ih1Var3.f(te0Var);
                    Object P = ih1Var3.P();
                    if (f || P == g70Var) {
                        P = new w(te0Var, (byte) 16);
                        ih1Var3.m0(P);
                    }
                    bg1 bg1Var2 = (bg1) P;
                    boolean f2 = ih1Var3.f(w83Var2);
                    Object P2 = ih1Var3.P();
                    if (f2 || P2 == g70Var) {
                        P2 = new tc(w83Var2, (byte) 7);
                        ih1Var3.m0(P2);
                    }
                    cg0.a(set, si1Var, bg1Var2, (zf1) P2, yfVar, ih1Var3, (intValue3 << 12) & 57344);
                } else {
                    ih1Var3.X();
                }
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ru0 ru0Var = (ru0) obj7;
                gu0 gu0Var = (gu0) obj6;
                zf1 zf1Var2 = (zf1) obj8;
                ab0 ab0Var = (ab0) obj5;
                e00 e00Var = (e00) obj;
                ih1 ih1Var4 = (ih1) obj2;
                int intValue4 = ((Integer) obj3).intValue();
                e00Var.getClass();
                if ((intValue4 & 6) == 0) {
                    intValue4 |= ih1Var4.f(e00Var) ? 4 : 2;
                }
                if (ih1Var4.U(1 & intValue4, (intValue4 & 19) != 18)) {
                    long j = e00Var.b;
                    float c = od0.d(j) ? e00Var.c() : 170.0f;
                    float b3 = od0.c(j) ? e00Var.b() : 220.0f;
                    if (ru0Var != null) {
                        if (gu0Var.b == sf1.CARD) {
                            ih1Var4.d0(896967138);
                            ou0.e(gu0Var, ru0Var, zf1Var2, c, b3, ab0Var, ih1Var4, 0);
                            ih1Var4.q(false);
                        } else {
                            ih1Var4.d0(897057162);
                            ou0.b(gu0Var, ru0Var, zf1Var2, c, b3, ab0Var, ih1Var4, 0);
                            ih1Var4.q(false);
                        }
                    }
                } else {
                    ih1Var4.X();
                }
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                String str3 = (String) obj7;
                String str4 = (String) obj6;
                List list = (List) obj8;
                si1 si1Var2 = (si1) obj5;
                ih1 ih1Var5 = (ih1) obj2;
                int intValue5 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var5.U(intValue5 & 1, (intValue5 & 17) != 16)) {
                    d53 d53Var2 = d53.a;
                    g53 G = u42.G(d53Var2, 0.0f, 21.0f, 0.0f, 16.0f, 5);
                    y80 a2 = w80.a(x92.b, g70.B, ih1Var5, 0);
                    int hashCode2 = Long.hashCode(ih1Var5.T);
                    to3 l2 = ih1Var5.l();
                    g53 U2 = w70.U(ih1Var5, G);
                    sb0.d.getClass();
                    ih1Var5.g0();
                    if (ih1Var5.S) {
                        ih1Var5.k(sf2Var);
                    } else {
                        ih1Var5.p0();
                    }
                    lo4.d(c53.t, ih1Var5, a2);
                    lo4.d(c53.s, ih1Var5, l2);
                    lo4.d(c53.u, ih1Var5, Integer.valueOf(hashCode2));
                    lo4.c(ih1Var5);
                    lo4.d(c53.r, ih1Var5, U2);
                    iw4 iw4Var = uo.e;
                    float f3 = ip1.a;
                    g53 E = u42.E(d53Var2, 30.0f, 0.0f, 2);
                    Object P3 = ih1Var5.P();
                    if (P3 == g70Var) {
                        P3 = new b71((byte) 6);
                        ih1Var5.m0(P3);
                    }
                    nv4.b(str3, va4.b(E, false, (bg1) P3), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, iw4Var, ih1Var5, 0, 0, 131068);
                    if (str4 != null) {
                        ih1Var5.d0(-2018109260);
                        nv4.b(str4, u42.G(ef6.c(new wl2(1.0f, false), ef6.b(ih1Var5), true), 30.0f, 7.0f, 30.0f, 0.0f, 8), b80.b(0.6f, ((b80) ih1Var5.j(vd0.a)).a), 0L, 0L, null, 0L, 0, false, 0, 0, uo.h, ih1Var5, 0, 0, 131064);
                        i = 0;
                        ih1Var5.q(false);
                    } else {
                        i = 0;
                        ih1Var5.d0(-2017384821);
                        ih1Var5.q(false);
                    }
                    b26.a(list, si1Var2, u42.G(d53Var2, 16.0f, 19.0f, 16.0f, 0.0f, 8), ih1Var5, i);
                    ih1Var5.q(true);
                } else {
                    ih1Var5.X();
                }
                return t45Var;
            case 5:
                ArrayList arrayList = (ArrayList) obj7;
                mo1 mo1Var = (mo1) obj6;
                si1 si1Var3 = (si1) obj8;
                al1 al1Var = (al1) obj5;
                ih1 ih1Var6 = (ih1) obj2;
                int intValue6 = ((Integer) obj3).intValue();
                ((ub1) obj).getClass();
                if (ih1Var6.U(intValue6 & 1, (intValue6 & 17) != 16)) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj9 = arrayList.get(i2);
                        i2++;
                        mo1 mo1Var2 = (mo1) obj9;
                        String name = mo1Var2 != null ? mo1Var2.name() : null;
                        if (name == null) {
                            ih1Var6.d0(1620440172);
                            name = ho4.d(2131756156, ih1Var6) + " (" + mo1Var.name() + ")";
                            z = false;
                        } else {
                            z = false;
                            ih1Var6.d0(1620439738);
                        }
                        ih1Var6.q(z);
                        String str5 = name;
                        boolean z3 = ((mo1) al1Var.q.getValue()) == mo1Var2;
                        boolean f4 = ih1Var6.f(al1Var) | ih1Var6.d(mo1Var2 == null ? -1 : mo1Var2.ordinal());
                        Object P4 = ih1Var6.P();
                        if (f4 || P4 == g70Var) {
                            P4 = new ti1(al1Var, mo1Var2, (byte) 3);
                            ih1Var6.m0(P4);
                        }
                        zk1.f(si1Var3, str5, z3, (zf1) P4, ih1Var6, 0);
                    }
                } else {
                    ih1Var6.X();
                }
                return t45Var;
            case 6:
                ZonedDateTime zonedDateTime = (ZonedDateTime) obj7;
                Locale locale = (Locale) obj6;
                e70 e70Var = (e70) obj8;
                String str6 = (String) obj5;
                e00 e00Var2 = (e00) obj;
                ih1 ih1Var7 = (ih1) obj2;
                int intValue7 = ((Integer) obj3).intValue();
                e00Var2.getClass();
                if ((intValue7 & 6) == 0) {
                    intValue7 |= ih1Var7.f(e00Var2) ? 4 : 2;
                }
                if (ih1Var7.U(intValue7 & 1, (intValue7 & 19) != 18)) {
                    boolean z4 = ey0.a(e00Var2.c(), e00Var2.b() * 1.3f) < 0;
                    boolean f5 = ih1Var7.f(zonedDateTime) | ih1Var7.f(locale) | ih1Var7.g(z4);
                    Object P5 = ih1Var7.P();
                    if (f5 || P5 == g70Var) {
                        P5 = DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(locale, z4 ? "EEEdMMM" : "EEEEdMMMM"), locale).format(zonedDateTime);
                        ih1Var7.m0(P5);
                    }
                    String str7 = (String) P5;
                    str6.getClass();
                    str7.getClass();
                    ps1.j(e70Var, str6, str7, ih1Var7, 0);
                } else {
                    ih1Var7.X();
                }
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                uq1 uq1Var = (uq1) obj7;
                ZonedDateTime zonedDateTime2 = (ZonedDateTime) obj6;
                ay ayVar = (ay) obj8;
                String str8 = (String) obj5;
                ih1 ih1Var8 = (ih1) obj2;
                int intValue8 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var8.U(intValue8 & 1, (intValue8 & 17) != 16)) {
                    ps1.s(uq1Var, zonedDateTime2, ayVar, str8, ih1Var8, 0);
                } else {
                    ih1Var8.X();
                }
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                Boolean bool = (Boolean) obj3;
                bool.getClass();
                ((w83) obj8).setValue((vy3) obj);
                ((w83) obj7).setValue((vy3) obj2);
                ((w83) obj6).setValue(bool);
                ((w83) obj5).setValue(Boolean.TRUE);
                return t45Var;
            case 9:
                bm4 bm4Var = (bm4) obj7;
                si1 si1Var4 = (si1) obj8;
                s32 s32Var2 = (s32) obj6;
                nu nuVar = (nu) obj5;
                ih1 ih1Var9 = (ih1) obj2;
                int intValue9 = ((Integer) obj3).intValue();
                ((cn2) obj).getClass();
                if (ih1Var9.U(1 & intValue9, (intValue9 & 17) != 16)) {
                    xf6.k(ho4.d(2131756078, ih1Var9), false, d7.I(-1792803423, new b(bm4Var, si1Var4, s32Var2, nuVar, (byte) 24), ih1Var9), ih1Var9, 432, 0);
                } else {
                    ih1Var9.X();
                }
                return t45Var;
            case 10:
                f94 f94Var = (f94) obj7;
                si1 si1Var5 = (si1) obj8;
                s32 s32Var3 = (s32) obj6;
                nu nuVar2 = (nu) obj5;
                ih1 ih1Var10 = (ih1) obj2;
                int intValue10 = ((Integer) obj3).intValue();
                ((cn2) obj).getClass();
                if (ih1Var10.U(1 & intValue10, (intValue10 & 17) != 16)) {
                    xf6.k(ho4.d(2131756079, ih1Var10), false, d7.I(-1316703287, new b(f94Var, si1Var5, s32Var3, nuVar2, (byte) 23), ih1Var10), ih1Var10, 432, 0);
                } else {
                    ih1Var10.X();
                }
                return t45Var;
            case 11:
                f94 f94Var2 = (f94) obj7;
                nu nuVar3 = (nu) obj8;
                bm4 bm4Var2 = (bm4) obj5;
                s32 s32Var4 = (s32) obj6;
                ih1 ih1Var11 = (ih1) obj2;
                int intValue11 = ((Integer) obj3).intValue();
                ((cn2) obj).getClass();
                if (ih1Var11.U(1 & intValue11, (intValue11 & 17) != 16)) {
                    xf6.k(ho4.d(2131756075, ih1Var11), false, d7.I(1596357488, new b(f94Var2, nuVar3, bm4Var2, s32Var4, (byte) 26), ih1Var11), ih1Var11, 384, 2);
                } else {
                    ih1Var11.X();
                }
                return t45Var;
            case w17.c /* 12 */:
                ck4 ck4Var = (ck4) obj7;
                vp2 vp2Var = (vp2) obj6;
                bv4 bv4Var = (bv4) obj8;
                kx3 kx3Var = (kx3) obj5;
                g53 g53Var = (g53) obj;
                ih1 ih1Var12 = (ih1) obj2;
                ((Integer) obj3).getClass();
                ih1Var12.d0(-84507373);
                boolean booleanValue = ((Boolean) ih1Var12.j(qc0.y)).booleanValue();
                boolean g = ih1Var12.g(booleanValue);
                Object P6 = ih1Var12.P();
                if (g || P6 == g70Var) {
                    P6 = new zk0(booleanValue);
                    ih1Var12.m0(P6);
                }
                zk0 zk0Var = (zk0) P6;
                boolean z5 = ck4Var.a != 16;
                if (((mp2) ((be5) ih1Var12.j(qc0.u))).b() && vp2Var.b() && aw4.c(bv4Var.b) && z5) {
                    ih1Var12.d0(-707487962);
                    rg rgVar = bv4Var.a;
                    aw4 aw4Var = new aw4(bv4Var.b);
                    boolean h = ih1Var12.h(zk0Var);
                    Object P7 = ih1Var12.P();
                    if (h || P7 == g70Var) {
                        P7 = new ej(zk0Var, (ne0) null, b2);
                        ih1Var12.m0(P7);
                    }
                    kp0.o(rgVar, aw4Var, (pg1) P7, ih1Var12);
                    boolean h2 = ih1Var12.h(zk0Var) | ih1Var12.h(kx3Var) | ih1Var12.f(bv4Var) | ih1Var12.h(vp2Var) | ih1Var12.f(ck4Var);
                    Object P8 = ih1Var12.P();
                    if (h2 || P8 == g70Var) {
                        l9 l9Var = new l9(zk0Var, kx3Var, bv4Var, vp2Var, ck4Var);
                        ih1Var12.m0(l9Var);
                        P8 = l9Var;
                    }
                    obj4 = d7.r(g53Var, (bg1) P8);
                    z2 = false;
                    ih1Var12.q(false);
                } else {
                    z2 = false;
                    ih1Var12.d0(-705473241);
                    ih1Var12.q(false);
                    obj4 = d53.a;
                }
                ih1Var12.q(z2);
                return obj4;
            default:
                w83 w83Var3 = (w83) obj8;
                w83 w83Var4 = (w83) obj7;
                y4 y4Var = (y4) obj6;
                uz4 uz4Var = (uz4) obj5;
                ih1 ih1Var13 = (ih1) obj2;
                int intValue12 = ((Integer) obj3).intValue();
                ((cn2) obj).getClass();
                if (ih1Var13.U(intValue12 & 1, (intValue12 & 17) != 16)) {
                    d53 d53Var3 = d53.a;
                    g53 G2 = u42.G(u42.E(or4.e0(d53Var3), 16.0f, 0.0f, 2), 0.0f, 22.0f, 0.0f, 0.0f, 13);
                    y80 a3 = w80.a(x92.b, g70.B, ih1Var13, 0);
                    int hashCode3 = Long.hashCode(ih1Var13.T);
                    to3 l3 = ih1Var13.l();
                    g53 U3 = w70.U(ih1Var13, G2);
                    sb0.d.getClass();
                    ih1Var13.g0();
                    if (ih1Var13.S) {
                        ih1Var13.k(sf2Var);
                    } else {
                        ih1Var13.p0();
                    }
                    lo4.d(c53.t, ih1Var13, a3);
                    lo4.d(c53.s, ih1Var13, l3);
                    lo4.d(c53.u, ih1Var13, Integer.valueOf(hashCode3));
                    lo4.c(ih1Var13);
                    lo4.d(c53.r, ih1Var13, U3);
                    ik.b(ho4.d(2131755938, ih1Var13), null, ih1Var13, 0);
                    String str9 = (String) w83Var3.getValue();
                    boolean f6 = ih1Var13.f(w83Var3) | ih1Var13.f(w83Var4) | ih1Var13.h(y4Var);
                    Object P9 = ih1Var13.P();
                    if (f6 || P9 == g70Var) {
                        P9 = new cy2(y4Var, w83Var3, w83Var4, b2);
                        ih1Var13.m0(P9);
                    }
                    ih6.h(str9, (bg1) P9, uz4Var, u42.G(d53Var3, 0.0f, 30.0f, 0.0f, 0.0f, 13), ih1Var13, 3072);
                    ih1Var13.q(true);
                } else {
                    ih1Var13.X();
                }
                return t45Var;
        }
    }

    public /* synthetic */ vj(pg1 pg1Var, he0 he0Var, qg1 qg1Var, zf1 zf1Var) {
        this.o = (byte) 1;
        this.p = pg1Var;
        this.q = he0Var;
        this.r = qg1Var;
        this.s = zf1Var;
    }

    public /* synthetic */ vj(w83 w83Var, w83 w83Var2, Object obj, Object obj2, byte b) {
        this.o = b;
        this.r = w83Var;
        this.p = w83Var2;
        this.q = obj;
        this.s = obj2;
    }

    public /* synthetic */ vj(kg0 kg0Var, si1 si1Var, te0 te0Var, w83 w83Var) {
        this.o = (byte) 2;
        this.p = kg0Var;
        this.q = si1Var;
        this.s = te0Var;
        this.r = w83Var;
    }

    public /* synthetic */ vj(Object obj, si1 si1Var, s32 s32Var, nu nuVar, byte b) {
        this.o = b;
        this.p = obj;
        this.r = si1Var;
        this.q = s32Var;
        this.s = nuVar;
    }

    public /* synthetic */ vj(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
        this.s = obj4;
    }
}
