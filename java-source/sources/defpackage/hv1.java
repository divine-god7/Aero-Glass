package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hv1 extends f53 implements g01 {
    public final u73 C;
    public final long D;
    public final re E;

    public hv1(u73 u73Var, long j) {
        u73Var.getClass();
        this.C = u73Var;
        this.D = j;
        this.E = u42.a(0.0f);
    }

    @Override // defpackage.f53
    public final void W0() {
        kp0.M(S0(), null, new n((Object) this, (ne0) null, (byte) 27), 3);
    }

    @Override // defpackage.g01
    public final void Y(il2 il2Var) {
        il2 il2Var2;
        float floatValue = ((Number) this.E.d()).floatValue();
        if (floatValue > 0.0f) {
            long j = this.D;
            il2Var2 = il2Var;
            h01.Q(il2Var2, b80.b(b80.c(j) * floatValue, j), 0L, 0L, 0.0f, null, 0, 126);
        } else {
            il2Var2 = il2Var;
        }
        il2Var2.a();
    }
}
