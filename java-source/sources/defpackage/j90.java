package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class j90 implements g53 {
    public final g53 a;
    public final g53 b;

    public j90(g53 g53Var, g53 g53Var2) {
        this.a = g53Var;
        this.b = g53Var2;
    }

    @Override // defpackage.g53
    public final Object a(pg1 pg1Var, Object obj) {
        return this.b.a(pg1Var, this.a.a(pg1Var, obj));
    }

    @Override // defpackage.g53
    public final boolean b(bg1 bg1Var) {
        return this.a.b(bg1Var) && this.b.b(bg1Var);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j90)) {
            return false;
        }
        j90 j90Var = (j90) obj;
        return this.a.equals(j90Var.a) && x92.j(this.b, j90Var.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = (StringBuilder) a(new ce((byte) 8), new StringBuilder("["));
        sb.append("]");
        return sb.toString();
    }
}
