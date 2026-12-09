package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class vk3 implements in2 {
    public final tl3 a;
    public final boolean b;

    /* JADX WARN: Multi-variable type inference failed */
    public vk3(tl3 tl3Var, int i) {
        this.a = tl3Var;
        this.b = i;
    }

    @Override // defpackage.in2
    public final int a() {
        return this.a.l();
    }

    @Override // defpackage.in2
    public final int b() {
        return Math.min(r0.l() - 1, ((m33) v70.C0(this.a.k().a)).a + (this.b ? 1 : 0));
    }

    @Override // defpackage.in2
    public final boolean c() {
        return !this.a.k().a.isEmpty();
    }

    @Override // defpackage.in2
    public final int d() {
        int i;
        tl3 tl3Var = this.a;
        if (tl3Var.k().a.size() == 0) {
            return 0;
        }
        int v = ux5.v(tl3Var.k());
        int i2 = tl3Var.k().b + tl3Var.k().c;
        if (i2 != 0 && (i = v / i2) >= 1) {
            return i;
        }
        return 1;
    }

    @Override // defpackage.in2
    public final int e() {
        return Math.max(0, this.a.e - (this.b ? 1 : 0));
    }
}
