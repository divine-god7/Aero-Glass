package defpackage;

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class mn implements bg1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ mn(byte b) {
        this.o = b;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        int i = 0;
        byte b2 = 1;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                String str = (String) obj;
                str.getClass();
                return str;
            case 1:
                return Double.valueOf(0.0d);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                dm3 dm3Var = (dm3) obj;
                dm3Var.getClass();
                return ko4.Q(1, (String) dm3Var.p);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((Long) obj).getClass();
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                yw ywVar = (yw) obj;
                ywVar.getClass();
                o35.P(ywVar);
                return t45Var;
            case 5:
                ((yw) obj).g1();
                return t45Var;
            case 6:
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                ((il2) obj).a();
                return t45Var;
            case 9:
                double doubleValue = ((Double) obj).doubleValue();
                LinkedHashMap linkedHashMap = y20.a;
                if (doubleValue > 0.0d) {
                    return Double.valueOf(Math.log10(doubleValue));
                }
                kp.q("The log of a number that isn't positive");
                return null;
            case 10:
                double doubleValue2 = ((Double) obj).doubleValue();
                LinkedHashMap linkedHashMap2 = y20.a;
                if (doubleValue2 > 0.0d) {
                    return Double.valueOf(Math.log(doubleValue2));
                }
                kp.q("The log of a number that isn't positive");
                return null;
            case 11:
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                ha a = ka.a();
                for (Object obj2 : y50.j) {
                    int i2 = i + 1;
                    if (i < 0) {
                        w70.g0();
                        throw null;
                    }
                    dm3 dm3Var2 = (dm3) obj2;
                    float floatValue = ((Number) dm3Var2.o).floatValue();
                    float floatValue2 = ((Number) dm3Var2.p).floatValue();
                    long d = h01Var.d();
                    if (i == 0) {
                        a.h(Float.intBitsToFloat((int) (d >> 32)) * floatValue, Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) * floatValue2);
                    } else {
                        a.g(Float.intBitsToFloat((int) (d >> 32)) * floatValue, Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) * floatValue2);
                    }
                    i = i2;
                }
                a.d();
                h01.E(h01Var, a, b80.d, 0.0f, null, 60);
                return t45Var;
            case w17.c /* 12 */:
                ((gf) obj).getClass();
                return new ce0(o41.c(or4.m0(300, 0, null, 6), 2), o41.d(or4.m0(300, 0, null, 6), 2));
            case 13:
                String str2 = (String) obj;
                str2.getClass();
                return str2;
            case 14:
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                eb4.b(hb4Var);
                return t45Var;
            case ho4.e /* 15 */:
                ((Long) obj).getClass();
                return t45Var;
            case 16:
                ((re0) obj).getClass();
                return t45Var;
            case 17:
                ((sg0) obj).getClass();
                return t45Var;
            case 18:
                ((re0) obj).getClass();
                return t45Var;
            case 19:
                ((Float) obj).getClass();
                return t45Var;
            case 20:
                ((Float) obj).getClass();
                return t45Var;
            case 21:
                return t45Var;
            case 22:
                return t45Var;
            case 23:
                return t45Var;
            case 24:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                eg0 eg0Var = new eg0();
                if (booleanValue) {
                    qm3 qm3Var = eg0Var.e;
                    qm3Var.i(qm3Var.h() + 1);
                    eg0Var.c.i(1.0f);
                    eg0Var.a.i(1.0f);
                }
                return eg0Var;
            case 25:
                return t45Var;
            case 26:
                dr3 dr3Var = (dr3) obj;
                dr3Var.getClass();
                return dr3Var.a;
            case 27:
                bk bkVar = (bk) obj;
                bkVar.getClass();
                return bkVar.a;
            case 28:
                mi5 mi5Var = (mi5) obj;
                mi5Var.getClass();
                s52 s52Var = mi5Var.b;
                s52Var.getClass();
                return new s15(new bq(s52Var, b2), new mn((byte) 26));
            default:
                ao aoVar = (ao) obj;
                aoVar.getClass();
                return aoVar.b;
        }
    }
}
