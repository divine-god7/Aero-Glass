package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bz extends m53 {
    public final float a;
    public final ck4 b;
    public final pf4 c;

    public bz(float f, ck4 ck4Var, pf4 pf4Var) {
        this.a = f;
        this.b = ck4Var;
        this.c = pf4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bz)) {
            return false;
        }
        bz bzVar = (bz) obj;
        return ey0.b(this.a, bzVar.a) && this.b.equals(bzVar.b) && x92.j(this.c, bzVar.c);
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new az(this.a, this.b, this.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Float.hashCode(this.a) * 31)) * 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        az azVar = (az) f53Var;
        float f = azVar.F;
        l20 l20Var = azVar.I;
        float f2 = this.a;
        if (!ey0.b(f, f2)) {
            azVar.F = f2;
            l20Var.e1();
        }
        ck4 ck4Var = azVar.G;
        ck4 ck4Var2 = this.b;
        if (!x92.j(ck4Var, ck4Var2)) {
            azVar.G = ck4Var2;
            l20Var.e1();
        }
        pf4 pf4Var = azVar.H;
        pf4 pf4Var2 = this.c;
        if (x92.j(pf4Var, pf4Var2)) {
            return;
        }
        azVar.H = pf4Var2;
        l20Var.e1();
        b33.M(azVar);
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + ey0.c(this.a) + ", brush=" + this.b + ", shape=" + this.c + ")";
    }
}
