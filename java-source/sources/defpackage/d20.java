package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.Locale;
import java.util.Map;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class d20 {
    public static final d20 A;
    public static final d20 B;
    public static final d20 C;
    public static final d20 D;
    public static final d20 E;
    public static final d20 F;
    public static final d20 G;
    public static final d20 H;
    public static final d20 I;
    public static final d20 J;
    public static final d20 K;
    public static final /* synthetic */ d20[] L;
    public static final /* synthetic */ x41 M;
    public static final za6 u;
    public static final d20 v;
    public static final d20 w;
    public static final d20 x;
    public static final d20 y;
    public static final d20 z;
    public final int o;
    public final int p;
    public final int q;
    public final float r;
    public final boolean s;
    public final boolean t;

    static {
        d20 d20Var = new d20("RONIN", 0, 2131755298, 2131165315, 2131165316, 0.45f, 32);
        v = d20Var;
        d20 d20Var2 = new d20("SEA_GLASS", 1, 2131755301, 2131165321, 2131165322, 0.5f, true, false);
        d20 d20Var3 = new d20("SILK", 2, 2131755302, 2131165323, 2131165324, 0.5f, true, false);
        d20 d20Var4 = new d20("SUNSET_DUNES", 3, 2131755309, 2131165327, 2131165328, 0.5f, true, false);
        d20 d20Var5 = new d20("INK", 4, 2131755291, 2131165303, 2131165304, 0.5f, true, false);
        w = d20Var5;
        d20 d20Var6 = new d20("HOPE", 5, 2131755290, 2131165301, 2131165302, 0.5f, 32);
        x = d20Var6;
        d20 d20Var7 = new d20("ORBIT", 6, 2131755296, 2131165311, 2131165312, 0.59f, 32);
        y = d20Var7;
        d20 d20Var8 = new d20("GOLDEN_HOUR", 7, 2131755288, 2131165299, 2131165300, 0.6f, 32);
        z = d20Var8;
        d20 d20Var9 = new d20("MOONLIGHT", 8, 2131755295, 2131165309, 2131165310, 0.64f, 32);
        A = d20Var9;
        d20 d20Var10 = new d20("SURF", 9, 2131755310, 2131165329, 2131165330, 0.47f, 32);
        d20 d20Var11 = new d20("SAKURA", 10, 2131755300, 2131165319, 2131165320, 0.63f, 32);
        B = d20Var11;
        d20 d20Var12 = new d20("ROOFTOP", 11, 2131755299, 2131165317, 2131165318, 0.68f, 32);
        C = d20Var12;
        d20 d20Var13 = new d20("JUNGLE", 12, 2131755293, 2131165307, 2131165308, 0.46f, 32);
        d20 d20Var14 = new d20("AURORA", 13, 2131755283, 2131165295, 2131165296, 0.57f, 32);
        D = d20Var14;
        d20 d20Var15 = new d20("STARLIGHT", 14, 2131755303, 2131165325, 2131165326, 0.54f, 32);
        E = d20Var15;
        d20 d20Var16 = new d20("BIG_AIR", 15, 2131755284, 2131165297, 2131165298, 0.35f, 32);
        F = d20Var16;
        d20 d20Var17 = new d20("RAINIER", 16, 2131755297, 2131165313, 2131165314, 0.3f, 48);
        d20 d20Var18 = new d20("JOSHUA_TREE", 17, 2131755292, 2131165305, 2131165306, 0.45f, 48);
        int i = 0;
        d20 d20Var19 = new d20("ALPENGLOW", 18, 2131755282, 0, i, 0.0f, 62);
        G = d20Var19;
        int i2 = 0;
        d20 d20Var20 = new d20("DUNES", 19, 2131755286, i, i2, 0.0f, 62);
        int i3 = 0;
        d20 d20Var21 = new d20("LAGOON", 20, 2131755294, i2, i3, 0.0f, 62);
        H = d20Var21;
        int i4 = 0;
        d20 d20Var22 = new d20("DUSK", 21, 2131755287, i3, i4, 0.0f, 62);
        I = d20Var22;
        int i5 = 0;
        d20 d20Var23 = new d20("BLOOM", 22, 2131755285, i4, i5, 0.0f, 62);
        J = d20Var23;
        d20 d20Var24 = new d20("GRAPHITE", 23, 2131755289, i5, 0, 0.0f, 62);
        K = d20Var24;
        d20[] d20VarArr = {d20Var, d20Var2, d20Var3, d20Var4, d20Var5, d20Var6, d20Var7, d20Var8, d20Var9, d20Var10, d20Var11, d20Var12, d20Var13, d20Var14, d20Var15, d20Var16, d20Var17, d20Var18, d20Var19, d20Var20, d20Var21, d20Var22, d20Var23, d20Var24};
        L = d20VarArr;
        M = new x41(d20VarArr);
        u = new za6((byte) 12);
    }

    public /* synthetic */ d20(String str, int i, int i2, int i3, int i4, float f, int i5) {
        this(str, i, i2, (i5 & 2) != 0 ? 0 : i3, (i5 & 4) != 0 ? 0 : i4, (i5 & 8) != 0 ? 0.5f : f, (i5 & 16) == 0, true);
    }

    public static d20 valueOf(String str) {
        return (d20) Enum.valueOf(d20.class, str);
    }

    public static d20[] values() {
        return (d20[]) L.clone();
    }

    public final String a() {
        String lowerCase = name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return "bundled-" + lowerCase + "-r1";
    }

    public final Bitmap b(long j, Resources resources) {
        int i;
        int i2 = (int) (j >> 32);
        int i3 = 1;
        if (i2 < 1) {
            i2 = 1;
        }
        int i4 = (int) (j & 4294967295L);
        if (i4 < 1) {
            i4 = 1;
        }
        long j2 = (i4 & 4294967295L) | (i2 << 32);
        int i5 = this.p;
        if (i5 == 0) {
            z8 b = or4.b((int) (j2 >> 32), (int) (j2 & 4294967295L), 0, 28);
            long floatToRawIntBits = (Float.floatToRawIntBits(r12) << 32) | (Float.floatToRawIntBits(r10) & 4294967295L);
            d40 d40Var = new d40();
            wu0 d = n63.d();
            o5 a = p5.a(b);
            c40 c40Var = d40Var.o;
            tu0 tu0Var = c40Var.a;
            pk2 pk2Var = c40Var.b;
            b40 b40Var = c40Var.c;
            long j3 = c40Var.d;
            c40Var.a = d;
            c40Var.b = pk2.o;
            c40Var.c = a;
            c40Var.d = floatToRawIntBits;
            a.o();
            e20.b(d40Var, this);
            a.l();
            c40Var.a = tu0Var;
            c40Var.b = pk2Var;
            c40Var.c = b40Var;
            c40Var.d = j3;
            return u42.h(b);
        }
        if (resources == null) {
            kp.w("A photograph needs the app's resources");
            return null;
        }
        Map map = e20.a;
        int i6 = (int) (j2 >> 32);
        if (i6 <= 0 || (i = (int) (4294967295L & j2)) <= 0) {
            throw new IllegalArgumentException(("No size to render " + name() + " at: " + b92.b(j2)).toString());
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(resources, i5, options);
        while (true) {
            int i7 = i3 * 2;
            if (options.outWidth / i7 < i6 || options.outHeight / i7 < i) {
                break;
            }
            i3 = i7;
        }
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = i3;
        Bitmap decodeResource = BitmapFactory.decodeResource(resources, i5, options2);
        if (decodeResource == null) {
            throw new IllegalStateException((name() + "'s photograph can't be read").toString());
        }
        float f = i6;
        float f2 = i;
        float max = Math.max(f / decodeResource.getWidth(), f2 / decodeResource.getHeight());
        float B2 = ru3.B(decodeResource.getWidth(), max, f, 2.0f);
        float height = decodeResource.getHeight() * max;
        float x2 = b33.x((f2 / 2.0f) - (this.r * height), Math.min(f2 - height, 0.0f), 0.0f);
        Bitmap createBitmap = Bitmap.createBitmap(i6, i, Bitmap.Config.ARGB_8888);
        createBitmap.getClass();
        new Canvas(createBitmap).drawBitmap(decodeResource, (Rect) null, new RectF(B2, x2, (decodeResource.getWidth() * max) + B2, (decodeResource.getHeight() * max) + x2), new Paint(2));
        decodeResource.recycle();
        return createBitmap;
    }

    public d20(String str, int i, int i2, int i3, int i4, float f, boolean z2, boolean z3) {
        this.o = i2;
        this.p = i3;
        this.q = i4;
        this.r = f;
        this.s = z2;
        this.t = z3;
    }
}
