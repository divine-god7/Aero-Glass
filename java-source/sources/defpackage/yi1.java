package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class yi1 {
    public static final long a = x92.c(4294967295L);
    public static final long b = x92.c(4279309080L);
    public static final long c = x92.c(4284177243L);
    public static final /* synthetic */ int d = 0;

    public static float a(float f, float f2) {
        return (Math.max(f, f2) + 0.05f) / (Math.min(f, f2) + 0.05f);
    }

    public static float b(float f) {
        float x = b33.x(f, 0.0f, 1.0f);
        return x <= 0.0031308f ? x * 12.92f : (((float) Math.pow(x, 0.4166666567325592d)) * 1.055f) - 0.055f;
    }

    public static bl1 c(float f, float f2, ri1 ri1Var, long j) {
        ri1Var.getClass();
        float b2 = b(f);
        long j2 = a;
        float H = x92.H(j2);
        long j3 = b;
        float H2 = x92.H(j3);
        float x = b33.x(f2, 0.0f, 0.9f);
        float b3 = b(((H2 + 0.05f) * 5.0f) - 0.05f);
        float b4 = b(H2);
        float b5 = b(((H + 0.05f) / 5.0f) - 0.05f);
        int ordinal = ri1Var.ordinal();
        if (ordinal == 0) {
            float d2 = d(b2, 1.0f, x);
            float a2 = a(H, d2);
            float a3 = a(H2, d2);
            if (Math.max(a2, a3) >= 5.0f) {
                return a2 >= a3 ? new bl1(j2, j2, x, a2) : new bl1(j3, j2, x, a3);
            }
            float f3 = (b3 - b2) / (1.0f - b2);
            if (f3 < x) {
                f3 = x;
            }
            float x2 = b33.x((b5 - b2) / (b4 - b2), x, 0.9f);
            if (f3 > 0.5f || f3 > x2) {
                return new bl1(j2, j3, x2, a(H, d(b2, b4, x2)));
            }
            return new bl1(j3, j2, f3, a(H2, d(b2, 1.0f, f3)));
        }
        if (ordinal == 1) {
            float x3 = b33.x((b3 - b2) / (1.0f - b2), x, 0.9f);
            return new bl1(j3, j2, x3, a(H2, d(b2, 1.0f, x3)));
        }
        if (ordinal != 2) {
            kp.r();
            return null;
        }
        int i = b80.m;
        if (g45.a(j, j3)) {
            float x4 = b33.x((b5 - b2) / (b4 - b2), x, 0.9f);
            return new bl1(j2, j3, x4, a(H, d(b2, b4, x4)));
        }
        float b6 = b(x92.H(j));
        if (b2 > b5) {
            x = b33.x((b2 - b5) / (b2 - b6), x, 0.9f);
        }
        float f4 = x;
        return new bl1(j2, j, f4, a(H, d(b2, b6, f4)));
    }

    public static float d(float f, float f2, float f3) {
        float x = b33.x(((f2 - f) * f3) + f, 0.0f, 1.0f);
        return x <= 0.04045f ? x / 12.92f : (float) Math.pow((x + 0.055f) / 1.055f, 2.4000000953674316d);
    }
}
