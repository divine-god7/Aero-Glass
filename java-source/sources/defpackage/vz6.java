package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class vz6 {
    public static float[] a(float[] fArr, int i, int i2, int i3, boolean z) {
        float[] fArr2 = new float[fArr.length];
        int i4 = z ? i2 : i;
        int i5 = z ? i : i2;
        int i6 = 1;
        int i7 = z ? 1 : i;
        int i8 = i5 - 1;
        float f = 1.0f / ((i3 * 2) + 1);
        int i9 = 0;
        while (i9 < i4) {
            int i10 = z ? i9 * i : i9;
            int i11 = -i3;
            float f2 = 0.0f;
            if (i11 <= i3) {
                while (true) {
                    f2 += fArr[(Math.min(Math.max(i11, 0), i8) * i7) + i10];
                    if (i11 == i3) {
                        break;
                    }
                    i11++;
                }
            }
            int i12 = 0;
            int i13 = i10;
            while (i12 < i5) {
                fArr2[i13] = f2 * f;
                f2 += fArr[(Math.min((i12 + i3) + i6, i8) * i7) + i10] - fArr[(Math.max(i12 - i3, 0) * i7) + i10];
                i13 += i7;
                i12++;
                i6 = 1;
            }
            i9++;
            i6 = 1;
        }
        return fArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0146 A[LOOP:5: B:30:0x00fc->B:39:0x0146, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.dt1 b(java.lang.String r46, defpackage.mj1 r47, float r48, float r49) {
        /*
            Method dump skipped, instructions count: 1330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vz6.b(java.lang.String, mj1, float, float):dt1");
    }
}
