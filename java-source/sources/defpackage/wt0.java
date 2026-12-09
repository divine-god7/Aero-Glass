package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class wt0 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ float p;
    public final /* synthetic */ Object q;

    public /* synthetic */ wt0(float f, Object obj, byte b) {
        this.o = b;
        this.p = f;
        this.q = obj;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        boolean a;
        byte b = this.o;
        t45 t45Var = t45.a;
        float f = this.p;
        Object obj2 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                long floatToRawIntBits = (Float.floatToRawIntBits(18.0f * f) << 32) | (Float.floatToRawIntBits(94.0f * f) & 4294967295L);
                long floatToRawIntBits2 = (Float.floatToRawIntBits(366.0f * f) << 32) | (Float.floatToRawIntBits(112.0f * f) & 4294967295L);
                float f2 = f * 20.0f;
                h01.J(h01Var, b80.b(0.85f, b80.d), floatToRawIntBits, floatToRawIntBits2, (Float.floatToRawIntBits(f2) << 32) | (4294967295L & Float.floatToRawIntBits(f2)), (to4) obj2, 224);
                break;
            case 1:
                h01 h01Var2 = (h01) obj;
                h01Var2.getClass();
                float intBitsToFloat = Float.intBitsToFloat((int) (h01Var2.d() & 4294967295L)) / 50.0f;
                float a2 = ((fu0) obj2).a() / 1300.0f;
                float f3 = (int) a2;
                float d = nz5.d(nz5.i(a2 - f3, 0.75f, 1.0f)) + f3;
                float size = eu0.s.size() - 1.0f;
                if (d > size) {
                    d = size;
                }
                long floatToRawIntBits3 = (Float.floatToRawIntBits(ru3.z(f, d, 4.0f, intBitsToFloat)) << 32) | (Float.floatToRawIntBits(4.0f * intBitsToFloat) & 4294967295L);
                long floatToRawIntBits4 = (Float.floatToRawIntBits(f * intBitsToFloat) << 32) | (Float.floatToRawIntBits(42.0f * intBitsToFloat) & 4294967295L);
                float f4 = intBitsToFloat * 21.0f;
                h01.J(h01Var2, b80.b(0.28f, b80.d), floatToRawIntBits3, floatToRawIntBits4, (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L), null, 240);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                az3 az3Var = (az3) obj2;
                b01 b01Var = (b01) obj;
                boolean j = x92.j(b01Var.K0(), "waiting");
                if (b01Var.k() == null) {
                    a = false;
                } else {
                    li3 k = b01Var.k();
                    k.getClass();
                    a = pu6.a(k, f);
                }
                if (az3Var.o || (j && a)) {
                    r6 = true;
                }
                az3Var.o = r6;
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                t24Var.c(b33.x(((Number) ((zf1) obj2).a()).floatValue() / (f * 0.5f), 0.0f, 1.0f));
                break;
            default:
                a25 a25Var = (a25) obj2;
                long longValue = ((Long) obj).longValue();
                boolean g = a25Var.g();
                rm3 rm3Var = a25Var.h;
                if (!g) {
                    if (rm3Var.h() == Long.MIN_VALUE) {
                        rm3Var.i(longValue);
                        a25Var.a.a.setValue(Boolean.TRUE);
                    }
                    long h = longValue - rm3Var.h();
                    if (f != 0.0f) {
                        h = b33.X(h / f);
                    }
                    if (a25Var.b == null) {
                        a25Var.g.i(h);
                    }
                    a25Var.h(f == 0.0f, h);
                    break;
                }
                break;
        }
        return t45Var;
    }

    public /* synthetic */ wt0(Object obj, float f, byte b) {
        this.o = b;
        this.q = obj;
        this.p = f;
    }
}
