package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hl5 extends f53 implements xk2 {
    public mw0 C;
    public boolean D;
    public pg1 E;

    public hl5(mw0 mw0Var, boolean z, pg1 pg1Var) {
        this.C = mw0Var;
        this.D = z;
        this.E = pg1Var;
    }

    @Override // defpackage.xk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        mw0 mw0Var = this.C;
        mw0 mw0Var2 = mw0.o;
        int j2 = mw0Var != mw0Var2 ? 0 : od0.j(j);
        mw0 mw0Var3 = this.C;
        mw0 mw0Var4 = mw0.p;
        ar3 e = d33Var.e(pd0.a(j2, (this.C == mw0Var2 || !this.D) ? od0.h(j) : Integer.MAX_VALUE, mw0Var3 == mw0Var4 ? od0.i(j) : 0, (this.C == mw0Var4 || !this.D) ? od0.g(j) : Integer.MAX_VALUE));
        int y = b33.y(e.o, od0.j(j), od0.h(j));
        int y2 = b33.y(e.p, od0.i(j), od0.g(j));
        return k33Var.z0(y, y2, t31.o, new yz1(this, y, e, y2, k33Var));
    }

    public final void e1(pg1 pg1Var) {
        this.E = pg1Var;
    }

    public final void f1(mw0 mw0Var) {
        this.C = mw0Var;
    }

    public final void g1(boolean z) {
        this.D = z;
    }
}
