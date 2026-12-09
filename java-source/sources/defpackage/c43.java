package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class c43 {
    public final String a;
    public final zf1 b;
    public final d52 c;
    public final boolean d;
    public final bg1 e;
    public final zf1 f;

    public c43(String str, zf1 zf1Var, d52 d52Var, bg1 bg1Var, zf1 zf1Var2, int i) {
        zf1Var = (i & 2) != 0 ? null : zf1Var;
        d52Var = (i & 4) != 0 ? null : d52Var;
        boolean z = (i & 8) == 0;
        bg1Var = (i & 16) != 0 ? null : bg1Var;
        str.getClass();
        zf1Var2.getClass();
        this.a = str;
        this.b = zf1Var;
        this.c = d52Var;
        this.d = z;
        this.e = bg1Var;
        this.f = zf1Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c43)) {
            return false;
        }
        c43 c43Var = (c43) obj;
        return x92.j(this.a, c43Var.a) && x92.j(this.b, c43Var.b) && x92.j(this.c, c43Var.c) && this.d == c43Var.d && x92.j(this.e, c43Var.e) && x92.j(this.f, c43Var.f);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        zf1 zf1Var = this.b;
        int hashCode2 = (hashCode + (zf1Var == null ? 0 : zf1Var.hashCode())) * 31;
        d52 d52Var = this.c;
        int c = yk2.c((hashCode2 + (d52Var == null ? 0 : d52Var.hashCode())) * 31, 31, this.d);
        bg1 bg1Var = this.e;
        return this.f.hashCode() + ((c + (bg1Var != null ? bg1Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "MenuEntry(label=" + this.a + ", onLongClick=" + this.b + ", icon=" + this.c + ", destructive=" + this.d + ", onClickFrom=" + this.e + ", onClick=" + this.f + ")";
    }
}
