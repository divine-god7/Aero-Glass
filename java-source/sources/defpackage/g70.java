package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class g70 implements qh0, r24, cv4, pa0, nd1, mp, pp, h20, be0, bb3 {
    public final /* synthetic */ byte o;
    public static final hy p = new hy(-1.0f, -1.0f);
    public static final hy q = new hy(0.0f, -1.0f);
    public static final hy r = new hy(1.0f, -1.0f);
    public static final hy s = new hy(-1.0f, 0.0f);
    public static final hy t = new hy(0.0f, 0.0f);
    public static final hy u = new hy(1.0f, 0.0f);
    public static final hy v = new hy(-1.0f, 1.0f);
    public static final hy w = new hy(0.0f, 1.0f);
    public static final hy x = new hy(1.0f, 1.0f);
    public static final gy y = new gy(-1.0f);
    public static final gy z = new gy(0.0f);
    public static final gy A = new gy(1.0f);
    public static final fy B = new fy(-1.0f);
    public static final fy C = new fy(0.0f);
    public static final fy D = new fy(1.0f);
    public static final /* synthetic */ g70 E = new g70(2);
    public static final g70 F = new g70(3);
    public static final g70 G = new g70(4);
    public static final /* synthetic */ g70 H = new g70(5);
    public static final g70 I = new g70(6);
    public static final g70 J = new g70(7);
    public static final /* synthetic */ g70 K = new g70(8);
    public static final /* synthetic */ g70 L = new g70(9);
    public static final /* synthetic */ g70 M = new g70(10);

    public g70() {
        this.o = (byte) 23;
        new ConcurrentHashMap();
    }

    public static Typeface o(String str, qe1 qe1Var, int i) {
        if (i == 0 && x92.j(qe1Var, qe1.t) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        if (i == 0 && x92.j(qe1Var, qe1.w) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT_BOLD;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), qe1Var.o, i == 1);
    }

    public static Font q(FontFamily fontFamily, int i) {
        FontStyle fontStyle = new FontStyle((i & 1) != 0 ? 700 : 400, (i & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int u2 = u(fontStyle, font.getStyle());
        for (int i2 = 1; i2 < fontFamily.getSize(); i2++) {
            Font font2 = fontFamily.getFont(i2);
            int u3 = u(fontStyle, font2.getStyle());
            if (u3 < u2) {
                font = font2;
                u2 = u3;
            }
        }
        return font;
    }

    public static int u(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // defpackage.h20
    public byte[] a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // defpackage.mp, defpackage.pp
    public float b() {
        return 0.0f;
    }

    @Override // defpackage.cv4
    public long c() {
        int i = b80.m;
        return b80.l;
    }

    @Override // defpackage.bb3
    public boolean d(f53 f53Var) {
        return false;
    }

    @Override // defpackage.be0
    public long e(long j, long j2) {
        float m = or4.m(j, j2);
        long floatToRawIntBits = (Float.floatToRawIntBits(m) << 32) | (Float.floatToRawIntBits(m) & 4294967295L);
        int i = t64.a;
        return floatToRawIntBits;
    }

    @Override // defpackage.bb3
    public int f() {
        return 8;
    }

    @Override // defpackage.bb3
    public boolean g(f53 f53Var) {
        return kp0.K(n63.f(x92.X(f53Var), false));
    }

    @Override // defpackage.bb3
    public void h(gl2 gl2Var, long j, tv1 tv1Var, int i, boolean z2) {
        wa3 wa3Var = gl2Var.T;
        cb3 cb3Var = wa3Var.d;
        tf2 tf2Var = cb3.i0;
        wa3Var.d.q1(cb3.o0, cb3Var.h1(j), tv1Var, 1, z2);
    }

    @Override // defpackage.mp
    public void i(tu0 tu0Var, int i, int[] iArr, pk2 pk2Var, int[] iArr2) {
        if (pk2Var == pk2.o) {
            x92.M(i, iArr, iArr2, false);
        } else {
            x92.M(i, iArr, iArr2, true);
        }
    }

    @Override // defpackage.cv4
    public w00 j() {
        return null;
    }

    @Override // defpackage.pp
    public void k(tu0 tu0Var, int i, int[] iArr, int[] iArr2) {
        x92.M(i, iArr, iArr2, false);
    }

    @Override // defpackage.cv4
    public float l() {
        return Float.NaN;
    }

    @Override // defpackage.bb3
    public boolean m(tv1 tv1Var, gl2 gl2Var) {
        return false;
    }

    @Override // defpackage.bb3
    public boolean n(gl2 gl2Var) {
        ta4 w2 = gl2Var.w();
        boolean z2 = false;
        if (w2 != null && w2.r) {
            z2 = true;
        }
        return !z2;
    }

    public Typeface p(Context context, List list, int i) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily s2 = s((te1[]) list.get(0), contentResolver);
            if (s2 == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(s2);
            for (int i2 = 1; i2 < list.size(); i2++) {
                FontFamily s3 = s((te1[]) list.get(i2), contentResolver);
                if (s3 != null) {
                    customFallbackBuilder.addCustomFallback(s3);
                }
            }
            return customFallbackBuilder.setStyle(q(s2, i).getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            return null;
        }
    }

    @Override // defpackage.pa0
    public Object r(sh shVar) {
        switch (this.o) {
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return new q56((w43) shVar.a(w43.class));
            case 9:
                return new r51(shVar.d(a53.class));
            default:
                q57.c();
                return new za6((byte) 0);
        }
    }

    public FontFamily s(te1[] te1VarArr, ContentResolver contentResolver) {
        Font font;
        String str;
        ParcelFileDescriptor openFileDescriptor;
        FontFamily.Builder builder = null;
        for (te1 te1Var : te1VarArr) {
            if (Objects.equals(te1Var.a.getScheme(), "systemfont")) {
                font = t(te1Var);
            } else {
                try {
                    Uri uri = te1Var.a;
                    str = te1Var.e;
                    openFileDescriptor = contentResolver.openFileDescriptor(uri, "r", null);
                } catch (IOException e) {
                    Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
                }
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    font = null;
                } else {
                    try {
                        Font.Builder ttcIndex = new Font.Builder(openFileDescriptor).setWeight(te1Var.c).setSlant(te1Var.d ? 1 : 0).setTtcIndex(te1Var.b);
                        if (!TextUtils.isEmpty(str)) {
                            ttcIndex.setFontVariationSettings(str);
                        }
                        font = ttcIndex.build();
                        openFileDescriptor.close();
                    } catch (Throwable th) {
                        try {
                            openFileDescriptor.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            }
            if (font != null) {
                if (builder == null) {
                    builder = new FontFamily.Builder(font);
                } else {
                    builder.addFont(font);
                }
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    public Font t(te1 te1Var) {
        throw new UnsupportedOperationException("Getting font from Typeface is not supported before API31");
    }

    public String toString() {
        switch (this.o) {
            case w17.c /* 12 */:
                return "Arrangement#SpaceBetween";
            case 14:
                return "Empty";
            case 21:
                int hashCode = hashCode();
                or4.i(16);
                String num = Integer.toString(hashCode, 16);
                num.getClass();
                return ru3.p("CreationExtras.Key@", num, "<", fz3.a(Bundle.class).c(), ">");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ g70(byte b) {
        this.o = b;
    }
}
