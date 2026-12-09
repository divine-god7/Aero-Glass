package defpackage;

import android.view.ViewConfiguration;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class gm6 {
    public static final void a(k44 k44Var, xs3 xs3Var) {
        b(k44Var, xs3Var);
    }

    public static final void b(k44 k44Var, xs3 xs3Var) {
        c13 c13Var = (c13) k44Var.o;
        b75 b75Var = (b75) c13Var.c;
        b75 b75Var2 = (b75) c13Var.b;
        boolean b = ky5.b(xs3Var);
        long j = xs3Var.b;
        if (b) {
            do0[] do0VarArr = b75Var2.d;
            aq.s0(0, do0VarArr.length, null, do0VarArr);
            b75Var2.e = 0;
            do0[] do0VarArr2 = b75Var.d;
            aq.s0(0, do0VarArr2.length, null, do0VarArr2);
            b75Var.e = 0;
            c13Var.a = 0L;
        }
        if (!ky5.d(xs3Var)) {
            List c = xs3Var.c();
            int size = c.size();
            for (int i = 0; i < size; i++) {
                pv1 pv1Var = (pv1) c.get(i);
                c13Var.a(pv1Var.a, qc3.f(pv1Var.e, 0L));
            }
            c13Var.a(j, qc3.f(xs3Var.n, 0L));
        }
        if (ky5.d(xs3Var) && j - c13Var.a > 40) {
            do0[] do0VarArr3 = b75Var2.d;
            aq.s0(0, do0VarArr3.length, null, do0VarArr3);
            b75Var2.e = 0;
            do0[] do0VarArr4 = b75Var.d;
            aq.s0(0, do0VarArr4.length, null, do0VarArr4);
            b75Var.e = 0;
            c13Var.a = 0L;
        }
        c13Var.a = j;
    }

    public static final float c(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f = 0.0f;
        for (int i = 0; i < length; i++) {
            f += fArr[i] * fArr2[i];
        }
        return f;
    }

    public static final qs1 d(p84 p84Var) {
        return new qs1(ViewConfiguration.get(b33.U(p84Var).getContext()));
    }

    public static final void e(float[] fArr, float[] fArr2, int i, float[] fArr3) {
        if (i == 0) {
            h72.a("At least one point must be provided");
        }
        int i2 = 2 >= i ? i - 1 : 2;
        int i3 = i2 + 1;
        float[][] fArr4 = new float[i3][];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr4[i4] = new float[i];
        }
        for (int i5 = 0; i5 < i; i5++) {
            fArr4[0][i5] = 1.0f;
            for (int i6 = 1; i6 < i3; i6++) {
                fArr4[i6][i5] = fArr4[i6 - 1][i5] * fArr[i5];
            }
        }
        float[][] fArr5 = new float[i3][];
        for (int i7 = 0; i7 < i3; i7++) {
            fArr5[i7] = new float[i];
        }
        float[][] fArr6 = new float[i3][];
        for (int i8 = 0; i8 < i3; i8++) {
            fArr6[i8] = new float[i3];
        }
        int i9 = 0;
        while (i9 < i3) {
            float[] fArr7 = fArr5[i9];
            float[] fArr8 = fArr4[i9];
            fArr8.getClass();
            fArr7.getClass();
            System.arraycopy(fArr8, 0, fArr7, 0, i);
            for (int i10 = 0; i10 < i9; i10++) {
                float[] fArr9 = fArr5[i10];
                float c = c(fArr7, fArr9);
                for (int i11 = 0; i11 < i; i11++) {
                    fArr7[i11] = fArr7[i11] - (fArr9[i11] * c);
                }
            }
            float sqrt = (float) Math.sqrt(c(fArr7, fArr7));
            if (sqrt < 1.0E-6f) {
                sqrt = 1.0E-6f;
            }
            float f = 1.0f / sqrt;
            for (int i12 = 0; i12 < i; i12++) {
                fArr7[i12] = fArr7[i12] * f;
            }
            float[] fArr10 = fArr6[i9];
            int i13 = 0;
            while (i13 < i3) {
                fArr10[i13] = i13 < i9 ? 0.0f : c(fArr7, fArr4[i13]);
                i13++;
            }
            i9++;
        }
        for (int i14 = i2; -1 < i14; i14--) {
            float c2 = c(fArr5[i14], fArr2);
            float[] fArr11 = fArr6[i14];
            int i15 = i14 + 1;
            if (i15 <= i2) {
                int i16 = i2;
                while (true) {
                    c2 -= fArr11[i16] * fArr3[i16];
                    if (i16 != i15) {
                        i16--;
                    }
                }
            }
            fArr3[i14] = c2 / fArr11[i14];
        }
    }
}
