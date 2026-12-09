package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class a01 {
    public final p12 a;
    public final q22 b;
    public final Long c;
    public final s52 d;
    public final Long e;

    public a01(p12 p12Var, q22 q22Var, Long l, s52 s52Var) {
        o22 o22Var = q22Var instanceof o22 ? (o22) q22Var : null;
        Long valueOf = o22Var != null ? Long.valueOf(o22Var.a) : null;
        q22Var.getClass();
        s52Var.getClass();
        this.a = p12Var;
        this.b = q22Var;
        this.c = l;
        this.d = s52Var;
        this.e = valueOf;
    }

    public final s52 a() {
        return this.d;
    }

    public final q22 b() {
        return this.b;
    }

    public final Long c() {
        return this.c;
    }

    public final Long d() {
        return this.e;
    }

    public final p12 e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a01)) {
            return false;
        }
        a01 a01Var = (a01) obj;
        return this.a.equals(a01Var.a) && x92.j(this.b, a01Var.b) && x92.j(this.c, a01Var.c) && x92.j(this.d, a01Var.d) && x92.j(this.e, a01Var.e);
    }

    public final int hashCode() {
        int hashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        Long l = this.c;
        int hashCode2 = (this.d.hashCode() + ((hashCode + (l == null ? 0 : l.hashCode())) * 31)) * 31;
        Long l2 = this.e;
        return hashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        return "DragView(tile=" + this.a + ", hover=" + this.b + ", joining=" + this.c + ", actions=" + this.d + ", over=" + this.e + ")";
    }
}
