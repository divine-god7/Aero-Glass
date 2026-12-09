package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class fr3 {
    public final p40 a;
    public final jk4 b;

    public fr3(p40 p40Var, jk4 jk4Var) {
        jk4Var.getClass();
        this.a = p40Var;
        this.b = jk4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fr3)) {
            return false;
        }
        fr3 fr3Var = (fr3) obj;
        return this.a.equals(fr3Var.a) && x92.j(this.b, fr3Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Placement(cell=" + this.a + ", span=" + this.b + ")";
    }
}
