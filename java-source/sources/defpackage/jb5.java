package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jb5 {
    public static final av6 p;
    public static final jb5 q;
    public static final jb5 r;
    public static final /* synthetic */ jb5[] s;
    public static final /* synthetic */ x41 t;
    public final int o;

    static {
        jb5 jb5Var = new jb5(0, 2131755307, "NATURAL");
        q = jb5Var;
        jb5 jb5Var2 = new jb5(1, 2131755306, "BLACK_AND_WHITE");
        jb5 jb5Var3 = new jb5(2, 2131755305, "DUOTONE");
        jb5 jb5Var4 = new jb5(3, 2131755308, "COLOR_WASH");
        r = jb5Var4;
        jb5[] jb5VarArr = {jb5Var, jb5Var2, jb5Var3, jb5Var4};
        s = jb5VarArr;
        t = new x41(jb5VarArr);
        p = new av6((byte) 26);
    }

    public jb5(int i, int i2, String str) {
        this.o = i2;
    }

    public static jb5 valueOf(String str) {
        return (jb5) Enum.valueOf(jb5.class, str);
    }

    public static jb5[] values() {
        return (jb5[]) s.clone();
    }

    public final Bitmap a(Bitmap bitmap) {
        float[] b = b();
        if (b == null) {
            return bitmap;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        createBitmap.getClass();
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(b));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        if (c().length == 0) {
            return createBitmap;
        }
        Paint paint2 = new Paint();
        paint2.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, bitmap.getHeight(), c(), (float[]) null, Shader.TileMode.CLAMP));
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.MULTIPLY));
        canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), paint2);
        return createBitmap;
    }

    public final float[] b() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return null;
        }
        if (ordinal == 1) {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(0.0f);
            return colorMatrix.getArray();
        }
        if (ordinal == 2) {
            p.getClass();
            gv4 gv4Var = new gv4((byte) 25);
            return aq.A0(aq.A0(aq.A0((float[]) gv4Var.k(gb5.v), (float[]) gv4Var.k(hb5.v)), (float[]) gv4Var.k(ib5.v)), new float[]{0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        }
        if (ordinal != 3) {
            g24.c();
            return null;
        }
        ColorMatrix colorMatrix2 = new ColorMatrix();
        colorMatrix2.setSaturation(0.25f);
        return colorMatrix2.getArray();
    }

    public final int[] c() {
        return this == r ? new int[]{-24960, -5011201} : new int[0];
    }
}
