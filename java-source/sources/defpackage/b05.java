package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class b05 {
    public final p12 a;
    public final jk4 b;

    public b05(p12 p12Var, jk4 jk4Var) {
        jk4Var.getClass();
        this.a = p12Var;
        this.b = jk4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b05)) {
            return false;
        }
        b05 b05Var = (b05) obj;
        return this.a.equals(b05Var.a) && x92.j(this.b, b05Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TodayTile(tile=" + this.a + ", span=" + this.b + ")";
    }
}
