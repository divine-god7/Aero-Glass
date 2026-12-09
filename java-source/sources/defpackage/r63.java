package defpackage;

import android.text.Layout;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class r63 {
    public final sk2 a;
    public final int b;
    public final boolean c;
    public final float d;
    public final float e;
    public final int f;
    public final ArrayList g;
    public final ArrayList h;

    public r63(sk2 sk2Var, long j, int i, int i2) {
        int i3;
        boolean z;
        int i4;
        int g;
        int i5;
        this.a = sk2Var;
        this.b = i;
        if (od0.j(j) != 0 || od0.i(j) != 0) {
            i72.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) sk2Var.a;
        int size = arrayList2.size();
        float f = 0.0f;
        int i6 = 0;
        int i7 = 0;
        while (i6 < size) {
            im3 im3Var = (im3) arrayList2.get(i6);
            ga gaVar = im3Var.a;
            int h = od0.h(j);
            if (od0.c(j)) {
                i4 = i6;
                g = od0.g(j) - ((int) Math.ceil(f));
                if (g < 0) {
                    g = 0;
                }
            } else {
                i4 = i6;
                g = od0.g(j);
            }
            i3 = 0;
            ca caVar = new ca(gaVar, this.b - i7, i2, pd0.b(0, h, 0, g, 5));
            float f2 = caVar.f + f;
            ov4 ov4Var = caVar.d;
            int i8 = i7 + ov4Var.g;
            arrayList.add(new hm3(caVar, im3Var.b, im3Var.c, i7, i8, f, f2));
            if (!ov4Var.d) {
                if (i8 == this.b) {
                    i5 = i4;
                    if (i5 != w70.G((ArrayList) this.a.a)) {
                    }
                } else {
                    i5 = i4;
                }
                i6 = i5 + 1;
                i7 = i8;
                f = f2;
            }
            z = true;
            i7 = i8;
            f = f2;
            break;
        }
        i3 = 0;
        z = false;
        this.e = f;
        this.f = i7;
        this.c = z;
        this.h = arrayList;
        this.d = od0.h(j);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i9 = i3; i9 < size2; i9++) {
            hm3 hm3Var = (hm3) arrayList.get(i9);
            List list = hm3Var.a.g;
            ArrayList arrayList4 = new ArrayList(list.size());
            int size3 = list.size();
            for (int i10 = i3; i10 < size3; i10++) {
                vy3 vy3Var = (vy3) list.get(i10);
                arrayList4.add(vy3Var != null ? hm3Var.a(vy3Var) : null);
            }
            a80.k0(arrayList3, arrayList4);
        }
        if (arrayList3.size() < ((List) this.a.c).size()) {
            int size4 = ((List) this.a.c).size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i11 = i3; i11 < size4; i11++) {
                arrayList5.add(null);
            }
            arrayList3 = v70.F0(arrayList3, arrayList5);
        }
        this.g = arrayList3;
    }

    public static void j(r63 r63Var, b40 b40Var, w00 w00Var, float f, mf4 mf4Var, yt4 yt4Var, ux5 ux5Var) {
        r63Var.getClass();
        zl6.c(r63Var, b40Var, w00Var, f, mf4Var, yt4Var, ux5Var);
    }

    public final void a(long j, float[] fArr) {
        k(aw4.f(j));
        l(aw4.e(j));
        cz3 cz3Var = new cz3();
        cz3Var.o = 0;
        ec.d(this.h, j, new zy(j, fArr, cz3Var, new bz3(), (byte) 3));
    }

    public final float b(int i) {
        m(i);
        ArrayList arrayList = this.h;
        hm3 hm3Var = (hm3) arrayList.get(ec.b(i, arrayList));
        ca caVar = hm3Var.a;
        return caVar.d.d(i - hm3Var.d) + hm3Var.f;
    }

    public final int c(int i, boolean z) {
        int e;
        m(i);
        ArrayList arrayList = this.h;
        hm3 hm3Var = (hm3) arrayList.get(ec.b(i, arrayList));
        ca caVar = hm3Var.a;
        int i2 = i - hm3Var.d;
        ov4 ov4Var = caVar.d;
        if (z) {
            Layout layout = ov4Var.f;
            ThreadLocal threadLocal = sv4.a;
            if (layout.getEllipsisCount(i2) <= 0 || ov4Var.b != TextUtils.TruncateAt.END) {
                sk2 c = ov4Var.c();
                Layout layout2 = (Layout) c.b;
                e = c.i(layout2.getLineEnd(i2), layout2.getLineStart(i2));
            } else {
                e = layout.getEllipsisStart(i2) + layout.getLineStart(i2);
            }
        } else {
            e = ov4Var.e(i2);
        }
        return e + hm3Var.b;
    }

    public final int d(int i) {
        int length = ((rg) this.a.b).p.length();
        ArrayList arrayList = this.h;
        hm3 hm3Var = (hm3) arrayList.get(i >= length ? w70.G(arrayList) : i < 0 ? 0 : ec.a(i, arrayList));
        return hm3Var.a.d.f(hm3Var.d(i)) + hm3Var.d;
    }

    public final int e(float f) {
        int lineForVertical;
        ArrayList arrayList = this.h;
        hm3 hm3Var = (hm3) arrayList.get(ec.c(arrayList, f));
        int i = hm3Var.c - hm3Var.b;
        int i2 = hm3Var.d;
        if (i == 0) {
            return i2;
        }
        ca caVar = hm3Var.a;
        float f2 = f - hm3Var.f;
        ov4 ov4Var = caVar.d;
        int i3 = (int) (f2 - 0.0f);
        int i4 = ov4Var.g;
        if (i4 <= 0) {
            lineForVertical = 0;
        } else {
            lineForVertical = ov4Var.f.getLineForVertical(i3 - ov4Var.h);
            int i5 = i4 - 1;
            if (lineForVertical > i5) {
                lineForVertical = i5;
            }
        }
        return lineForVertical + i2;
    }

    public final float f(int i) {
        m(i);
        ArrayList arrayList = this.h;
        hm3 hm3Var = (hm3) arrayList.get(ec.b(i, arrayList));
        ca caVar = hm3Var.a;
        return caVar.d.h(i - hm3Var.d) + hm3Var.f;
    }

    public final int g(long j) {
        int offsetForHorizontal;
        int i = (int) (j & 4294967295L);
        float intBitsToFloat = Float.intBitsToFloat(i);
        ArrayList arrayList = this.h;
        hm3 hm3Var = (hm3) arrayList.get(ec.c(arrayList, intBitsToFloat));
        int i2 = hm3Var.c;
        int i3 = hm3Var.b;
        if (i2 - i3 == 0) {
            return i3;
        }
        ca caVar = hm3Var.a;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat3 = Float.intBitsToFloat(i) - hm3Var.f;
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) << 32) | (Float.floatToRawIntBits(intBitsToFloat3) & 4294967295L);
        ov4 ov4Var = caVar.d;
        int intBitsToFloat4 = (int) (Float.intBitsToFloat((int) (4294967295L & floatToRawIntBits)) - 0.0f);
        Layout layout = ov4Var.f;
        int lineForVertical = layout.getLineForVertical(intBitsToFloat4 - ov4Var.h);
        if (lineForVertical >= ov4Var.g) {
            offsetForHorizontal = layout.getText().length();
        } else {
            offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, (ov4Var.b(lineForVertical) * (-1.0f)) + Float.intBitsToFloat((int) (floatToRawIntBits >> 32)));
        }
        return offsetForHorizontal + i3;
    }

    public final long h(vy3 vy3Var, int i, g24 g24Var) {
        long j;
        long j2;
        float f = vy3Var.b;
        ArrayList arrayList = this.h;
        int c = ec.c(arrayList, f);
        float f2 = ((hm3) arrayList.get(c)).g;
        float f3 = vy3Var.d;
        if (f2 >= f3 || c == w70.G(arrayList)) {
            hm3 hm3Var = (hm3) arrayList.get(c);
            return hm3Var.b(true, hm3Var.a.b(hm3Var.c(vy3Var), i, g24Var));
        }
        int c2 = ec.c(arrayList, f3);
        long j3 = aw4.b;
        while (true) {
            j = aw4.b;
            if (!aw4.b(j3, j) || c > c2) {
                break;
            }
            hm3 hm3Var2 = (hm3) arrayList.get(c);
            j3 = hm3Var2.b(true, hm3Var2.a.b(hm3Var2.c(vy3Var), i, g24Var));
            c++;
        }
        if (aw4.b(j3, j)) {
            return j;
        }
        while (true) {
            j2 = aw4.b;
            if (!aw4.b(j, j2) || c > c2) {
                break;
            }
            hm3 hm3Var3 = (hm3) arrayList.get(c2);
            j = hm3Var3.b(true, hm3Var3.a.b(hm3Var3.c(vy3Var), i, g24Var));
            c2--;
        }
        return aw4.b(j, j2) ? j3 : im4.a((int) (j3 >> 32), (int) (4294967295L & j));
    }

    public final void i(b40 b40Var, long j, mf4 mf4Var, yt4 yt4Var, ux5 ux5Var) {
        b40Var.o();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            hm3 hm3Var = (hm3) arrayList.get(i);
            hm3Var.a.e(b40Var, j, mf4Var, yt4Var, ux5Var);
            b40Var.h(0.0f, hm3Var.a.f);
        }
        b40Var.l();
    }

    public final void k(int i) {
        boolean z = false;
        sk2 sk2Var = this.a;
        if (i >= 0 && i < ((rg) sk2Var.b).p.length()) {
            z = true;
        }
        if (z) {
            return;
        }
        i72.a("offset(" + i + ") is out of bounds [0, " + ((rg) sk2Var.b).p.length() + ")");
    }

    public final void l(int i) {
        boolean z = false;
        sk2 sk2Var = this.a;
        if (i >= 0 && i <= ((rg) sk2Var.b).p.length()) {
            z = true;
        }
        if (z) {
            return;
        }
        i72.a("offset(" + i + ") is out of bounds [0, " + ((rg) sk2Var.b).p.length() + "]");
    }

    public final void m(int i) {
        boolean z = false;
        int i2 = this.f;
        if (i >= 0 && i < i2) {
            z = true;
        }
        if (z) {
            return;
        }
        i72.a("lineIndex(" + i + ") is out of bounds [0, " + i2 + ")");
    }

    public /* synthetic */ r63(sk2 sk2Var, long j, int i, int i2, int i3) {
        this(sk2Var, j, i, i2);
    }
}
