package defpackage;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class tt6 {
    public static final xm0 a(Bitmap bitmap, float[] fArr) {
        bitmap.getClass();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = width * height;
        if (fArr.length < i) {
            return null;
        }
        int[] iArr = new int[i];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        int i2 = -1;
        int i3 = -1;
        int i4 = width;
        int i5 = height;
        for (int i6 = 0; i6 < height; i6++) {
            for (int i7 = 0; i7 < width; i7++) {
                int i8 = (i6 * width) + i7;
                float x = b33.x((fArr[i8] - 0.35f) / 0.29999998f, 0.0f, 1.0f);
                int W = b33.W((3.0f - (2.0f * x)) * x * x * 255.0f);
                iArr[i8] = (iArr[i8] & 16777215) | (W << 24);
                if (W > 0) {
                    i4 = Math.min(i4, i7);
                    i2 = Math.max(i2, i7);
                    i5 = Math.min(i5, i6);
                    i3 = Math.max(i3, i6);
                }
            }
        }
        if (i2 < 0) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(iArr, (i5 * width) + i4, width, (i2 - i4) + 1, (i3 - i5) + 1, Bitmap.Config.ARGB_8888);
        createBitmap.getClass();
        return new xm0(createBitmap, i4, i5, (width << 32) | (height & 4294967295L));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
    
        r3 = r0.getHistoricalProcessExitReasons(r3.getPackageName(), 0, 1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.n03 b(android.content.Context r3) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            n03 r2 = defpackage.n03.q
            if (r0 >= r1) goto L9
            return r2
        L9:
            java.lang.Class<android.app.ActivityManager> r0 = android.app.ActivityManager.class
            java.lang.Object r0 = r3.getSystemService(r0)
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0
            if (r0 == 0) goto L3d
            java.lang.String r3 = r3.getPackageName()
            java.util.List r3 = defpackage.f3.D(r0, r3)
            if (r3 == 0) goto L3d
            java.lang.Object r3 = defpackage.v70.w0(r3)
            android.app.ApplicationExitInfo r3 = defpackage.f3.d(r3)
            if (r3 == 0) goto L3d
            int r3 = defpackage.c2.u(r3)
            r0 = 4
            if (r3 == r0) goto L3a
            r0 = 5
            if (r3 == r0) goto L3a
            r0 = 6
            if (r3 == r0) goto L3a
            r0 = 7
            if (r3 == r0) goto L3a
            n03 r3 = defpackage.n03.p
            return r3
        L3a:
            n03 r3 = defpackage.n03.o
            return r3
        L3d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tt6.b(android.content.Context):n03");
    }

    public static final String c(boolean z, float[] fArr, int i, int i2, long j) {
        int i3 = 0;
        for (float f : fArr) {
            if (f > 0.5f) {
                i3++;
            }
        }
        return (z ? "a subject" : "no subject") + ", " + (fArr.length != 0 ? (i3 * 100) / fArr.length : 0) + "% of a " + i + " × " + i2 + " photo, in " + j + " ms";
    }
}
