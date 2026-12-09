package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ad5 implements bd5 {
    public final String a;
    public final s52 b;

    public ad5(String str, s52 s52Var) {
        str.getClass();
        s52Var.getClass();
        this.a = str;
        this.b = s52Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ad5)) {
            return false;
        }
        ad5 ad5Var = (ad5) obj;
        return x92.j(this.a, ad5Var.a) && x92.j(this.b, ad5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ready(query=" + this.a + ", groups=" + this.b + ")";
    }
}
