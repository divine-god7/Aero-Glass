package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class os2 extends m53 {
    public final nj1 a;
    public final si1 b;
    public final fo1 c;
    public final cl1 d;
    public final dn1 e;

    public os2(nj1 nj1Var, si1 si1Var, fo1 fo1Var, cl1 cl1Var, dn1 dn1Var) {
        si1Var.getClass();
        fo1Var.getClass();
        this.a = nj1Var;
        this.b = si1Var;
        this.c = fo1Var;
        this.d = cl1Var;
        this.e = dn1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof os2)) {
            return false;
        }
        os2 os2Var = (os2) obj;
        return this.a.equals(os2Var.a) && x92.j(this.b, os2Var.b) && x92.j(this.c, os2Var.c) && x92.j(this.d, os2Var.d) && x92.j(this.e, os2Var.e);
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new ps2(this.a, this.b, this.c, this.d, this.e);
    }

    public final int hashCode() {
        int hashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        cl1 cl1Var = this.d;
        int hashCode2 = (hashCode + (cl1Var == null ? 0 : cl1Var.hashCode())) * 31;
        dn1 dn1Var = this.e;
        return hashCode2 + (dn1Var != null ? dn1Var.hashCode() : 0);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        ps2 ps2Var = (ps2) f53Var;
        ps2Var.getClass();
        si1 si1Var = this.b;
        si1Var.getClass();
        fo1 fo1Var = this.c;
        fo1Var.getClass();
        ps2Var.C = this.a;
        ps2Var.D = si1Var;
        ps2Var.E = fo1Var;
        ps2Var.F = this.d;
        ps2Var.G = this.e;
        if (ps2Var.B) {
            d7.E(ps2Var, new e9(ps2Var, (byte) 16));
        }
        o35.P(ps2Var);
    }

    public final String toString() {
        return "LiquidGlassElement(geometry=" + this.a + ", backdrop=" + this.b + ", style=" + this.c + ", legibility=" + this.d + ", press=" + this.e + ")";
    }
}
