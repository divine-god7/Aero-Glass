package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class q50 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ int p;

    public /* synthetic */ q50(int i, byte b) {
        this.o = b;
        this.p = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                y50.a(i, e44.Z(1), (ih1) obj);
                break;
            case 1:
                t24 t24Var = (t24) obj;
                float floatValue = ((Float) obj2).floatValue();
                t24Var.getClass();
                z05 z05Var = ns0.m;
                float i2 = (1.0f - nz5.i(floatValue, z05Var.g, z05Var.h)) * nz5.i(floatValue, z05Var.c, z05Var.e);
                float intBitsToFloat = (Float.intBitsToFloat((int) (mt0.o(i) >> 32)) - Float.intBitsToFloat((int) (z05Var.a(floatValue) >> 32))) / 70.0f;
                float exp = (i2 * 0.42f * ((float) Math.exp((-intBitsToFloat) * intBitsToFloat))) + 1.0f;
                t24Var.p(exp);
                t24Var.q(exp);
                t24Var.F(ok4.a(0.5f, 1.0f));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                t24 t24Var2 = (t24) obj;
                float floatValue2 = ((Float) obj2).floatValue();
                t24Var2.getClass();
                t24Var2.o(ns0.v(floatValue2, i));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                t24 t24Var3 = (t24) obj;
                float floatValue3 = ((Float) obj2).floatValue();
                t24Var3.getClass();
                t24Var3.o(ns0.v(floatValue3, i) * 0.7f);
                break;
            default:
                ((Integer) obj2).getClass();
                j04.a(i, e44.Z(1), (ih1) obj);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ q50(int i, int i2, byte b) {
        this.o = b;
        this.p = i;
    }
}
