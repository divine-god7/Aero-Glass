package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class yd3 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ hn4 q;

    public /* synthetic */ yd3(b72 b72Var, boolean z) {
        this.o = (byte) 0;
        this.q = b72Var;
        this.p = z;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        long j;
        float f;
        float f2;
        Float f3;
        float f4;
        long j2;
        float f5;
        float f6;
        Float f7;
        h01 h01Var;
        byte b = this.o;
        t45 t45Var = t45.a;
        hn4 hn4Var = this.q;
        boolean z = this.p;
        switch (b) {
            case u42.s /* 0 */:
                h01 h01Var2 = (h01) obj;
                float f8 = rf3.L;
                Float valueOf = Float.valueOf(0.0f);
                Float valueOf2 = Float.valueOf(1.0f);
                h01Var2.getClass();
                float floatValue = hn4Var != null ? ((Number) hn4Var.getValue()).floatValue() : 0.45f;
                long floatToRawIntBits = (Float.floatToRawIntBits(z ? 0.0f : Float.intBitsToFloat((int) (h01Var2.d() >> 32))) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L);
                float c = hn4Var == null ? 1.0f : 1.0f - o46.c(floatValue, 0.15f, 0.45000002f);
                float D = h01Var2.D(rf3.P);
                long j3 = b80.d;
                dm3 dm3Var = new dm3(valueOf, new b80(b80.b(ru3.z(c, 0.4f, 0.6f, 0.16f), j3)));
                long j4 = b80.k;
                float f9 = floatValue;
                h01.s0(h01Var2, o63.t(new dm3[]{dm3Var, new dm3(valueOf2, new b80(j4))}, floatToRawIntBits, D, 8), D, floatToRawIntBits, 0.0f, 120);
                float D2 = z ? h01Var2.D(f8) : Float.intBitsToFloat((int) (h01Var2.d() >> 32)) - h01Var2.D(f8);
                float D3 = h01Var2.D(rf3.K);
                float c2 = o46.c(f9, 0.0f, 0.15f);
                float a = hn4Var != null ? o46.a(o46.c(f9, 0.15f, 0.7f)) : 0.45f;
                float c3 = o46.c(f9, 0.7f, 0.85f);
                float b2 = hn4Var == null ? 1.0f : (1.0f - c3) * o46.b(c2);
                if (b2 > 0.0f) {
                    float D4 = (h01Var2.D(rf3.J) * a) + D3;
                    float D5 = h01Var2.D(rf3.M);
                    if (D4 > D3) {
                        f = D2;
                        f5 = b2;
                        float f10 = D5 / 2.0f;
                        long floatToRawIntBits2 = (Float.floatToRawIntBits(f10) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
                        f6 = D3;
                        f4 = c3;
                        j2 = j3;
                        f7 = valueOf;
                        f3 = valueOf2;
                        f2 = D4;
                        j = j4;
                        h01.y(h01Var2, o63.v(new dm3[]{new dm3(valueOf, new b80(j4)), new dm3(valueOf2, new b80(b80.b(0.42f * b2, j3)))}, D3, D4, 8), (Float.floatToRawIntBits(D3) & 4294967295L) | (Float.floatToRawIntBits(f - f10) << 32), (Float.floatToRawIntBits(D5) << 32) | (Float.floatToRawIntBits(D4 - D3) & 4294967295L), floatToRawIntBits2, null, 240);
                    } else {
                        j = j4;
                        f = D2;
                        f2 = D4;
                        f3 = valueOf2;
                        f4 = c3;
                        j2 = j3;
                        f5 = b2;
                        f6 = D3;
                        f7 = valueOf;
                    }
                    if (hn4Var == null || c2 >= 1.0f) {
                        h01Var = h01Var2;
                    } else {
                        h01Var = h01Var2;
                        h01.a0(h01Var, b80.b((1.0f - c2) * 0.6f, j2), (o46.b(c2) * h01Var2.D(rf3.N)) + (D5 / 2.0f), (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L), 0.0f, new to4(h01Var2.D(rf3.O), 0.0f, 0, 0, 30), 104);
                    }
                    float f11 = (f4 * 0.6f) + 1.0f;
                    float f12 = 2.4f * D5 * f11;
                    h01.s0(h01Var, o63.t(new dm3[]{new dm3(f7, new b80(b80.b(0.5f * f5, j2))), new dm3(f3, new b80(j))}, (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), f12, 8), f12, (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), 0.0f, 120);
                    h01.a0(h01Var, b80.b(0.95f * f5, j2), (D5 / 2.0f) * f11, (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), 0.0f, null, 120);
                    break;
                }
                break;
            case 1:
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                t24Var.c(((Number) hn4Var.getValue()).floatValue());
                float floatValue2 = z ? 1.0f : 0.94f + (((Number) hn4Var.getValue()).floatValue() * 0.060000002f);
                t24Var.p(floatValue2);
                t24Var.q(floatValue2);
                t24Var.i(2);
                break;
            default:
                t24 t24Var2 = (t24) obj;
                t24Var2.getClass();
                t24Var2.I(Float.intBitsToFloat((int) (t24Var2.F >> 32)) * (-((Number) hn4Var.getValue()).floatValue()) * (z ? -1 : 1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ yd3(boolean z, hn4 hn4Var, byte b) {
        this.o = b;
        this.p = z;
        this.q = hn4Var;
    }
}
