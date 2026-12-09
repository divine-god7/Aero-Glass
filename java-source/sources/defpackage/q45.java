package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class q45 implements de5 {
    public final de5 a;
    public final de5 b;

    public q45(de5 de5Var, de5 de5Var2) {
        this.a = de5Var;
        this.b = de5Var2;
    }

    @Override // defpackage.de5
    public final int a(tu0 tu0Var) {
        return Math.max(this.a.a(tu0Var), this.b.a(tu0Var));
    }

    @Override // defpackage.de5
    public final int b(tu0 tu0Var) {
        return Math.max(this.a.b(tu0Var), this.b.b(tu0Var));
    }

    @Override // defpackage.de5
    public final int c(tu0 tu0Var, pk2 pk2Var) {
        return Math.max(this.a.c(tu0Var, pk2Var), this.b.c(tu0Var, pk2Var));
    }

    @Override // defpackage.de5
    public final int d(tu0 tu0Var, pk2 pk2Var) {
        return Math.max(this.a.d(tu0Var, pk2Var), this.b.d(tu0Var, pk2Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q45)) {
            return false;
        }
        q45 q45Var = (q45) obj;
        return x92.j(q45Var.a, this.a) && x92.j(q45Var.b, this.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return "(" + this.a + " ∪ " + this.b + ")";
    }
}
