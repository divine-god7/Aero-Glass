package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class np0 extends f53 implements g01 {
    public final u73 C;
    public boolean D;
    public boolean E;
    public boolean F;

    public np0(u73 u73Var) {
        this.C = u73Var;
    }

    @Override // defpackage.f53
    public final void W0() {
        kp0.M(S0(), null, new ej((Object) this, (ne0) null, (byte) 2), 3);
    }

    @Override // defpackage.g01
    public final void Y(il2 il2Var) {
        il2Var.a();
        d40 d40Var = il2Var.o;
        if (this.D) {
            h01.Q(il2Var, b80.b(0.3f, b80.b), 0L, d40Var.d(), 0.0f, null, 0, 122);
        } else if (this.E || this.F) {
            h01.Q(il2Var, b80.b(0.1f, b80.b), 0L, d40Var.d(), 0.0f, null, 0, 122);
        }
    }
}
