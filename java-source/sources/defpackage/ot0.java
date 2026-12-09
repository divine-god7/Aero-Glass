package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ot0 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ int p;
    public final /* synthetic */ float q;
    public final /* synthetic */ Object r;

    public /* synthetic */ ot0(float f, int i, zf1 zf1Var) {
        this.o = (byte) 0;
        this.r = zf1Var;
        this.q = f;
        this.p = i;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        float f;
        float f2;
        float floatValue;
        byte b = this.o;
        t45 t45Var = t45.a;
        float f3 = this.q;
        int i = this.p;
        Object obj2 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                float intBitsToFloat = Float.intBitsToFloat((int) (h01Var.d() >> 32)) / 402.0f;
                float floatValue2 = ((Number) ((zf1) obj2).a()).floatValue();
                if (floatValue2 > 0.0f) {
                    float f4 = 20.0f * intBitsToFloat;
                    f = 14.0f;
                    f2 = f3;
                    h01.J(h01Var, b80.b(floatValue2 * 0.16f, b80.d), (Float.floatToRawIntBits(16.0f * intBitsToFloat) << 32) | (Float.floatToRawIntBits((f3 - 8.0f) * intBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(370.0f * intBitsToFloat) << 32) | (Float.floatToRawIntBits(74.0f * intBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L), null, 240);
                } else {
                    f = 14.0f;
                    f2 = f3;
                }
                float f5 = f2 + f;
                float f6 = i == 0 ? 160.0f : 112.0f;
                long j = b80.d;
                mt0.p(h01Var, 84.0f, f5, f6, 10.0f, intBitsToFloat, j);
                mt0.p(h01Var, 84.0f, f2 + 34.0f, 80.0f, 10.0f, intBitsToFloat, b80.b(0.6f, j));
                break;
            case 1:
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                Float f7 = (Float) ((w83) obj2).getValue();
                float x = f7 != null ? b33.x(1.0f - ((Math.abs(f7.floatValue() - ((i + 0.5f) * f3)) / f3) / 3.0f), 0.0f, 1.0f) : 0.0f;
                float f8 = (0.9f * x) + 1.0f;
                t24Var.p(f8);
                t24Var.q(f8);
                t24Var.I(t24Var.H.b() * 14.0f * (-x));
                t24Var.F(ok4.a(1.0f, 0.5f));
                break;
            default:
                ym4 ym4Var = (ym4) obj2;
                t24 t24Var2 = (t24) obj;
                t24Var2.getClass();
                if (ym4Var.c() == yf3.p) {
                    float floatValue3 = ((Number) ym4Var.c.d()).floatValue();
                    boolean z = ym4Var.a;
                    float f9 = floatValue3 - (z ? 0.1f : 1.6f);
                    floatValue = z ? b33.x(f9 / 0.25f, 0.0f, 1.0f) : b33.x(ru3.B(i, 0.22f, f9 - 2.1f, 0.7f), 0.0f, 1.0f);
                } else {
                    floatValue = ((Number) ym4Var.e.d()).floatValue();
                }
                t24Var2.c(floatValue);
                t24Var2.K((1.0f - floatValue) * f3);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ ot0(Object obj, int i, float f, byte b) {
        this.o = b;
        this.r = obj;
        this.p = i;
        this.q = f;
    }
}
