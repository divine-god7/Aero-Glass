package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pw extends f53 implements g01, ss1 {
    public jk2 C;
    public tt1 D;

    @Override // defpackage.f53
    public final void W0() {
        tt1 b = x92.V(this).b();
        this.D = b;
        this.C.a.setValue(b);
    }

    @Override // defpackage.f53
    public final void X0() {
        tt1 tt1Var = this.D;
        if (tt1Var != null) {
            x92.V(this).a(tt1Var);
        }
        if (((tt1) this.C.a.getValue()) == this.D) {
            this.C.a.setValue(null);
        }
        this.D = null;
    }

    @Override // defpackage.g01
    public final void Y(il2 il2Var) {
        tt1 tt1Var = this.D;
        if (tt1Var == null) {
            il2Var.a();
        } else {
            h01.p0(il2Var, tt1Var, new ow(il2Var, (byte) 0));
            u42.p(il2Var, tt1Var);
        }
    }

    @Override // defpackage.ss1
    public final void x(cb3 cb3Var) {
        ru3.v(cb3Var.j(0L), this.C.b);
    }
}
