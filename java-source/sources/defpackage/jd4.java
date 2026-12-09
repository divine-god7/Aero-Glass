package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jd4 implements g21 {
    public final rg a;
    public final int b;

    public jd4(int i, String str) {
        this.a = new rg(str);
        this.b = i;
    }

    @Override // defpackage.g21
    public final void a(j21 j21Var) {
        String str = this.a.p;
        int i = j21Var.d;
        if (i != -1) {
            j21Var.d(i, j21Var.e, str);
            if (str.length() > 0) {
                j21Var.e(i, str.length() + i);
            }
        } else {
            int i2 = j21Var.b;
            j21Var.d(i2, j21Var.c, str);
            if (str.length() > 0) {
                j21Var.e(i2, str.length() + i2);
            }
        }
        int i3 = j21Var.b;
        int i4 = j21Var.c;
        int i5 = i3 == i4 ? i4 : -1;
        int i6 = this.b;
        int y = b33.y(i6 > 0 ? (i5 + i6) - 1 : (i5 + i6) - str.length(), 0, j21Var.a.e());
        j21Var.f(y, y);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jd4)) {
            return false;
        }
        jd4 jd4Var = (jd4) obj;
        return x92.j(this.a.p, jd4Var.a.p) && this.b == jd4Var.b;
    }

    public final int hashCode() {
        return (this.a.p.hashCode() * 31) + this.b;
    }

    public final String toString() {
        return "SetComposingTextCommand(text='" + this.a.p + "', newCursorPosition=" + this.b + ")";
    }
}
