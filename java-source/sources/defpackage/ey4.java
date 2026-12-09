package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ey4 {
    public final p12 a;
    public final vy3 b;
    public final s52 c;
    public final boolean d;

    public ey4(p12 p12Var, vy3 vy3Var, s52 s52Var, boolean z) {
        s52Var.getClass();
        this.a = p12Var;
        this.b = vy3Var;
        this.c = s52Var;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ey4)) {
            return false;
        }
        ey4 ey4Var = (ey4) obj;
        return this.a.equals(ey4Var.a) && this.b.equals(ey4Var.b) && x92.j(this.c, ey4Var.c) && this.d == ey4Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TileMenu(tile=" + this.a + ", anchor=" + this.b + ", shortcuts=" + this.c + ", reconfigurable=" + this.d + ")";
    }
}
