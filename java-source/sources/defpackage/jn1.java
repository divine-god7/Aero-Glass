package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class jn1 {
    public static final long a = x92.c(4042848504L);
    public static final long b = x92.c(3872575694L);

    public static final void a(h01 h01Var, long j, float f, float f2) {
        int i = (int) (j >> 32);
        float intBitsToFloat = Float.intBitsToFloat(i) - f;
        int i2 = (int) (j & 4294967295L);
        float intBitsToFloat2 = Float.intBitsToFloat(i2) - f;
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
        float f3 = f * 2.0f;
        long floatToRawIntBits2 = (Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L);
        long j2 = b80.b;
        h01.u(h01Var, b80.b(0.22f, j2), 0.0f, 90.0f, false, qc3.f(floatToRawIntBits, (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(0.12f * f2) & 4294967295L)), floatToRawIntBits2, new to4(f2 * 1.15f, 0.0f, 1, 0, 26), 832);
        h01.u(h01Var, b80.b(0.28f, j2), 0.0f, 90.0f, false, floatToRawIntBits, floatToRawIntBits2, new to4(f2 * 1.08f, 0.0f, 1, 0, 26), 832);
        h01Var.I0(o63.u(w70.R(new b80(a), new b80(b)), Float.intBitsToFloat(i2), (f2 / 2.0f) + Float.intBitsToFloat(i2) + f, 8), floatToRawIntBits, floatToRawIntBits2, new to4(f2, 0.0f, 1, 0, 26));
        float f4 = f - (0.28f * f2);
        long b2 = b80.b(0.85f, b80.d);
        float intBitsToFloat3 = Float.intBitsToFloat(i) - f4;
        float intBitsToFloat4 = Float.intBitsToFloat(i2) - f4;
        float f5 = f4 * 2.0f;
        h01.u(h01Var, b2, 12.0f, 66.0f, false, (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L), (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L), new to4(0.14f * f2, 0.0f, 1, 0, 26), 832);
    }

    public static final void b(h01 h01Var, long j, float f, float f2) {
        if (h01Var.getLayoutDirection() != pk2.p) {
            a(h01Var, j, f, f2);
            return;
        }
        long floatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var.d() >> 32)) / 2.0f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L);
        sk L = h01Var.L();
        long t = L.t();
        L.i().o();
        try {
            ((m04) L.o).q(-1.0f, 1.0f, floatToRawIntBits);
            a(h01Var, j, f, f2);
        } finally {
            ru3.w(L, t);
        }
    }
}
