package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class jv0 extends m53 {
    public final de5 a;
    public final k64 b;

    public jv0(de5 de5Var, k64 k64Var) {
        this.a = de5Var;
        this.b = k64Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jv0)) {
            return false;
        }
        jv0 jv0Var = (jv0) obj;
        return x92.j(this.a, jv0Var.a) && this.b == jv0Var.b;
    }

    @Override // defpackage.m53
    public final f53 h() {
        kv0 kv0Var = new kv0();
        kv0Var.E = this.a;
        kv0Var.F = this.b;
        kv0Var.G = n63.g;
        return kv0Var;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        kv0 kv0Var = (kv0) f53Var;
        de5 de5Var = kv0Var.E;
        de5 de5Var2 = this.a;
        boolean j = x92.j(de5Var, de5Var2);
        k64 k64Var = this.b;
        if (j && k64Var == kv0Var.F) {
            return;
        }
        kv0Var.E = de5Var2;
        kv0Var.F = k64Var;
        kv0Var.G = new m51(de5Var2, kv0Var.C);
        x92.E(kv0Var);
    }
}
