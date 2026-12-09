package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class j21 {
    public final uh a;
    public int b;
    public int c;
    public int d;
    public int e;

    public j21(rg rgVar, long j) {
        String str = rgVar.p;
        uh uhVar = new uh();
        uhVar.d = str;
        uhVar.b = -1;
        uhVar.c = -1;
        this.a = uhVar;
        this.b = aw4.f(j);
        this.c = aw4.e(j);
        this.d = -1;
        this.e = -1;
        int f = aw4.f(j);
        int e = aw4.e(j);
        if (f < 0 || f > str.length()) {
            kp.m(ru3.i(f, str.length(), "start (", ") offset is outside of text region "));
            throw null;
        }
        if (e < 0 || e > str.length()) {
            kp.m(ru3.i(e, str.length(), "end (", ") offset is outside of text region "));
            throw null;
        }
        if (f <= e) {
            return;
        }
        kp.q(ru3.i(f, e, "Do not set reversed range: ", " > "));
        throw null;
    }

    public final void a(int i, int i2) {
        long a = im4.a(i, i2);
        this.a.p(i, i2, "");
        long a2 = bv6.a(im4.a(this.b, this.c), a);
        h(aw4.f(a2));
        g(aw4.e(a2));
        int i3 = this.d;
        if (i3 != -1) {
            long a3 = bv6.a(im4.a(i3, this.e), a);
            if (aw4.c(a3)) {
                this.d = -1;
                this.e = -1;
            } else {
                this.d = aw4.f(a3);
                this.e = aw4.e(a3);
            }
        }
    }

    public final char b(int i) {
        uh uhVar = this.a;
        eh1 eh1Var = (eh1) uhVar.e;
        if (eh1Var == null) {
            return ((String) uhVar.d).charAt(i);
        }
        if (i < uhVar.b) {
            return ((String) uhVar.d).charAt(i);
        }
        int b = eh1Var.b - eh1Var.b();
        int i2 = uhVar.b;
        if (i >= b + i2) {
            return ((String) uhVar.d).charAt(i - ((b - uhVar.c) + i2));
        }
        int i3 = i - i2;
        int i4 = eh1Var.c;
        char[] cArr = (char[]) eh1Var.e;
        return i3 < i4 ? cArr[i3] : cArr[(i3 - i4) + eh1Var.d];
    }

    public final aw4 c() {
        int i = this.d;
        if (i != -1) {
            return new aw4(im4.a(i, this.e));
        }
        return null;
    }

    public final void d(int i, int i2, String str) {
        uh uhVar = this.a;
        if (i < 0 || i > uhVar.e()) {
            kp.m(ru3.i(i, uhVar.e(), "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > uhVar.e()) {
            kp.m(ru3.i(i2, uhVar.e(), "end (", ") offset is outside of text region "));
            return;
        }
        if (i > i2) {
            kp.q(ru3.i(i, i2, "Do not set reversed range: ", " > "));
            return;
        }
        uhVar.p(i, i2, str);
        h(str.length() + i);
        g(str.length() + i);
        this.d = -1;
        this.e = -1;
    }

    public final void e(int i, int i2) {
        uh uhVar = this.a;
        if (i < 0 || i > uhVar.e()) {
            kp.m(ru3.i(i, uhVar.e(), "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > uhVar.e()) {
            kp.m(ru3.i(i2, uhVar.e(), "end (", ") offset is outside of text region "));
        } else if (i >= i2) {
            kp.q(ru3.i(i, i2, "Do not set reversed or empty range: ", " > "));
        } else {
            this.d = i;
            this.e = i2;
        }
    }

    public final void f(int i, int i2) {
        uh uhVar = this.a;
        if (i < 0 || i > uhVar.e()) {
            kp.m(ru3.i(i, uhVar.e(), "start (", ") offset is outside of text region "));
            return;
        }
        if (i2 < 0 || i2 > uhVar.e()) {
            kp.m(ru3.i(i2, uhVar.e(), "end (", ") offset is outside of text region "));
        } else if (i > i2) {
            kp.q(ru3.i(i, i2, "Do not set reversed range: ", " > "));
        } else {
            h(i);
            g(i2);
        }
    }

    public final void g(int i) {
        if (!(i >= 0)) {
            i72.a("Cannot set selectionEnd to a negative value: " + i);
        }
        this.c = i;
    }

    public final void h(int i) {
        if (!(i >= 0)) {
            i72.a("Cannot set selectionStart to a negative value: " + i);
        }
        this.b = i;
    }

    public final String toString() {
        return this.a.toString();
    }
}
