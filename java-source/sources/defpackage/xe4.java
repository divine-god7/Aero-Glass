package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xe4 {
    public static final float[] i = {0.0f, 2.0f, 0.0f, 1.0f, 0.0f, 2.0f, 3.0f, 0.0f, 1.0f, 2.0f, 3.0f};
    public static final float[] j = {0.0f, 2.0f, 0.0f, 1.0f, 0.0f, 2.0f, 3.0f, 0.0f, 1.0f, 2.0f, 3.0f};
    public static final float[] k = {0.0f, 0.0f, 2.0f, 2.0f, 3.0f, 2.0f, 2.0f, 4.0f, 4.0f, 4.0f, 4.0f};
    public static final float[] l = {0.0f, 0.0f, 2.0f, 2.0f, 3.0f, 2.0f, 2.0f, 4.0f, 4.0f, 4.0f, 4.0f};
    public static final boolean[] m = {true, true, false, false, true, false, false, false, false, false, false};
    public static final boolean[] n = {true, true, false, false, false, true, true, false, false, false, false};
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final long g;
    public final float h;

    public xe4(float f, float f2, qc3 qc3Var) {
        long floatToRawIntBits;
        int floatToRawIntBits2;
        this.a = f;
        this.b = f2;
        float min = Math.min(f / 402.0f, f2 / 874.0f);
        this.c = min;
        this.d = 64.0f * min;
        float f3 = 88.0f * min;
        this.e = f3;
        this.f = (f / 2.0f) - (f3 * 1.5f);
        float f4 = min * 29.5f;
        if (qc3Var != null) {
            long j2 = qc3Var.a;
            float intBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
            float max = Math.max(Float.intBitsToFloat((int) (j2 & 4294967295L)), f4);
            floatToRawIntBits = Float.floatToRawIntBits(intBitsToFloat);
            floatToRawIntBits2 = Float.floatToRawIntBits(max);
        } else {
            floatToRawIntBits = Float.floatToRawIntBits(f / 2.0f);
            floatToRawIntBits2 = Float.floatToRawIntBits(f4);
        }
        this.g = (floatToRawIntBits << 32) | (floatToRawIntBits2 & 4294967295L);
        this.h = f2 * 0.2f;
    }
}
