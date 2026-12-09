package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class v14 {
    public final int a;
    public final qe1 b;
    public final pe1 c;

    public v14(int i, qe1 qe1Var, pe1 pe1Var) {
        this.a = i;
        this.b = qe1Var;
        this.c = pe1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v14)) {
            return false;
        }
        v14 v14Var = (v14) obj;
        return this.a == v14Var.a && x92.j(this.b, v14Var.b) && this.c.equals(v14Var.c);
    }

    public final int hashCode() {
        return this.c.a.hashCode() + ru3.c(0, ru3.c(0, ((this.a * 31) + this.b.o) * 31, 31), 31);
    }

    public final String toString() {
        return "ResourceFont(resId=" + this.a + ", weight=" + this.b + ", style=Normal, loadingStrategy=Blocking)";
    }
}
