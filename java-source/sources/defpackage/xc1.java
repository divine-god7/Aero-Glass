package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xc1 extends gr0 implements nc3, lc0 {
    public final zc1 E;
    public zn2 F;

    public xc1() {
        zc1 zc1Var = new zc1(0, new wc1(2, this, xc1.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0, (byte) 0), 9);
        e1(zc1Var);
        this.E = zc1Var;
    }

    @Override // defpackage.nc3
    public final void U() {
        ez3 ez3Var = new ez3();
        d7.E(this, new v5(ez3Var, this, (byte) 26));
        zn2 zn2Var = (zn2) ez3Var.o;
        if (this.E.j1().a()) {
            zn2 zn2Var2 = this.F;
            if (zn2Var2 != null) {
                zn2Var2.b();
            }
            if (zn2Var != null) {
                zn2Var.a();
            } else {
                zn2Var = null;
            }
            this.F = zn2Var;
        }
    }
}
