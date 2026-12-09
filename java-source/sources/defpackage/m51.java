package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class m51 implements de5 {
    public final de5 a;
    public final de5 b;

    public m51(de5 de5Var, de5 de5Var2) {
        this.a = de5Var;
        this.b = de5Var2;
    }

    @Override // defpackage.de5
    public final int a(tu0 tu0Var) {
        int a = this.a.a(tu0Var) - this.b.a(tu0Var);
        if (a < 0) {
            return 0;
        }
        return a;
    }

    @Override // defpackage.de5
    public final int b(tu0 tu0Var) {
        int b = this.a.b(tu0Var) - this.b.b(tu0Var);
        if (b < 0) {
            return 0;
        }
        return b;
    }

    @Override // defpackage.de5
    public final int c(tu0 tu0Var, pk2 pk2Var) {
        int c = this.a.c(tu0Var, pk2Var) - this.b.c(tu0Var, pk2Var);
        if (c < 0) {
            return 0;
        }
        return c;
    }

    @Override // defpackage.de5
    public final int d(tu0 tu0Var, pk2 pk2Var) {
        int d = this.a.d(tu0Var, pk2Var) - this.b.d(tu0Var, pk2Var);
        if (d < 0) {
            return 0;
        }
        return d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m51)) {
            return false;
        }
        m51 m51Var = (m51) obj;
        return x92.j(m51Var.a, this.a) && x92.j(m51Var.b, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.a + " - " + this.b + ")";
    }
}
