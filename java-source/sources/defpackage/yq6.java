package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class yq6 {
    public static final c23 a(Bitmap bitmap, Bitmap bitmap2, vy3 vy3Var) {
        int i;
        char c;
        int i2;
        char c2;
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4;
        float f;
        int y;
        int i3;
        float f2;
        int i4;
        float f3 = vy3Var.a;
        float f4 = vy3Var.c;
        float f5 = (f4 - f3) * 0.08f;
        float max = Math.max(0.0f, f3 - f5);
        float f6 = vy3Var.b;
        float f7 = vy3Var.d;
        float f8 = (f7 - f6) * 0.08f;
        float max2 = Math.max(0.0f, f6 - f8);
        float min = Math.min(1.0f, f5 + f4);
        float min2 = Math.min(1.0f, f8 + f7);
        vy3 vy3Var2 = new vy3(max, max2, min, min2);
        int width = (int) (bitmap.getWidth() * max);
        int height = (int) (bitmap.getHeight() * max2);
        int W = b33.W(bitmap.getWidth() * min);
        int width2 = bitmap.getWidth();
        if (W > width2) {
            W = width2;
        }
        int W2 = b33.W(bitmap.getHeight() * min2);
        int height2 = bitmap.getHeight();
        if (W2 > height2) {
            W2 = height2;
        }
        int i5 = W - width;
        if (i5 < 2 || (i = W2 - height) < 2) {
            return null;
        }
        float min3 = Math.min(1.0f, 768.0f / Math.max(i5, i));
        int max3 = Math.max(2, b33.W(i5 * min3));
        int max4 = Math.max(2, b33.W(i * min3));
        Paint paint = new Paint(2);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap createBitmap = Bitmap.createBitmap(max3, max4, config);
        createBitmap.getClass();
        Canvas canvas = new Canvas(createBitmap);
        Rect rect = new Rect(width, height, W, W2);
        int i6 = 0;
        canvas.drawBitmap(bitmap, rect, new Rect(0, 0, max3, max4), paint);
        Bitmap createBitmap2 = Bitmap.createBitmap(max3, max4, config);
        createBitmap2.getClass();
        float f9 = min - max;
        float f10 = max3;
        float f11 = min2 - max2;
        float f12 = max4;
        new Canvas(createBitmap2).drawBitmap(bitmap2, (Rect) null, new RectF(((f3 - max) / f9) * f10, ((f6 - max2) / f11) * f12, ((f4 - max) / f9) * f10, ((f7 - max2) / f11) * f12), paint);
        int i7 = max3 * max4;
        int[] iArr = new int[i7];
        createBitmap.getPixels(iArr, 0, max3, 0, 0, max3, max4);
        int[] iArr2 = new int[i7];
        createBitmap2.getPixels(iArr2, 0, max3, 0, 0, max3, max4);
        int i8 = max3;
        createBitmap.recycle();
        createBitmap2.recycle();
        int max5 = Math.max(3, b33.W(Math.max(i8, max4) * 0.01f));
        boolean[] zArr = new boolean[i7];
        int i9 = 0;
        while (true) {
            c = 24;
            i2 = 1;
            boolean z = true;
            if (i9 >= i7) {
                break;
            }
            if ((iArr2[i9] >>> 24) <= 24) {
                z = false;
            }
            zArr[i9] = z;
            i9++;
        }
        boolean[] b = b(zArr, i8, max4, max5);
        fq2 fq2Var = new fq2(i8, max4);
        int i10 = 0;
        while (true) {
            c2 = 255;
            if (i10 >= i7) {
                break;
            }
            if (!b[i10]) {
                int i11 = iArr[i10];
                fq2Var.c[i10] = (i11 >> 16) & 255;
                fq2Var.d[i10] = (i11 >> 8) & 255;
                fq2Var.e[i10] = 255 & i11;
                fq2Var.f[i10] = 1.0f;
            }
            i10++;
        }
        ArrayList W3 = w70.W(fq2Var);
        while (true) {
            if (((fq2) v70.C0(W3)).a <= i2 && ((fq2) v70.C0(W3)).b <= i2) {
                break;
            }
            int[] iArr3 = iArr;
            char c3 = c;
            int i12 = i2;
            boolean[] zArr2 = b;
            vy3 vy3Var3 = vy3Var2;
            fq2 fq2Var2 = (fq2) v70.C0(W3);
            int i13 = fq2Var2.a;
            int i14 = fq2Var2.b;
            fq2 fq2Var3 = new fq2((i13 + 1) / 2, (i14 + 1) / 2);
            int i15 = i6;
            while (true) {
                fArr = fq2Var3.e;
                fArr2 = fq2Var3.d;
                fArr3 = fq2Var3.c;
                fArr4 = fq2Var3.f;
                if (i15 >= i14) {
                    break;
                }
                while (i6 < i13) {
                    int i16 = (i15 * i13) + i6;
                    int i17 = i8;
                    int i18 = (i6 / 2) + ((i15 / 2) * fq2Var3.a);
                    fArr3[i18] = fArr3[i18] + fq2Var2.c[i16];
                    fArr2[i18] = fArr2[i18] + fq2Var2.d[i16];
                    fArr[i18] = fArr[i18] + fq2Var2.e[i16];
                    fArr4[i18] = fArr4[i18] + fq2Var2.f[i16];
                    i6++;
                    i8 = i17;
                }
                i15++;
                i6 = 0;
            }
            int i19 = i8;
            int length = fArr4.length;
            for (int i20 = 0; i20 < length; i20++) {
                float f13 = fArr4[i20];
                if (f13 > 1.0f) {
                    fArr3[i20] = fArr3[i20] / f13;
                    fArr2[i20] = fArr2[i20] / f13;
                    fArr[i20] = fArr[i20] / f13;
                    fArr4[i20] = 1.0f;
                }
            }
            W3.add(fq2Var3);
            c = c3;
            b = zArr2;
            vy3Var2 = vy3Var3;
            iArr = iArr3;
            i8 = i19;
            c2 = 255;
            i6 = 0;
            i2 = i12;
        }
        int size = W3.size() - 2;
        while (-1 < size) {
            fq2 fq2Var4 = (fq2) W3.get(size);
            fq2 fq2Var5 = (fq2) W3.get(size + 1);
            float[] fArr5 = fq2Var4.f;
            char c4 = c;
            int i21 = fq2Var4.a;
            fq2Var5.getClass();
            int i22 = i2;
            int i23 = fq2Var5.a;
            int i24 = i23 - 1;
            float f14 = i24;
            int i25 = fq2Var5.b - 1;
            int[] iArr4 = iArr;
            float f15 = i25;
            int i26 = size;
            int i27 = fq2Var4.b;
            int i28 = 0;
            while (i28 < i27) {
                int i29 = i27;
                int i30 = i28;
                float x = b33.x(((i28 + 0.5f) / 2.0f) - 0.5f, 0.0f, f15);
                boolean[] zArr3 = b;
                vy3 vy3Var4 = vy3Var2;
                int floor = (int) Math.floor(x);
                int min4 = Math.min(floor + 1, i25);
                float f16 = x - floor;
                int i31 = 0;
                while (i31 < i21) {
                    int i32 = (i30 * i21) + i31;
                    float f17 = 1.0f - fArr5[i32];
                    int i33 = floor;
                    if (f17 > 0.0f) {
                        i3 = i31;
                        float x2 = b33.x(((i31 + 0.5f) / 2.0f) - 0.5f, 0.0f, f14);
                        f2 = f16;
                        i4 = i21;
                        int floor2 = (int) Math.floor(x2);
                        int min5 = Math.min(floor2 + 1, i24);
                        float f18 = x2 - floor2;
                        int i34 = i33 * i23;
                        int i35 = i34 + floor2;
                        int i36 = i34 + min5;
                        int i37 = min4 * i23;
                        int i38 = i37 + floor2;
                        int i39 = i37 + min5;
                        float f19 = 1.0f - f18;
                        float f20 = 1.0f - f2;
                        float f21 = f19 * f20;
                        float f22 = f20 * f18;
                        float f23 = f19 * f2;
                        float f24 = f18 * f2;
                        float[] fArr6 = fq2Var5.f;
                        float f25 = (fArr6[i39] * f24) + (fArr6[i38] * f23) + (fArr6[i36] * f22) + (fArr6[i35] * f21);
                        if (f25 > 0.0f) {
                            float[] fArr7 = fq2Var4.c;
                            float f26 = fArr7[i32];
                            float[] fArr8 = fq2Var5.c;
                            fArr7[i32] = ((((fArr8[i39] * f24) + ((fArr8[i38] * f23) + ((fArr8[i36] * f22) + (fArr8[i35] * f21)))) * f17) / f25) + f26;
                            float[] fArr9 = fq2Var4.d;
                            float f27 = fArr9[i32];
                            float[] fArr10 = fq2Var5.d;
                            fArr9[i32] = ((((fArr10[i39] * f24) + ((fArr10[i38] * f23) + ((fArr10[i36] * f22) + (fArr10[i35] * f21)))) * f17) / f25) + f27;
                            float[] fArr11 = fq2Var4.e;
                            float f28 = fArr11[i32];
                            float[] fArr12 = fq2Var5.e;
                            fArr11[i32] = ((((fArr12[i39] * f24) + ((fArr12[i38] * f23) + ((fArr12[i36] * f22) + (fArr12[i35] * f21)))) * f17) / f25) + f28;
                            fArr5[i32] = 1.0f;
                        }
                    } else {
                        i3 = i31;
                        f2 = f16;
                        i4 = i21;
                    }
                    i21 = i4;
                    f16 = f2;
                    i31 = i3 + 1;
                    floor = i33;
                }
                vy3Var2 = vy3Var4;
                i27 = i29;
                i28 = i30 + 1;
                b = zArr3;
            }
            size = i26 - 1;
            c = c4;
            iArr = iArr4;
            i2 = i22;
        }
        boolean[] zArr4 = b;
        int[] iArr5 = iArr;
        vy3 vy3Var5 = vy3Var2;
        fq2 fq2Var6 = (fq2) v70.v0(W3);
        int[] iArr6 = new int[i7];
        for (int i40 = 0; i40 < i7; i40++) {
            if (zArr4[i40]) {
                float f29 = fq2Var6.f[i40];
                Float valueOf = f29 > 0.0f ? Float.valueOf(f29) : null;
                float floatValue = valueOf != null ? valueOf.floatValue() : 1.0f;
                y = b33.y(b33.W(fq2Var6.e[i40] / floatValue), 0, 255) | (b33.y(b33.W(fq2Var6.c[i40] / floatValue), 0, 255) << 16) | (-16777216) | (b33.y(b33.W(fq2Var6.d[i40] / floatValue), 0, 255) << 8);
            } else {
                y = iArr5[i40];
            }
            iArr6[i40] = y;
        }
        boolean[] b2 = b(zArr4, i8, max4, 3);
        float[] fArr13 = new float[i7];
        for (int i41 = 0; i41 < max4; i41++) {
            for (int i42 = 0; i42 < i8; i42++) {
                int max6 = Math.max(0, i42 - 3);
                int min6 = Math.min(i8 - 1, i42 + 3);
                int i43 = 0;
                if (max6 <= min6) {
                    while (true) {
                        if (b2[(i41 * i8) + max6]) {
                            i43++;
                        }
                        if (max6 != min6) {
                            max6++;
                        }
                    }
                }
                fArr13[(i41 * i8) + i42] = i43 / ((Math.min(r9, r12) - Math.max(0, r8)) + 1);
            }
        }
        float[] fArr14 = new float[i7];
        for (int i44 = 0; i44 < max4; i44++) {
            int max7 = Math.max(0, i44 - 3);
            int min7 = Math.min(max4 - 1, i44 + 3);
            for (int i45 = 0; i45 < i8; i45++) {
                if (max7 <= min7) {
                    int i46 = max7;
                    f = 0.0f;
                    while (true) {
                        f += fArr13[(i46 * i8) + i45];
                        if (i46 != min7) {
                            i46++;
                        }
                    }
                } else {
                    f = 0.0f;
                }
                fArr14[(i44 * i8) + i45] = f / ((min7 - max7) + 1);
            }
        }
        int[] iArr7 = new int[i7];
        for (int i47 = 0; i47 < i7; i47++) {
            iArr7[i47] = (b33.y(b33.W(fArr14[i47] * 255.0f), 0, 255) << 24) | (iArr6[i47] & 16777215);
        }
        Bitmap createBitmap3 = Bitmap.createBitmap(iArr7, i8, max4, Bitmap.Config.ARGB_8888);
        createBitmap3.getClass();
        return new c23(new z8(createBitmap3), vy3Var5, (byte) 5);
    }

    public static final boolean[] b(boolean[] zArr, int i, int i2, int i3) {
        int i4 = 0;
        while (i4 < i3) {
            boolean[] copyOf = Arrays.copyOf(zArr, zArr.length);
            int i5 = 0;
            while (i5 < i2) {
                int i6 = 0;
                while (i6 < i) {
                    int i7 = (i5 * i) + i6;
                    if (!zArr[i7]) {
                        copyOf[i7] = (i6 > 0 && zArr[i7 + (-1)]) || (i6 < i + (-1) && zArr[i7 + 1]) || ((i5 > 0 && zArr[((i5 + (-1)) * i) + i6]) || (i5 < i2 + (-1) && zArr[((i5 + 1) * i) + i6]));
                    }
                    i6++;
                }
                i5++;
            }
            i4++;
            zArr = copyOf;
        }
        return zArr;
    }

    public static boolean c(ht6 ht6Var, Collection collection) {
        collection.getClass();
        if (collection instanceof sy5) {
            collection = ((sy5) collection).zza();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= ht6Var.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= ht6Var.remove(it.next());
            }
            return z;
        }
        Iterator<E> it2 = ht6Var.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
