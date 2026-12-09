package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class dg0 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ dg0(tb3 tb3Var, int i, int i2) {
        this.o = (byte) 6;
        this.q = tb3Var;
        this.p = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        float f;
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.p;
        Object obj3 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                eg0 eg0Var = (eg0) obj3;
                float floatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                if (eg0Var.e.h() == i) {
                    eg0Var.a.i(floatValue);
                    break;
                }
                break;
            case 1:
                t24 t24Var = (t24) obj;
                Float f2 = (Float) obj2;
                float floatValue2 = f2.floatValue();
                t24Var.getClass();
                float floatValue3 = ((Number) ((bg1) obj3).k(f2)).floatValue();
                t24Var.o(ns0.v(floatValue2, i) * floatValue3);
                if (i == 5) {
                    z05 z05Var = ns0.a;
                    f = (1.0f - floatValue3) * nz5.i(floatValue2, z05Var.c + z05Var.d, z05Var.e) * 0.06f;
                } else {
                    f = 0.0f;
                }
                float f3 = f + 1.0f;
                t24Var.p(f3);
                t24Var.q(f3);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).intValue();
                ps1.B((String) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((Integer) obj2).getClass();
                eb2.e((ra2) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                hm2 hm2Var = (hm2) obj3;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    n92 b2 = hm2Var.b.k.b(i);
                    ((em2) b2.c).d.n(jm2.a, Integer.valueOf(i - b2.a), ih1Var, 6);
                    break;
                }
            case 5:
                so2 so2Var = (so2) obj3;
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    ih1Var2.X();
                    break;
                } else {
                    n92 b3 = so2Var.b.j.b(i);
                    ((qo2) b3.c).c.n(so2Var.c, Integer.valueOf(i - b3.a), ih1Var2, 0);
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                re4.l((tb3) obj3, i, (ih1) obj, e44.Z(7));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ dg0(Object obj, int i, byte b) {
        this.o = b;
        this.q = obj;
        this.p = i;
    }
}
