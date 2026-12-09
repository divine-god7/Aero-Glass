package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class n12 implements o12 {
    public final int a;
    public final p40 b;

    public n12(int i, p40 p40Var) {
        this.a = i;
        this.b = p40Var;
    }

    public final p40 a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n12)) {
            return false;
        }
        n12 n12Var = (n12) obj;
        return this.a == n12Var.a && x92.j(this.b, n12Var.b);
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.a) * 31;
        p40 p40Var = this.b;
        return hashCode + (p40Var == null ? 0 : p40Var.hashCode());
    }

    public final String toString() {
        return "Page(page=" + this.a + ", cell=" + this.b + ")";
    }
}
