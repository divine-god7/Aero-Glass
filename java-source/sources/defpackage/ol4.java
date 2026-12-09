package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ol4 {
    public final bk a;
    public final vy3 b;
    public final s52 c;

    public ol4(bk bkVar, vy3 vy3Var, s52 s52Var) {
        s52Var.getClass();
        this.a = bkVar;
        this.b = vy3Var;
        this.c = s52Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ol4)) {
            return false;
        }
        ol4 ol4Var = (ol4) obj;
        return this.a.equals(ol4Var.a) && this.b.equals(ol4Var.b) && x92.j(this.c, ol4Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SpotlightMenu(app=" + this.a + ", anchor=" + this.b + ", shortcuts=" + this.c + ")";
    }
}
