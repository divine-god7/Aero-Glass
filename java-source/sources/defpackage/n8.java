package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class n8 {
    public static final float[] a;

    static {
        float f;
        float b;
        float f2;
        float f3;
        float f4;
        float f5;
        float b2;
        float f6;
        float f7;
        float f8;
        float[] fArr = new float[101];
        a = fArr;
        float[] fArr2 = new float[101];
        float f9 = 0.0f;
        int i = 0;
        float f10 = 0.0f;
        while (true) {
            float f11 = 1.0f;
            if (i >= 100) {
                fArr2[100] = 1.0f;
                fArr[100] = 1.0f;
                return;
            }
            float f12 = i / 100.0f;
            float f13 = 1.0f;
            while (true) {
                f = 2.0f;
                b = ru3.b(f13, f9, 2.0f, f9);
                f2 = f11 - b;
                f3 = b * 3.0f * f2;
                f4 = b * b * b;
                float z = ru3.z(b, 0.35000002f, f2 * 0.175f, f3) + f4;
                f5 = f11;
                if (Math.abs(z - f12) < 1.0E-5d) {
                    break;
                }
                if (z > f12) {
                    f13 = b;
                } else {
                    f9 = b;
                }
                f11 = f5;
            }
            float f14 = 0.5f;
            fArr[i] = (((f2 * 0.5f) + b) * f3) + f4;
            float f15 = f5;
            while (true) {
                b2 = ru3.b(f15, f10, f, f10);
                f6 = f5 - b2;
                f7 = b2 * 3.0f * f6;
                f8 = b2 * b2 * b2;
                float z2 = ru3.z(f6, f14, b2, f7) + f8;
                if (Math.abs(z2 - f12) >= 1.0E-5d) {
                    if (z2 > f12) {
                        f15 = b2;
                    } else {
                        f10 = b2;
                    }
                    f14 = 0.5f;
                    f = 2.0f;
                }
            }
            fArr2[i] = (((b2 * 0.35000002f) + (f6 * 0.175f)) * f7) + f8;
            i++;
        }
    }

    public static double a(float f, float f2) {
        return Math.log((Math.abs(f) * 0.35f) / f2);
    }

    public static m8 b(float f) {
        float f2 = 0.0f;
        float f3 = 1.0f;
        float x = b33.x(f, 0.0f, 1.0f);
        int i = (int) (100.0f * x);
        if (i < 100) {
            float f4 = i / 100.0f;
            int i2 = i + 1;
            float[] fArr = a;
            float f5 = fArr[i];
            float f6 = (fArr[i2] - f5) / ((i2 / 100.0f) - f4);
            float f7 = ((x - f4) * f6) + f5;
            f2 = f6;
            f3 = f7;
        }
        return new m8(f3, f2);
    }
}
