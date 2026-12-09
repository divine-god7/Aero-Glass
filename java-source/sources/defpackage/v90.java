package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.util.LruCache;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class v90 {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;

    public v90(int i, byte b) {
        this.a = b;
        switch (b) {
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                this.b = i;
                this.c = new LruCache(24);
                break;
            default:
                this.c = new int[i];
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x01df, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r2.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.v90 e(android.content.res.Resources r29, int r30, android.content.res.Resources.Theme r31) {
        /*
            Method dump skipped, instructions count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v90.e(android.content.res.Resources, int, android.content.res.Resources$Theme):v90");
    }

    public void a(long j) {
        if (d(j)) {
            return;
        }
        int i = this.b;
        long[] jArr = (long[]) this.c;
        if (i >= jArr.length) {
            jArr = Arrays.copyOf(jArr, Math.max(i + 1, jArr.length * 2));
            this.c = jArr;
        }
        jArr[i] = j;
        if (i >= this.b) {
            this.b = i + 1;
        }
    }

    public Typeface b(Context context, float f) {
        Typeface a;
        int i = this.b;
        context.getClass();
        int y = b33.y(b33.W(f / 10.0f) * 10, 1, 1000);
        LruCache lruCache = (LruCache) this.c;
        Typeface typeface = (Typeface) lruCache.get(Integer.valueOf(y));
        if (typeface != null) {
            return typeface;
        }
        try {
            Font build = new Font.Builder(context.getResources(), i).setWeight(y).setFontVariationSettings("'wght' " + y).build();
            build.getClass();
            a = new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setSystemFallback("sans-serif").build();
        } catch (IOException unused) {
            a = c24.a(context, i);
            if (a == null) {
                a = Typeface.DEFAULT_BOLD;
            }
        }
        lruCache.put(Integer.valueOf(y), a);
        a.getClass();
        return a;
    }

    public void c() {
        this.b = 0;
    }

    public boolean d(long j) {
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (((long[]) this.c)[i2] == j) {
                return true;
            }
        }
        return false;
    }

    public void f(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = (char[]) this.c;
        if (cArr.length <= i3) {
            int i4 = i * 2;
            if (i3 < i4) {
                i3 = i4;
            }
            this.c = Arrays.copyOf(cArr, i3);
        }
    }

    public long g(int i) {
        return ((long[]) this.c)[i];
    }

    public int h() {
        return this.b;
    }

    public boolean i() {
        return this.b == 0;
    }

    public void j(int i, int i2, int i3) {
        int i4 = this.b;
        int[] iArr = (int[]) this.c;
        int i5 = i4 + 3;
        if (i5 >= iArr.length) {
            iArr = Arrays.copyOf(iArr, iArr.length * 2);
            this.c = iArr;
        }
        iArr[i4] = i + i3;
        iArr[i4 + 1] = i2 + i3;
        iArr[i4 + 2] = i3;
        this.b = i5;
    }

    public void k(int i, int i2, int i3, int i4) {
        int i5 = this.b;
        int[] iArr = (int[]) this.c;
        int i6 = i5 + 4;
        if (i6 >= iArr.length) {
            iArr = Arrays.copyOf(iArr, iArr.length * 2);
            this.c = iArr;
        }
        iArr[i5] = i;
        iArr[i5 + 1] = i2;
        iArr[i5 + 2] = i3;
        iArr[i5 + 3] = i4;
        this.b = i6;
    }

    public void l(int i, int i2) {
        if (i < i2) {
            int i3 = i - 3;
            for (int i4 = i; i4 < i2; i4 += 3) {
                int[] iArr = (int[]) this.c;
                int i5 = iArr[i4];
                int i6 = iArr[i2];
                if (i5 < i6 || (i5 == i6 && iArr[i4 + 1] <= iArr[i2 + 1])) {
                    i3 += 3;
                    p(i3, i4);
                }
            }
            p(i3 + 3, i2);
            l(i, i3);
            l(i3 + 6, i2);
        }
    }

    public void m() {
        j50 j50Var = j50.c;
        char[] cArr = (char[]) this.c;
        j50Var.getClass();
        cArr.getClass();
        synchronized (j50Var) {
            int i = j50Var.b;
            if (cArr.length + i < yp.a) {
                j50Var.b = i + cArr.length;
                j50Var.a.addLast(cArr);
            }
        }
    }

    public void n(long j) {
        int i = this.b;
        int i2 = 0;
        while (i2 < i) {
            if (j == ((long[]) this.c)[i2]) {
                int i3 = this.b - 1;
                while (i2 < i3) {
                    long[] jArr = (long[]) this.c;
                    int i4 = i2 + 1;
                    jArr[i2] = jArr[i4];
                    i2 = i4;
                }
                this.b--;
                return;
            }
            i2++;
        }
    }

    public void o(int i) {
        int i2 = this.b;
        if (i < i2) {
            int i3 = i2 - 1;
            while (i < i3) {
                long[] jArr = (long[]) this.c;
                int i4 = i + 1;
                jArr[i] = jArr[i4];
                i = i4;
            }
            this.b--;
        }
    }

    public void p(int i, int i2) {
        int[] iArr = (int[]) this.c;
        int i3 = iArr[i];
        iArr[i] = iArr[i2];
        iArr[i2] = i3;
        int i4 = i + 1;
        int i5 = i2 + 1;
        int i6 = iArr[i4];
        iArr[i4] = iArr[i5];
        iArr[i5] = i6;
        int i7 = i + 2;
        int i8 = i2 + 2;
        int i9 = iArr[i7];
        iArr[i7] = iArr[i8];
        iArr[i8] = i9;
    }

    public void q(String str) {
        str.getClass();
        int length = str.length();
        if (length == 0) {
            return;
        }
        f(this.b, length);
        str.getChars(0, str.length(), (char[]) this.c, this.b);
        this.b += length;
    }

    public String toString() {
        switch (this.a) {
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new String((char[]) this.c, 0, this.b);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ v90(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public v90(int i, List list) {
        this.a = (byte) 4;
        this.b = i;
        this.c = list;
    }

    public v90() {
        this.a = (byte) 6;
        this.c = new long[2];
    }
}
