package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class u24 {
    public final float a;
    public final float b;
    public final float[] c;

    public u24(float f, float f2) {
        this.a = f;
        this.b = f2;
        float f3 = 48.0f;
        int i = 1;
        int max = Math.max(1, b33.W((f2 * 48.0f) / f));
        int i2 = max * 48;
        float[] fArr = new float[i2];
        int i3 = 0;
        while (i3 < i2) {
            float f4 = 0.5f;
            float f5 = this.a;
            float f6 = (((i3 % 48) + 0.5f) / f3) * f5;
            float f7 = this.b;
            float f8 = (((i3 / 48) + 0.5f) / max) * f7;
            float B = ru3.B(f5, 0.5f, f6, f7);
            float B2 = ru3.B(f7, 0.5f, f8, f7);
            float f9 = (f6 / f7) * 4.0f;
            float f10 = (f8 / f7) * 4.0f;
            float f11 = 0.0f;
            float f12 = 0.5f;
            int i4 = 0;
            while (i4 < 5) {
                int i5 = i3;
                float floor = (float) Math.floor(f9);
                float f13 = f4;
                float f14 = B;
                float floor2 = (float) Math.floor(f10);
                float f15 = f9 - floor;
                float f16 = f10 - floor2;
                int i6 = max;
                float C = ru3.C(f15, 2.0f, 3.0f, f15 * f15);
                float C2 = ru3.C(f16, 2.0f, 3.0f, f16 * f16);
                float c = b26.c(floor, floor2);
                float f17 = floor + 1.0f;
                float c2 = ((b26.c(f17, floor2) - c) * C) + c;
                float f18 = floor2 + 1.0f;
                float c3 = b26.c(floor, f18);
                f11 += ((((((b26.c(f17, f18) - c3) * C) + c3) - c2) * C2) + c2) * f12;
                f9 *= 2.03f;
                f10 *= 2.03f;
                f12 *= f13;
                i4++;
                f4 = f13;
                max = i6;
                i3 = i5;
                B = f14;
            }
            int i7 = i3;
            float f19 = B;
            fArr[i7] = (((float) Math.sqrt((B2 * B2) + (f19 * f19))) * 0.75f) + (f11 * 0.7f);
            i3 = i7 + 1;
            max = max;
            i = 1;
            f3 = 48.0f;
        }
        if (i2 > i) {
            Arrays.sort(fArr);
        }
        this.c = fArr;
    }
}
