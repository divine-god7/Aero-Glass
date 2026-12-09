package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class j52 {
    public static final j52 g = new j52(false, 0, true, 1, 1, du2.q);
    public final boolean a;
    public final int b;
    public final boolean c;
    public final int d;
    public final int e;
    public final du2 f;

    public j52(boolean z, int i, boolean z2, int i2, int i3, du2 du2Var) {
        this.a = z;
        this.b = i;
        this.c = z2;
        this.d = i2;
        this.e = i3;
        this.f = du2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j52)) {
            return false;
        }
        j52 j52Var = (j52) obj;
        return this.a == j52Var.a && this.b == j52Var.b && this.c == j52Var.c && this.d == j52Var.d && this.e == j52Var.e && x92.j(this.f, j52Var.f);
    }

    public final int hashCode() {
        return this.f.o.hashCode() + ru3.c(this.e, ru3.c(this.d, yk2.c(ru3.c(this.b, Boolean.hashCode(this.a) * 31, 31), 31, this.c), 31), 961);
    }

    public final String toString() {
        return "ImeOptions(singleLine=" + this.a + ", capitalization=" + nd2.a(this.b) + ", autoCorrect=" + this.c + ", keyboardType=" + d7.M(this.d) + ", imeAction=" + h52.a(this.e) + ", platformImeOptions=null, hintLocales=" + this.f + ")";
    }
}
