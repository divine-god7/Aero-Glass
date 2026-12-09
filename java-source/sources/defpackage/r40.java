package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class r40 {
    public final float a;
    public final float b;

    public r40(float f, float f2) {
        this.a = f;
        this.b = f2;
        if (f <= 0.0f || f2 <= 0.0f) {
            k64.a(ru3.m("A cell has a size: ", f, " × ", f2, " dp"));
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r40)) {
            return false;
        }
        r40 r40Var = (r40) obj;
        return Float.compare(this.a, r40Var.a) == 0 && Float.compare(this.b, r40Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return ru3.m("CellSize(width=", this.a, ", height=", this.b, ")");
    }
}
