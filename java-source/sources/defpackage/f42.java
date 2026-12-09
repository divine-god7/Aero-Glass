package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class f42 {
    public static final Paint a;

    static {
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        a = paint;
    }

    public static void a(Canvas canvas, Drawable drawable, int i) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0 || intrinsicWidth == intrinsicHeight) {
            drawable.setBounds(0, 0, i, i);
            drawable.draw(canvas);
            return;
        }
        float f = i;
        float max = f / Math.max(intrinsicWidth, intrinsicHeight);
        int W = b33.W((f - (intrinsicWidth * max)) / 2.0f);
        int W2 = b33.W((f - (intrinsicHeight * max)) / 2.0f);
        drawable.setBounds(W, W2, i - W, i - W2);
        drawable.draw(canvas);
    }

    public static Bitmap b(Drawable drawable, int i, n42 n42Var, boolean z) {
        Drawable foreground;
        n42Var.getClass();
        n32 n32Var = n42Var.f;
        int i2 = i;
        if (i2 < 1) {
            i2 = 1;
        }
        Bitmap createBitmap = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
        createBitmap.getClass();
        Canvas canvas = new Canvas(createBitmap);
        int saveLayer = canvas.saveLayer(null, null);
        boolean z2 = n42Var.i;
        boolean z3 = (z2 || z || (drawable instanceof AdaptiveIconDrawable)) ? false : true;
        boolean z4 = z && !z2;
        boolean z5 = (n32Var == n32.o || z) ? false : true;
        Drawable monochrome = (!n42Var.a || z || z5 || Build.VERSION.SDK_INT < 33 || !(drawable instanceof AdaptiveIconDrawable)) ? null : ((AdaptiveIconDrawable) drawable).getMonochrome();
        if (z3) {
            if (n32Var == n32.q || n32Var == n32.r) {
                drawable.mutate().setColorFilter(d(s07.a(n42Var)));
            }
            a(canvas, drawable, i2);
        } else if (z4) {
            a(canvas, drawable, i2);
        } else if (z5) {
            o42 c = s07.c(n42Var);
            Paint paint = new Paint();
            float f = i2;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, c.b(), c.a(), Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, f, f, paint);
            boolean z6 = drawable instanceof AdaptiveIconDrawable;
            AdaptiveIconDrawable adaptiveIconDrawable = z6 ? (AdaptiveIconDrawable) drawable : null;
            int W = b33.W(f * 0.25f);
            int W2 = b33.W((f * 0.27999997f) / 2.0f);
            if (n32Var != n32.p) {
                int b = s07.b(n42Var);
                Drawable monochrome2 = (Build.VERSION.SDK_INT < 33 || !z6) ? null : ((AdaptiveIconDrawable) drawable).getMonochrome();
                if (monochrome2 != null) {
                    Drawable mutate = monochrome2.mutate();
                    mutate.setColorFilter(new PorterDuffColorFilter(b, PorterDuff.Mode.SRC_IN));
                    int i3 = -W;
                    int i4 = W + i2;
                    mutate.setBounds(i3, i3, i4, i4);
                    mutate.draw(canvas);
                } else {
                    if ((adaptiveIconDrawable != null ? adaptiveIconDrawable.getForeground() : null) != null) {
                        Drawable mutate2 = adaptiveIconDrawable.getForeground().mutate();
                        mutate2.setColorFilter(d(b));
                        int i5 = -W;
                        int i6 = W + i2;
                        mutate2.setBounds(i5, i5, i6, i6);
                        mutate2.draw(canvas);
                    } else {
                        Drawable mutate3 = drawable.mutate();
                        mutate3.setColorFilter(d(b));
                        int i7 = i2 - W2;
                        mutate3.setBounds(W2, W2, i7, i7);
                        mutate3.draw(canvas);
                    }
                }
            } else if (adaptiveIconDrawable == null || (foreground = adaptiveIconDrawable.getForeground()) == null) {
                int i8 = i2 - W2;
                drawable.setBounds(W2, W2, i8, i8);
                drawable.draw(canvas);
            } else {
                int i9 = -W;
                int i10 = W + i2;
                foreground.setBounds(i9, i9, i10, i10);
                foreground.draw(canvas);
            }
        } else if (monochrome != null) {
            canvas.drawColor(n42Var.b);
            int W3 = b33.W(i2 * 0.25f);
            Drawable mutate4 = monochrome.mutate();
            mutate4.setColorFilter(new PorterDuffColorFilter(n42Var.c, PorterDuff.Mode.SRC_IN));
            int i11 = -W3;
            int i12 = W3 + i2;
            mutate4.setBounds(i11, i11, i12, i12);
            mutate4.draw(canvas);
        } else if (drawable instanceof AdaptiveIconDrawable) {
            AdaptiveIconDrawable adaptiveIconDrawable2 = (AdaptiveIconDrawable) drawable;
            int W4 = b33.W(i2 * 0.25f);
            Drawable background = adaptiveIconDrawable2.getBackground();
            if (background != null) {
                int i13 = -W4;
                int i14 = i2 + W4;
                background.setBounds(i13, i13, i14, i14);
                background.draw(canvas);
            }
            Drawable foreground2 = adaptiveIconDrawable2.getForeground();
            if (foreground2 != null) {
                int i15 = -W4;
                int i16 = W4 + i2;
                foreground2.setBounds(i15, i15, i16, i16);
                foreground2.draw(canvas);
            }
        } else if (z) {
            drawable.setBounds(0, 0, i2, i2);
            drawable.draw(canvas);
        } else {
            canvas.drawColor(-1);
            int W5 = b33.W((i2 * 0.27999997f) / 2.0f);
            int i17 = i2 - W5;
            drawable.setBounds(W5, W5, i17, i17);
            drawable.draw(canvas);
        }
        if (!z3 && !z4) {
            m42 m42Var = n42Var.d;
            m42Var.getClass();
            n63 a2 = m42Var.a(i2).a((Float.floatToRawIntBits(r1) << 32) | (4294967295L & Float.floatToRawIntBits(r1)), pk2.o, n63.d());
            ha a3 = ka.a();
            e44.m(a3, a2);
            Path path = a3.a;
            path.setFillType(Path.FillType.INVERSE_WINDING);
            canvas.drawPath(path, a);
        }
        canvas.restoreToCount(saveLayer);
        return createBitmap;
    }

    public static /* synthetic */ Bitmap c(Drawable drawable, int i, n42 n42Var, int i2) {
        if ((i2 & 4) != 0) {
            n42Var = new n42();
        }
        return b(drawable, i, n42Var, false);
    }

    public static ColorMatrixColorFilter d(int i) {
        return new ColorMatrixColorFilter(new ColorMatrix(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(i), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(i), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(i), 0.13818999f, 0.46488f, 0.04693f, 0.35f, 0.0f}));
    }
}
