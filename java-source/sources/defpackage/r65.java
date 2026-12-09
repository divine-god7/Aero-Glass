package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class r65 {
    public static final /* synthetic */ int a = 0;

    static {
        char c;
        int i;
        float[] fArr;
        float[] fArr2;
        boolean z;
        float[][] fArr3 = {new float[2], new float[2]};
        int i2 = new int[2][0];
        char c2 = 3;
        int i3 = 1;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2 || i2 == 3) {
                    c = 2;
                } else if (i2 == 4) {
                    c = 4;
                } else if (i2 == 5) {
                    c = 5;
                }
            }
            c = 1;
        } else {
            c = 3;
        }
        float[] fArr4 = fArr3[0];
        float[] fArr5 = fArr3[1];
        int length = (fArr4.length % 2) + (fArr4.length / 2);
        t57[] t57VarArr = new t57[length];
        int i4 = 0;
        while (i4 < length) {
            int i5 = i4 * 2;
            float f = fArr4[i5];
            int i6 = i5 + 1;
            float f2 = fArr4[i6];
            float f3 = fArr5[i5];
            float f4 = fArr5[i6];
            t57 t57Var = new t57((byte) 14);
            float f5 = f3 - f;
            float f6 = f4 - f2;
            float[] fArr6 = new float[101];
            if (c != c2 && Math.abs(f5) >= 0.001f && Math.abs(f6) >= 0.001f) {
                float f7 = f2 - f4;
                int i7 = i3;
                float f8 = f7;
                float f9 = 0.0f;
                float f10 = 0.0f;
                while (true) {
                    double d = (float) (((i7 * 90.0d) / 90.0d) * 0.017453292519943295d);
                    float sin = ((float) Math.sin(d)) * f5;
                    float cos = ((float) Math.cos(d)) * f7;
                    float f11 = sin - f10;
                    i = i3;
                    fArr = fArr4;
                    int i8 = i7;
                    f9 += (float) Math.hypot(f11, cos - f8);
                    fArr2 = dl0.a;
                    fArr2[i8] = f9;
                    if (i8 == 90) {
                        break;
                    }
                    i7 = i8 + 1;
                    f8 = cos;
                    i3 = i;
                    fArr4 = fArr;
                    f10 = sin;
                }
                int i9 = i;
                while (true) {
                    fArr2[i9] = fArr2[i9] / f9;
                    if (i9 == 90) {
                        break;
                    } else {
                        i9++;
                    }
                }
                for (int i10 = 0; i10 < 101; i10++) {
                    float f12 = i10 / 100.0f;
                    int binarySearch = Arrays.binarySearch(fArr2, 0, 91, f12);
                    if (binarySearch >= 0) {
                        fArr6[i10] = binarySearch / 90.0f;
                    } else if (binarySearch == -1) {
                        fArr6[i10] = 0.0f;
                    } else {
                        int i11 = -binarySearch;
                        int i12 = i11 - 2;
                        float f13 = i12;
                        float f14 = fArr2[i12];
                        fArr6[i10] = (((f12 - f14) / (fArr2[i11 - i] - f14)) + f13) / 90.0f;
                    }
                }
                z = false;
            } else {
                i = i3;
                fArr = fArr4;
                z = false;
                Math.hypot(f6, f5);
            }
            t57VarArr[i4] = t57Var;
            i4++;
            i3 = i;
            fArr4 = fArr;
            c2 = 3;
        }
    }
}
