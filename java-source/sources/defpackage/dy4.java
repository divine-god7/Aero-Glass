package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class dy4 {
    public static final dy4 c = new dy4(false, new cb4((byte) 9));
    public final boolean a;
    public final pg1 b;

    public dy4(boolean z, pg1 pg1Var) {
        pg1Var.getClass();
        this.a = z;
        this.b = pg1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dy4)) {
            return false;
        }
        dy4 dy4Var = (dy4) obj;
        return this.a == dy4Var.a && x92.j(this.b, dy4Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + yk2.c(Boolean.hashCode(this.a) * 31, 31, false);
    }

    public final String toString() {
        return "TileEditing(editing=" + this.a + ", wiggle=false, onRemove=" + this.b + ")";
    }
}
