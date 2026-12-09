package defpackage;

import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class t46 {
    public static final StackTraceElement[] a = new StackTraceElement[0];

    public static boolean a(n63 n63Var, float f, float f2) {
        if (n63Var instanceof oi3) {
            vy3 vy3Var = ((oi3) n63Var).h;
            if (vy3Var.a <= f && f < vy3Var.c && vy3Var.b <= f2 && f2 < vy3Var.d) {
                return true;
            }
        } else {
            if (!(n63Var instanceof pi3)) {
                if (n63Var instanceof ni3) {
                    return b(f, f2, ((ni3) n63Var).h);
                }
                g24.c();
                return false;
            }
            m44 m44Var = ((pi3) n63Var).h;
            float f3 = m44Var.c;
            float f4 = m44Var.b;
            float f5 = m44Var.d;
            float f6 = m44Var.a;
            long j = m44Var.f;
            long j2 = m44Var.h;
            long j3 = m44Var.g;
            long j4 = m44Var.e;
            if (f >= f6 && f < f3 && f2 >= f4 && f2 < f5) {
                int i = (int) (j4 >> 32);
                int i2 = (int) (j >> 32);
                if (Float.intBitsToFloat(i2) + Float.intBitsToFloat(i) <= f3 - f6) {
                    int i3 = (int) (j2 >> 32);
                    float intBitsToFloat = Float.intBitsToFloat(i3);
                    int i4 = (int) (j3 >> 32);
                    if (Float.intBitsToFloat(i4) + intBitsToFloat <= f3 - f6) {
                        int i5 = (int) (j4 & 4294967295L);
                        int i6 = (int) (j2 & 4294967295L);
                        if (Float.intBitsToFloat(i6) + Float.intBitsToFloat(i5) <= f5 - f4) {
                            int i7 = (int) (j & 4294967295L);
                            int i8 = (int) (j3 & 4294967295L);
                            if (Float.intBitsToFloat(i8) + Float.intBitsToFloat(i7) <= f5 - f4) {
                                float intBitsToFloat2 = Float.intBitsToFloat(i) + f6;
                                float intBitsToFloat3 = Float.intBitsToFloat(i5) + f4;
                                float intBitsToFloat4 = f3 - Float.intBitsToFloat(i2);
                                float intBitsToFloat5 = Float.intBitsToFloat(i7) + f4;
                                float intBitsToFloat6 = f3 - Float.intBitsToFloat(i4);
                                float intBitsToFloat7 = f5 - Float.intBitsToFloat(i8);
                                float intBitsToFloat8 = f5 - Float.intBitsToFloat(i6);
                                float intBitsToFloat9 = Float.intBitsToFloat(i3) + f6;
                                if (f < intBitsToFloat2 && f2 < intBitsToFloat3) {
                                    return c(f, f2, intBitsToFloat2, intBitsToFloat3, m44Var.e);
                                }
                                if (f < intBitsToFloat9 && f2 > intBitsToFloat8) {
                                    return c(f, f2, intBitsToFloat9, intBitsToFloat8, m44Var.h);
                                }
                                if (f > intBitsToFloat4 && f2 < intBitsToFloat5) {
                                    return c(f, f2, intBitsToFloat4, intBitsToFloat5, m44Var.f);
                                }
                                if (f <= intBitsToFloat6 || f2 <= intBitsToFloat7) {
                                    return true;
                                }
                                return c(f, f2, intBitsToFloat6, intBitsToFloat7, m44Var.g);
                            }
                        }
                    }
                }
                ha a2 = ka.a();
                ha.c(a2, m44Var);
                return b(f, f2, a2);
            }
        }
        return false;
    }

    public static final boolean b(float f, float f2, ha haVar) {
        float f3 = f - 0.005f;
        float f4 = f2 - 0.005f;
        float f5 = f + 0.005f;
        float f6 = f2 + 0.005f;
        ha a2 = ka.a();
        if (Float.isNaN(f3) || Float.isNaN(f4) || Float.isNaN(f5) || Float.isNaN(f6)) {
            ka.b("Invalid rectangle, make sure no value is NaN");
        }
        RectF rectF = a2.b;
        if (rectF == null) {
            rectF = new RectF();
            a2.b = rectF;
        }
        rectF.set(f3, f4, f5, f6);
        Path path = a2.a;
        RectF rectF2 = a2.b;
        rectF2.getClass();
        path.addRect(rectF2, ka.c(gn3.o));
        ha a3 = ka.a();
        a3.i(haVar, a2, 1);
        boolean isEmpty = a3.a.isEmpty();
        a3.j();
        a2.j();
        return !isEmpty;
    }

    public static final boolean c(float f, float f2, float f3, float f4, long j) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return ((f6 * f6) / (intBitsToFloat2 * intBitsToFloat2)) + ((f5 * f5) / (intBitsToFloat * intBitsToFloat)) <= 1.0f;
    }
}
