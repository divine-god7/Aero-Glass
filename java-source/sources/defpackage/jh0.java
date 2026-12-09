package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jh0 extends m53 {
    public final p15 a;
    public final bv4 b;
    public final vp2 c;
    public final boolean d;
    public final kx3 e;
    public final tu4 f;
    public final j52 g;
    public final qc1 h;

    public jh0(p15 p15Var, bv4 bv4Var, vp2 vp2Var, boolean z, kx3 kx3Var, tu4 tu4Var, j52 j52Var, qc1 qc1Var) {
        this.a = p15Var;
        this.b = bv4Var;
        this.c = vp2Var;
        this.d = z;
        this.e = kx3Var;
        this.f = tu4Var;
        this.g = j52Var;
        this.h = qc1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jh0) {
            jh0 jh0Var = (jh0) obj;
            if (this.a.equals(jh0Var.a) && x92.j(this.b, jh0Var.b) && this.c == jh0Var.c && this.d == jh0Var.d && this.e.equals(jh0Var.e) && this.f == jh0Var.f && x92.j(this.g, jh0Var.g) && x92.j(this.h, jh0Var.h)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.m53
    public final f53 h() {
        mh0 mh0Var = new mh0();
        mh0Var.E = this.a;
        mh0Var.F = this.b;
        mh0Var.G = this.c;
        mh0Var.H = this.d;
        mh0Var.I = this.e;
        tu4 tu4Var = this.f;
        mh0Var.J = tu4Var;
        mh0Var.K = this.g;
        mh0Var.L = this.h;
        tu4Var.f = new kh0(mh0Var, (byte) 4);
        return mh0Var;
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + yk2.c(yk2.c(yk2.c((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, false), 31, this.d), 31, false)) * 31)) * 31)) * 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        mh0 mh0Var = (mh0) f53Var;
        boolean z = mh0Var.H;
        j52 j52Var = mh0Var.K;
        tu4 tu4Var = mh0Var.J;
        mh0Var.E = this.a;
        bv4 bv4Var = this.b;
        mh0Var.F = bv4Var;
        mh0Var.G = this.c;
        boolean z2 = this.d;
        mh0Var.H = z2;
        mh0Var.I = this.e;
        tu4 tu4Var2 = this.f;
        mh0Var.J = tu4Var2;
        j52 j52Var2 = this.g;
        mh0Var.K = j52Var2;
        mh0Var.L = this.h;
        if (z2 != z || z2 != z || !x92.j(j52Var2, j52Var) || !aw4.c(bv4Var.b)) {
            b33.M(mh0Var);
        }
        if (tu4Var2 != tu4Var) {
            tu4Var2.f = new kh0(mh0Var, (byte) 0);
        }
    }

    public final String toString() {
        return "CoreTextFieldSemanticsModifier(transformedText=" + this.a + ", value=" + this.b + ", state=" + this.c + ", readOnly=false, enabled=" + this.d + ", isPassword=false, offsetMapping=" + this.e + ", manager=" + this.f + ", imeOptions=" + this.g + ", focusRequester=" + this.h + ")";
    }
}
