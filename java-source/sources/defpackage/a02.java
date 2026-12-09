package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class a02 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ int p;
    public final /* synthetic */ long q;

    public /* synthetic */ a02(int i, long j) {
        this.o = (byte) 0;
        this.q = j;
        this.p = i;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        float f;
        t45 t45Var;
        long j;
        byte b = this.o;
        t45 t45Var2 = t45.a;
        float f2 = 0.4f;
        char c = ' ';
        long j2 = 4294967295L;
        long j3 = this.q;
        int i = this.p;
        switch (b) {
            case u42.s /* 0 */:
                jz1 jz1Var = (jz1) obj;
                jz1Var.getClass();
                break;
            case 1:
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                float D = h01Var.D(3.0f);
                float intBitsToFloat = (Float.intBitsToFloat((int) (h01Var.d() >> 32)) - D) / 3.0f;
                int i2 = 0;
                while (i2 < 4) {
                    int i3 = i2 + 1;
                    float intBitsToFloat2 = (Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) * i3) / 4.0f;
                    float f3 = D;
                    float f4 = f3 / 2.0f;
                    h01.J(h01Var, i2 < i ? j3 : b80.b(0.4f, j3), (Float.floatToRawIntBits(i2 * intBitsToFloat) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) - intBitsToFloat2) & 4294967295L), (Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L), (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L), null, 240);
                    D = f3;
                    intBitsToFloat = intBitsToFloat;
                    i2 = i3;
                }
                break;
            default:
                h01 h01Var2 = (h01) obj;
                h01Var2.getClass();
                float intBitsToFloat3 = Float.intBitsToFloat((int) (h01Var2.d() & 4294967295L)) / 3.0f;
                float f5 = 0.3f * intBitsToFloat3;
                long floatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var2.d() >> 32)) / 2.0f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var2.d() & 4294967295L))) & 4294967295L);
                int i4 = 0;
                while (i4 < 3) {
                    long b2 = i4 < i ? j3 : b80.b(f2, j3);
                    char c2 = c;
                    int i5 = i4 + 1;
                    long j4 = j2;
                    float f6 = i5 * intBitsToFloat3;
                    if (i4 == 0) {
                        f = intBitsToFloat3;
                        t45Var = t45Var2;
                        long floatToRawIntBits2 = (Float.floatToRawIntBits(f6) & j4) | (Float.floatToRawIntBits(f6) << c2);
                        j = floatToRawIntBits;
                        float f7 = f6 * 2.0f;
                        h01.u(h01Var2, b2, 225.0f, 90.0f, true, qc3.e(j, floatToRawIntBits2), (Float.floatToRawIntBits(f7) << c2) | (Float.floatToRawIntBits(f7) & j4), null, 960);
                    } else {
                        f = intBitsToFloat3;
                        t45Var = t45Var2;
                        j = floatToRawIntBits;
                        float f8 = f - f5;
                        long e = qc3.e(j, (Float.floatToRawIntBits(r8) << c2) | (Float.floatToRawIntBits(r8) & j4));
                        float f9 = (f6 - (f8 / 2.0f)) * 2.0f;
                        h01.u(h01Var2, b2, 225.0f, 90.0f, false, e, (Float.floatToRawIntBits(f9) << c2) | (Float.floatToRawIntBits(f9) & j4), new to4(f8, 0.0f, 1, 0, 26), 832);
                    }
                    floatToRawIntBits = j;
                    i4 = i5;
                    t45Var2 = t45Var;
                    c = c2;
                    j2 = j4;
                    intBitsToFloat3 = f;
                    f2 = 0.4f;
                }
                break;
        }
        return t45Var2;
    }

    public /* synthetic */ a02(int i, long j, byte b) {
        this.o = b;
        this.p = i;
        this.q = j;
    }
}
