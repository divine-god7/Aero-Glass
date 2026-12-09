package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gw4 {
    public final String a;
    public String b;
    public boolean c = false;
    public km3 d = null;

    public gw4(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final km3 a() {
        return this.d;
    }

    public final String b() {
        return this.b;
    }

    public final boolean c() {
        return this.c;
    }

    public final void d(km3 km3Var) {
        this.d = km3Var;
    }

    public final void e(boolean z) {
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gw4)) {
            return false;
        }
        gw4 gw4Var = (gw4) obj;
        return x92.j(this.a, gw4Var.a) && x92.j(this.b, gw4Var.b) && this.c == gw4Var.c && x92.j(this.d, gw4Var.d);
    }

    public final void f(String str) {
        this.b = str;
    }

    public final int hashCode() {
        int c = yk2.c(nt4.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        km3 km3Var = this.d;
        return c + (km3Var == null ? 0 : km3Var.hashCode());
    }

    public final String toString() {
        return "TextSubstitution(layoutCache=" + this.d + ", isShowingSubstitution=" + this.c + ")";
    }
}
