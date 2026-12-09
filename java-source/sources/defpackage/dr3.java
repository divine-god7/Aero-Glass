package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class dr3 {
    public final p12 a;
    public final fr3 b;

    public dr3(p12 p12Var, fr3 fr3Var) {
        this.a = p12Var;
        this.b = fr3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dr3)) {
            return false;
        }
        dr3 dr3Var = (dr3) obj;
        return this.a.equals(dr3Var.a) && this.b.equals(dr3Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PlacedTile(tile=" + this.a + ", placement=" + this.b + ")";
    }
}
