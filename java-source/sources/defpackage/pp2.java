package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pp2 extends f53 implements lc0, ss1 {
    public p9 C;
    public vp2 D;
    public tu4 E;
    public final tm3 F = ux5.x(null);

    public pp2(p9 p9Var, vp2 vp2Var, tu4 tu4Var) {
        this.C = p9Var;
        this.D = vp2Var;
        this.E = tu4Var;
    }

    @Override // defpackage.f53
    public final void W0() {
        p9 p9Var = this.C;
        if (p9Var.a != null) {
            k72.c("Expected textInputModifierNode to be null");
        }
        p9Var.a = this;
    }

    @Override // defpackage.f53
    public final void X0() {
        this.C.k(this);
    }

    @Override // defpackage.ss1
    public final void x(cb3 cb3Var) {
        this.F.setValue(cb3Var);
    }
}
