package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class vf2 {
    public static final float[] a;
    public static final float[] b;
    public static final float[] c;

    static {
        float[] fArr = new float[64];
        Double valueOf = Double.valueOf(-0.29d);
        Double valueOf2 = Double.valueOf(7.6d);
        dm3 dm3Var = new dm3(valueOf, valueOf2);
        Double valueOf3 = Double.valueOf(-0.17d);
        Double valueOf4 = Double.valueOf(9.6d);
        List R = w70.R(dm3Var, new dm3(valueOf3, valueOf4), new dm3(Double.valueOf(0.17d), valueOf4), new dm3(Double.valueOf(0.29d), valueOf2));
        for (int i = 0; i < 8; i++) {
            int i2 = 0;
            for (Object obj : R) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    w70.g0();
                    throw null;
                }
                dm3 dm3Var2 = (dm3) obj;
                double doubleValue = ((Number) dm3Var2.o).doubleValue();
                double doubleValue2 = ((Number) dm3Var2.p).doubleValue();
                double d = (doubleValue * 0.7853981633974483d) + (i * 0.7853981633974483d);
                int i4 = ((i * 4) + i2) * 2;
                fArr[i4] = ((float) (Math.cos(d) * doubleValue2)) + 12.0f;
                fArr[i4 + 1] = ((float) (Math.sin(d) * doubleValue2)) + 12.0f;
                i2 = i3;
            }
        }
        a = fArr;
        b = new float[]{12.0f, 4.0f, 14.3f, 9.4f, 20.2f, 9.9f, 15.7f, 13.8f, 17.1f, 19.6f, 12.0f, 16.5f, 6.9f, 19.6f, 8.3f, 13.8f, 3.8f, 9.9f, 9.7f, 9.4f};
        c = new float[]{4.0f, 3.7f, 3.7f, 6.1f, 3.7f, 8.3f, 4.5f, 10.3f, 5.1f, 12.1f, 5.7f, 13.8f, 6.5f, 15.2f, 7.5f, 16.5f, 8.8f, 17.5f, 10.2f, 18.3f, 11.9f, 18.9f, 13.7f, 19.5f, 15.7f, 20.3f, 17.9f, 20.3f, 20.3f, 20.0f, 19.7f, 15.6f, 17.6f, 15.9f, 15.7f, 16.0f, 14.0f, 16.6f, 12.5f, 16.6f, 11.2f, 16.1f, 10.1f, 15.5f, 9.2f, 14.8f, 8.5f, 13.9f, 7.9f, 12.8f, 7.4f, 11.5f, 7.4f, 10.0f, 8.0f, 8.3f, 8.1f, 6.4f, 8.4f, 4.3f};
    }

    public static final void a(hn3 hn3Var, float f, float f2, float f3) {
        hn3Var.e(f - f3, f2);
        ArrayList arrayList = hn3Var.a;
        arrayList.add(new sn3(f3, f3, 0.0f, true, true, 2.0f * f3, 0.0f));
        arrayList.add(new sn3(f3, f3, 0.0f, true, true, (-2.0f) * f3, 0.0f));
        hn3Var.b();
    }

    public static final d52 b(String str, boolean z, bg1 bg1Var) {
        c52 c52Var = new c52(str, 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, z, 96);
        bg1Var.k(new l42(c52Var));
        return c52Var.b();
    }

    public static final void c(hn3 hn3Var, float[] fArr) {
        hn3Var.e(fArr[0], fArr[1]);
        u82 b0 = b33.b0(b33.g0(2, fArr.length));
        int i = b0.o;
        int i2 = b0.p;
        int i3 = b0.q;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (true) {
                hn3Var.d(fArr[i], fArr[i + 1]);
                if (i == i2) {
                    break;
                } else {
                    i += i3;
                }
            }
        }
        hn3Var.b();
    }

    public static final void d(hn3 hn3Var, float[] fArr, float f) {
        int length = fArr.length / 2;
        dm3 e = e(f, fArr, length, 0, 1);
        hn3Var.e(((Number) e.o).floatValue(), ((Number) e.p).floatValue());
        if (1 <= length) {
            int i = 1;
            while (true) {
                dm3 e2 = e(f, fArr, length, i, i - 1);
                float floatValue = ((Number) e2.o).floatValue();
                float floatValue2 = ((Number) e2.p).floatValue();
                int i2 = i + 1;
                dm3 e3 = e(f, fArr, length, i, i2);
                float floatValue3 = ((Number) e3.o).floatValue();
                float floatValue4 = ((Number) e3.p).floatValue();
                hn3Var.d(floatValue, floatValue2);
                int i3 = (i % length) * 2;
                hn3Var.f(fArr[i3], fArr[i3 + 1], floatValue3, floatValue4);
                if (i == length) {
                    break;
                } else {
                    i = i2;
                }
            }
        }
        hn3Var.b();
    }

    public static final dm3 e(float f, float[] fArr, int i, int i2, int i3) {
        int i4 = (i3 % i) * 2;
        int i5 = (i2 % i) * 2;
        float f2 = fArr[i4] - fArr[i5];
        float f3 = fArr[i4 + 1];
        int i6 = i5 + 1;
        float f4 = f3 - fArr[i6];
        float hypot = f / ((float) Math.hypot(f2, f4));
        if (hypot > 0.5f) {
            hypot = 0.5f;
        }
        return new dm3(Float.valueOf((f2 * hypot) + fArr[i5]), Float.valueOf((f4 * hypot) + fArr[i6]));
    }

    public static final void f(hn3 hn3Var, float f, float f2, float f3, float f4, float f5) {
        float f6 = f + f5;
        hn3Var.e(f6, f2);
        float f7 = f3 - f5;
        hn3Var.d(f7, f2);
        float f8 = f2 + f5;
        hn3Var.a(f5, f5, false, true, f3, f8);
        float f9 = f4 - f5;
        hn3Var.d(f3, f9);
        hn3Var.a(f5, f5, false, true, f7, f4);
        hn3Var.d(f6, f4);
        hn3Var.a(f5, f5, false, true, f, f9);
        hn3Var.d(f, f8);
        hn3Var.a(f5, f5, false, true, f6, f2);
        hn3Var.b();
    }
}
