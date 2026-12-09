package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class d82 implements ek3 {
    public final de5 a;
    public final tu0 b;

    public d82(de5 de5Var, tu0 tu0Var) {
        this.a = de5Var;
        this.b = tu0Var;
    }

    @Override // defpackage.ek3
    public final float a(pk2 pk2Var) {
        de5 de5Var = this.a;
        tu0 tu0Var = this.b;
        return tu0Var.L0(de5Var.d(tu0Var, pk2Var));
    }

    @Override // defpackage.ek3
    public final float b(pk2 pk2Var) {
        de5 de5Var = this.a;
        tu0 tu0Var = this.b;
        return tu0Var.L0(de5Var.c(tu0Var, pk2Var));
    }

    @Override // defpackage.ek3
    public final float c() {
        de5 de5Var = this.a;
        tu0 tu0Var = this.b;
        return tu0Var.L0(de5Var.a(tu0Var));
    }

    @Override // defpackage.ek3
    public final float d() {
        de5 de5Var = this.a;
        tu0 tu0Var = this.b;
        return tu0Var.L0(de5Var.b(tu0Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d82)) {
            return false;
        }
        d82 d82Var = (d82) obj;
        return x92.j(this.a, d82Var.a) && x92.j(this.b, d82Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "InsetsPaddingValues(insets=" + this.a + ", density=" + this.b + ")";
    }
}
