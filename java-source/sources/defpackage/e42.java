package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class e42 extends f53 implements g01 {
    public u73 C;
    public final re D = u42.a(0.0f);
    public zm4 E;

    public e42(u73 u73Var) {
        this.C = u73Var;
    }

    @Override // defpackage.f53
    public final void W0() {
        this.E = kp0.M(S0(), null, new h9(this, null, (byte) 11), 3);
    }

    @Override // defpackage.g01
    public final void Y(il2 il2Var) {
        d40 d40Var = il2Var.o;
        float floatValue = ((Number) this.D.d()).floatValue();
        if (floatValue <= 0.0f) {
            il2Var.a();
            return;
        }
        b40 i = d40Var.p.i();
        i.r(o35.i(0L, d40Var.d()), x92.g());
        il2Var.a();
        h01.Q(il2Var, b80.b(floatValue, b80.b), 0L, 0L, 0.0f, null, 9, 62);
        i.l();
    }
}
