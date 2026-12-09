package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qv4 {
    public final pv4 a;
    public final r63 b;
    public final long c;
    public final float d;
    public final float e;
    public final ArrayList f;

    public qv4(pv4 pv4Var, r63 r63Var, long j) {
        float lineBaseline;
        this.a = pv4Var;
        this.b = r63Var;
        this.c = j;
        ArrayList arrayList = r63Var.h;
        float f = 0.0f;
        if (arrayList.isEmpty()) {
            lineBaseline = 0.0f;
        } else {
            ov4 ov4Var = ((hm3) arrayList.get(0)).a.d;
            lineBaseline = ov4Var.h + ((ov4Var.g + (-1) != 0 || ov4Var.l == null) ? ov4Var.f.getLineBaseline(0) : ov4Var.h(0) - r0.ascent) + 0.0f;
        }
        this.d = lineBaseline;
        ArrayList arrayList2 = r63Var.h;
        if (!arrayList2.isEmpty()) {
            hm3 hm3Var = (hm3) v70.C0(arrayList2);
            ov4 ov4Var2 = hm3Var.a.d;
            int i = ov4Var2.g - 1;
            f = ov4Var2.h + (ov4Var2.l != null ? ov4Var2.h(i) - r1.ascent : ov4Var2.f.getLineBaseline(i)) + 0.0f + hm3Var.f;
        }
        this.e = f;
        this.f = r63Var.g;
    }

    public final u14 a(int i) {
        r63 r63Var = this.b;
        r63Var.l(i);
        int length = ((rg) r63Var.a.b).p.length();
        ArrayList arrayList = r63Var.h;
        hm3 hm3Var = (hm3) arrayList.get(i == length ? w70.G(arrayList) : ec.a(i, arrayList));
        return hm3Var.a.d.f.isRtlCharAt(hm3Var.d(i)) ? u14.p : u14.o;
    }

    public final vy3 b(int i) {
        float j;
        float j2;
        float i2;
        float i3;
        r63 r63Var = this.b;
        r63Var.k(i);
        ArrayList arrayList = r63Var.h;
        hm3 hm3Var = (hm3) arrayList.get(ec.a(i, arrayList));
        ca caVar = hm3Var.a;
        int d = hm3Var.d(i);
        CharSequence charSequence = caVar.e;
        if (d < 0 || d >= charSequence.length()) {
            i72.a("offset(" + d + ") is out of bounds [0," + charSequence.length() + ")");
        }
        ov4 ov4Var = caVar.d;
        int f = ov4Var.f(d);
        float h = ov4Var.h(f);
        float d2 = ov4Var.d(f);
        Layout layout = ov4Var.f;
        boolean z = layout.getParagraphDirection(f) == 1;
        boolean isRtlCharAt = layout.isRtlCharAt(d);
        if (!z || isRtlCharAt) {
            if (z && isRtlCharAt) {
                i2 = ov4Var.j(d, false);
                i3 = ov4Var.j(d + 1, true);
            } else if (isRtlCharAt) {
                i2 = ov4Var.i(d, false);
                i3 = ov4Var.i(d + 1, true);
            } else {
                j = ov4Var.j(d, false);
                j2 = ov4Var.j(d + 1, true);
            }
            float f2 = i2;
            j = i3;
            j2 = f2;
        } else {
            j = ov4Var.i(d, false);
            j2 = ov4Var.i(d + 1, true);
        }
        RectF rectF = new RectF(j, h, j2, d2);
        return hm3Var.a(new vy3(rectF.left, rectF.top + 0.0f, rectF.right, rectF.bottom + 0.0f));
    }

    public final vy3 c(int i) {
        r63 r63Var = this.b;
        r63Var.l(i);
        int length = ((rg) r63Var.a.b).p.length();
        ArrayList arrayList = r63Var.h;
        hm3 hm3Var = (hm3) arrayList.get(i == length ? w70.G(arrayList) : ec.a(i, arrayList));
        ca caVar = hm3Var.a;
        int d = hm3Var.d(i);
        CharSequence charSequence = caVar.e;
        ov4 ov4Var = caVar.d;
        if (d < 0 || d > charSequence.length()) {
            i72.a("offset(" + d + ") is out of bounds [0," + charSequence.length() + "]");
        }
        float i2 = ov4Var.i(d, false);
        int f = ov4Var.f(d);
        return hm3Var.a(new vy3(i2, ov4Var.h(f) + 0.0f, i2, ov4Var.d(f) + 0.0f));
    }

    public final boolean d() {
        long j = this.c;
        float f = (int) (j >> 32);
        r63 r63Var = this.b;
        return f < r63Var.d || r63Var.c || ((float) ((int) (j & 4294967295L))) < r63Var.e;
    }

    public final pv4 e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qv4)) {
            return false;
        }
        qv4 qv4Var = (qv4) obj;
        return x92.j(this.a, qv4Var.a) && x92.j(this.b, qv4Var.b) && b92.a(this.c, qv4Var.c) && this.d == qv4Var.d && this.e == qv4Var.e && x92.j(this.f, qv4Var.f);
    }

    public final float f(int i) {
        r63 r63Var = this.b;
        r63Var.m(i);
        ArrayList arrayList = r63Var.h;
        hm3 hm3Var = (hm3) arrayList.get(ec.b(i, arrayList));
        ca caVar = hm3Var.a;
        int i2 = i - hm3Var.d;
        ov4 ov4Var = caVar.d;
        return ov4Var.f.getLineLeft(i2) + (i2 == ov4Var.g + (-1) ? ov4Var.j : 0.0f);
    }

    public final float g(int i) {
        r63 r63Var = this.b;
        r63Var.m(i);
        ArrayList arrayList = r63Var.h;
        hm3 hm3Var = (hm3) arrayList.get(ec.b(i, arrayList));
        ca caVar = hm3Var.a;
        int i2 = i - hm3Var.d;
        ov4 ov4Var = caVar.d;
        return ov4Var.f.getLineRight(i2) + (i2 == ov4Var.g + (-1) ? ov4Var.k : 0.0f);
    }

    public final int h(int i) {
        r63 r63Var = this.b;
        r63Var.m(i);
        ArrayList arrayList = r63Var.h;
        hm3 hm3Var = (hm3) arrayList.get(ec.b(i, arrayList));
        ca caVar = hm3Var.a;
        return caVar.d.f.getLineStart(i - hm3Var.d) + hm3Var.b;
    }

    public final int hashCode() {
        return this.f.hashCode() + ge.c(this.e, ge.c(this.d, yk2.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31), 31);
    }

    public final u14 i(int i) {
        r63 r63Var = this.b;
        r63Var.l(i);
        int length = ((rg) r63Var.a.b).p.length();
        ArrayList arrayList = r63Var.h;
        hm3 hm3Var = (hm3) arrayList.get(i == length ? w70.G(arrayList) : ec.a(i, arrayList));
        ca caVar = hm3Var.a;
        int d = hm3Var.d(i);
        ov4 ov4Var = caVar.d;
        return ov4Var.f.getParagraphDirection(ov4Var.f(d)) == 1 ? u14.o : u14.p;
    }

    public final ha j(int i, int i2) {
        r63 r63Var = this.b;
        sk2 sk2Var = r63Var.a;
        if (i < 0 || i > i2 || i2 > ((rg) sk2Var.b).p.length()) {
            int length = ((rg) sk2Var.b).p.length();
            StringBuilder s = ru3.s("Start(", i, ") or End(", i2, ") is out of range [0..");
            s.append(length);
            s.append("), or start > end!");
            i72.a(s.toString());
        }
        if (i == i2) {
            return ka.a();
        }
        ha a = ka.a();
        ec.d(r63Var.h, im4.a(i, i2), new bu0(a, i, i2));
        return a;
    }

    public final long k(int i) {
        int o;
        int i2;
        int l;
        r63 r63Var = this.b;
        r63Var.l(i);
        int length = ((rg) r63Var.a.b).p.length();
        ArrayList arrayList = r63Var.h;
        hm3 hm3Var = (hm3) arrayList.get(i == length ? w70.G(arrayList) : ec.a(i, arrayList));
        ca caVar = hm3Var.a;
        int d = hm3Var.d(i);
        uh k = caVar.d.k();
        if (k.k(k.o(d))) {
            k.c(d);
            o = d;
            while (o != -1 && (!k.k(o) || k.g(o))) {
                o = k.o(o);
            }
        } else {
            k.c(d);
            o = k.j(d) ? (!k.h(d) || k.f(d)) ? k.o(d) : d : k.f(d) ? k.o(d) : -1;
        }
        if (o == -1) {
            o = d;
        }
        if (k.g(k.l(d))) {
            k.c(d);
            i2 = d;
            while (i2 != -1 && (k.k(i2) || !k.g(i2))) {
                i2 = k.l(i2);
            }
        } else {
            k.c(d);
            if (k.f(d)) {
                if (!k.h(d) || k.j(d)) {
                    l = k.l(d);
                    i2 = l;
                } else {
                    i2 = d;
                }
            } else if (k.j(d)) {
                l = k.l(d);
                i2 = l;
            } else {
                i2 = -1;
            }
        }
        if (i2 != -1) {
            d = i2;
        }
        return hm3Var.b(false, im4.a(o, d));
    }

    public final boolean l(int i) {
        r63 r63Var = this.b;
        r63Var.m(i);
        ArrayList arrayList = r63Var.h;
        hm3 hm3Var = (hm3) arrayList.get(ec.b(i, arrayList));
        ca caVar = hm3Var.a;
        int i2 = i - hm3Var.d;
        Layout layout = caVar.d.f;
        ThreadLocal threadLocal = sv4.a;
        return layout.getEllipsisCount(i2) > 0;
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.a + ", multiParagraph=" + this.b + ", size=" + b92.b(this.c) + ", firstBaseline=" + this.d + ", lastBaseline=" + this.e + ", placeholderRects=" + this.f + ")";
    }

    public /* synthetic */ qv4(pv4 pv4Var, r63 r63Var, long j, int i) {
        this(pv4Var, r63Var, j);
    }
}
