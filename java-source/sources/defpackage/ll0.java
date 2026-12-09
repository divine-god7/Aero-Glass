package defpackage;

import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ll0 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ Object s;

    public /* synthetic */ ll0(List list, s32 s32Var, nu nuVar, boolean z) {
        this.o = (byte) 8;
        this.p = list;
        this.q = s32Var;
        this.s = nuVar;
        this.r = z;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        boolean z = this.r;
        t45 t45Var = t45.a;
        Object obj3 = this.s;
        Object obj4 = this.q;
        Object obj5 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                rl0.e((j12) obj5, (rd4) obj4, this.r, (zf1) obj3, (ih1) obj, e44.Z(1));
                break;
            case 1:
                j12 j12Var = (j12) obj5;
                rd4 rd4Var = (rd4) obj4;
                b80 b80Var = (b80) obj3;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    for (dm3 dm3Var : re4.d) {
                        q1 q1Var = (q1) dm3Var.o;
                        String d = ho4.d(((Number) dm3Var.p).intValue(), ih1Var);
                        boolean z2 = j12Var.x == q1Var;
                        boolean h = ih1Var.h(rd4Var) | ih1Var.d(q1Var.ordinal());
                        Object P = ih1Var.P();
                        if (h || P == yb0.a) {
                            P = new v5(rd4Var, q1Var, (byte) 15);
                            ih1Var.m0(P);
                        }
                        vl1.b(d, z2, (zf1) P, null, d7.I(2104324194, new dk(q1Var, z, b80Var), ih1Var), ih1Var, 24576, 8);
                    }
                    break;
                } else {
                    ih1Var.X();
                    break;
                }
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                zk1.f((si1) obj5, (String) obj4, this.r, (zf1) obj3, (ih1) obj, e44.Z(1));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((Integer) obj2).getClass();
                ym1.d((String) obj5, (String) obj4, (d52) obj3, this.r, (ih1) obj, e44.Z(1));
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((Integer) obj2).getClass();
                hp1.a((LocalTime) obj5, (bg1) obj4, (g53) obj3, this.r, (ih1) obj, e44.Z(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                bz2.k((si1) obj5, (cv2) obj4, this.r, (ZonedDateTime) obj3, (ih1) obj, e44.Z(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                bz2.i((si1) obj5, (sz2) obj4, (ZonedDateTime) obj3, this.r, (ih1) obj, e44.Z(1));
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                rf3.c((String) obj5, (String) obj4, this.r, (List) obj3, (ih1) obj, e44.Z(1));
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                List list = (List) obj5;
                s32 s32Var = (s32) obj4;
                nu nuVar = (nu) obj3;
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    ux5.a(null, null, d7.I(-266623920, new xq1(list, s32Var, nuVar, z), ih1Var2), ih1Var2, 3072, 7);
                    break;
                } else {
                    ih1Var2.X();
                    break;
                }
            case 9:
                ((Integer) obj2).getClass();
                ih6.k((Set) obj5, (uz4) obj4, this.r, (qg1) obj3, (ih1) obj, e44.Z(1));
                break;
            default:
                pg1 pg1Var = (pg1) obj4;
                iq3 iq3Var = (iq3) obj3;
                p12 p12Var = (p12) obj;
                vy3 vy3Var = (vy3) obj2;
                p12Var.getClass();
                vy3Var.getClass();
                if (!((dy4) obj5).a) {
                    pg1Var.f(p12Var, vy3Var);
                }
                if (z) {
                    iq3Var.a(new dm3(p12Var, vy3Var));
                    break;
                }
                break;
        }
        return t45Var;
    }

    public /* synthetic */ ll0(Object obj, Object obj2, Object obj3, boolean z, int i, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.s = obj3;
        this.r = z;
    }

    public /* synthetic */ ll0(Object obj, Object obj2, boolean z, Object obj3, int i, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = z;
        this.s = obj3;
    }

    public /* synthetic */ ll0(byte b, Object obj, Object obj2, Object obj3, boolean z) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = z;
        this.s = obj3;
    }
}
