package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class kv0 extends x72 implements xk2 {
    public de5 E;
    public k64 F;
    public de5 G;

    @Override // defpackage.xk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        int b;
        k64 k64Var = this.F;
        de5 de5Var = this.G;
        switch (k64Var.a) {
            case su3.LONG_FIELD_NUMBER /* 4 */:
                b = de5Var.b(k33Var);
                break;
            default:
                b = de5Var.a(k33Var);
                break;
        }
        int i = b;
        t31 t31Var = t31.o;
        if (i == 0) {
            return k33Var.z0(0, 0, t31Var, new j1((byte) 17));
        }
        ar3 e = d33Var.e(od0.a(j, 0, 0, i, i, 3));
        return k33Var.z0(e.o, i, t31Var, new f6(e, (byte) 1));
    }

    @Override // defpackage.x72
    public final void f1() {
        this.G = new m51(this.E, this.C);
        super.f1();
        x92.E(this);
    }
}
