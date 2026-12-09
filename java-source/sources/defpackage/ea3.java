package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class ea3 extends m53 {
    public final aa3 a;
    public final da3 b;

    public ea3(aa3 aa3Var, da3 da3Var) {
        this.a = aa3Var;
        this.b = da3Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ea3)) {
            return false;
        }
        ea3 ea3Var = (ea3) obj;
        return x92.j(ea3Var.a, this.a) && x92.j(ea3Var.b, this.b);
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new ha3(this.a, this.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        da3 da3Var = this.b;
        return hashCode + (da3Var != null ? da3Var.hashCode() : 0);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        ha3 ha3Var = (ha3) f53Var;
        ha3Var.C = this.a;
        da3 da3Var = ha3Var.D;
        if (da3Var.a == ha3Var) {
            da3Var.a = null;
            da3Var.d = null;
            da3Var.c = or4.c;
        }
        da3 da3Var2 = this.b;
        if (da3Var2 == null) {
            da3Var = new da3();
            ha3Var.D = da3Var;
        } else if (da3Var2 != da3Var) {
            ha3Var.D = da3Var2;
            da3Var = da3Var2;
        }
        if (ha3Var.B) {
            da3Var.a = ha3Var;
            da3Var.b = null;
            ha3Var.E = null;
            da3Var.c = new e9(ha3Var, (byte) 18);
            da3Var.d = ha3Var.S0();
        }
    }
}
