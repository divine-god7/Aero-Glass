package defpackage;

import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class l74 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ l74(byte b, int i, Object obj, Object obj2, Object obj3) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        d53 d53Var = d53.a;
        Object obj3 = yb0.a;
        boolean z = true;
        t45 t45Var = t45.a;
        Object obj4 = this.r;
        Object obj5 = this.q;
        Object obj6 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                m74.d((List) obj6, (List) obj5, (g53) obj4, (ih1) obj, e44.Z(1));
                return t45Var;
            case 1:
                bz3 bz3Var = (bz3) obj6;
                x84 x84Var = (x84) obj5;
                float floatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                long i = x84Var.i(x84Var.e(floatValue - bz3Var.o));
                x84 x84Var2 = ((v84) obj4).a;
                bz3Var.o += x84Var.e(x84Var.h(x84Var2.d(x84Var2.k, i, 1)));
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                bf4.b((ym4) obj6, (xe4) obj5, (g53) obj4, (ih1) obj, e44.Z(385));
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                List list = (List) obj6;
                Object obj7 = (nu) obj5;
                s32 s32Var = (s32) obj4;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    int i2 = 0;
                    for (Object obj8 : list) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            w70.g0();
                            throw null;
                        }
                        l61 l61Var = (l61) obj8;
                        String str = l61Var.b;
                        boolean z2 = i2 == 0;
                        kf2 kf2Var = l61Var.a;
                        kf2Var.getClass();
                        g53 V = kp0.V(d53Var, "spotlightFeature_" + kf2Var.name());
                        boolean f = ih1Var.f(obj7) | ih1Var.f(l61Var);
                        Object P = ih1Var.P();
                        if (f || P == obj3) {
                            P = new qq3(obj7, (Object) l61Var, (byte) 6);
                            ih1Var.m0(P);
                        }
                        xf6.j(str, (zf1) P, V, null, z2, false, true, null, null, null, d7.I(1192874312, new dm2(l61Var, s32Var, (byte) 13), ih1Var), ih1Var, 1572864, 936);
                        i2 = i3;
                    }
                } else {
                    ih1Var.X();
                }
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                bm4 bm4Var = (bm4) obj6;
                nu nuVar = (nu) obj5;
                String str2 = (String) obj4;
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    String str3 = bm4Var.a;
                    boolean f2 = ih1Var2.f(nuVar) | ih1Var2.f(bm4Var);
                    Object P2 = ih1Var2.P();
                    if (f2 || P2 == obj3) {
                        P2 = new uk4(nuVar, bm4Var, (byte) 1);
                        ih1Var2.m0(P2);
                    }
                    xf6.j(str3, (zf1) P2, null, null, true, true, false, str2, ry5.b, null, ry5.c, ih1Var2, 100884480, 588);
                } else {
                    ih1Var2.X();
                }
                return t45Var;
            case 5:
                s20 s20Var = (s20) obj6;
                si1 si1Var = (si1) obj5;
                nu nuVar2 = (nu) obj4;
                ih1 ih1Var3 = (ih1) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if (ih1Var3.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                    xf6.a(ho4.e(2131756062, new Object[]{s20Var.a}, ih1Var3), sp6.a(s20Var.b), si1Var, nuVar2, null, ih1Var3, 0, 16);
                } else {
                    ih1Var3.X();
                }
                return t45Var;
            case 6:
                f94 f94Var = (f94) obj6;
                nu nuVar3 = (nu) obj5;
                String str4 = (String) obj4;
                ih1 ih1Var4 = (ih1) obj;
                int intValue4 = ((Integer) obj2).intValue();
                if (ih1Var4.U(intValue4 & 1, (intValue4 & 3) != 2)) {
                    int i4 = 0;
                    for (Object obj9 : f94Var.g) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            w70.g0();
                            throw null;
                        }
                        ze1 ze1Var = (ze1) obj9;
                        String str5 = ze1Var.c;
                        boolean z3 = i4 == 0;
                        boolean f3 = ih1Var4.f(nuVar3) | ih1Var4.f(ze1Var);
                        Object P3 = ih1Var4.P();
                        if (f3 || P3 == obj3) {
                            P3 = new qq3((Object) nuVar3, (Object) ze1Var, (byte) 7);
                            ih1Var4.m0(P3);
                        }
                        xf6.j(str5, (zf1) P3, null, str4, z3, false, false, null, null, null, d7.I(446373827, new pw2(ze1Var, (byte) 25), ih1Var4), ih1Var4, 0, 996);
                        i4 = i5;
                    }
                } else {
                    ih1Var4.X();
                }
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                f94 f94Var2 = (f94) obj6;
                nu nuVar4 = (nu) obj5;
                s32 s32Var2 = (s32) obj4;
                ih1 ih1Var5 = (ih1) obj;
                int intValue5 = ((Integer) obj2).intValue();
                if (ih1Var5.U(intValue5 & 1, (intValue5 & 3) != 2)) {
                    int i6 = 0;
                    for (Object obj10 : f94Var2.e) {
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            w70.g0();
                            throw null;
                        }
                        af1 af1Var = (af1) obj10;
                        Object P4 = ih1Var5.P();
                        if (P4 == obj3) {
                            P4 = ux5.x(vy3.e);
                            ih1Var5.m0(P4);
                        }
                        w83 w83Var = (w83) P4;
                        int i8 = i6;
                        String str6 = af1Var.c;
                        String str7 = af1Var.d;
                        boolean z4 = i8 == 0 ? z : false;
                        Object P5 = ih1Var5.P();
                        if (P5 == obj3) {
                            P5 = new he4(w83Var, (byte) 5);
                            ih1Var5.m0(P5);
                        }
                        g53 F = d7.F(d53Var, (bg1) P5);
                        boolean f4 = ih1Var5.f(nuVar4) | ih1Var5.f(af1Var);
                        Object P6 = ih1Var5.P();
                        if (f4 || P6 == obj3) {
                            P6 = new yk4(nuVar4, af1Var, w83Var, (byte) 2);
                            ih1Var5.m0(P6);
                        }
                        xf6.j(str6, (zf1) P6, F, str7, z4, false, true, null, null, null, d7.I(-791234635, new zk4(af1Var, s32Var2, (byte) 1), ih1Var5), ih1Var5, 1573248, 928);
                        i6 = i7;
                        z = true;
                    }
                } else {
                    ih1Var5.X();
                }
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                hm4 hm4Var = (hm4) obj6;
                bg1 bg1Var = (bg1) obj5;
                iq3 iq3Var = (iq3) obj4;
                bk bkVar = (bk) obj;
                vy3 vy3Var = (vy3) obj2;
                bkVar.getClass();
                vy3Var.getClass();
                kp0.M(x92.D(hm4Var), null, new oj4(hm4Var, bkVar, vy3Var, null, (byte) 2), 3);
                if (bg1Var != null && iq3Var != null) {
                    iq3Var.a(bkVar);
                }
                return t45Var;
            case 9:
                ((Integer) obj2).getClass();
                ih6.g((vy4) obj6, (uz4) obj5, (zf1) obj4, (ih1) obj, e44.Z(1));
                return t45Var;
            case 10:
                vz4 vz4Var = (vz4) obj5;
                bg1 bg1Var2 = (bg1) obj4;
                dm3 dm3Var = (dm3) obj;
                qc3 qc3Var = (qc3) obj2;
                dm3Var.getClass();
                p12 p12Var = (p12) dm3Var.o;
                vy3 vy3Var2 = (vy3) dm3Var.p;
                ed5 ed5Var = (ed5) ((HashMap) obj6).get(Long.valueOf(p12Var.getId()));
                if (ed5Var != null) {
                    vy3Var2 = ed5Var.a;
                }
                vz4Var.a.setValue(new xz4(p12Var, qc3.e(qc3Var.a, vy3Var2.f()), vy3Var2.e()));
                bg1Var2.k(p12Var);
                return t45Var;
            default:
                y61 y61Var = (y61) obj5;
                w83 w83Var2 = (w83) obj4;
                Long l = (Long) obj;
                long longValue = l.longValue();
                vy3 vy3Var3 = (vy3) obj2;
                vy3Var3.getClass();
                ((zz0) obj6).d.put(l, vy3Var3);
                Long l2 = y61Var.a;
                if (l2 != null && longValue == l2.longValue() && y61Var.b) {
                    ((bg1) w83Var2.getValue()).k(vy3Var3);
                }
                return t45Var;
        }
    }

    public /* synthetic */ l74(Object obj, Object obj2, Object obj3, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
    }
}
