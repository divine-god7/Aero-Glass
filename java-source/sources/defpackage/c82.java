package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class c82 extends x72 implements xk2 {
    public de5 E;

    public c82(de5 de5Var) {
        this.E = de5Var;
    }

    @Override // defpackage.xk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        int d = this.D.d(k33Var, k33Var.getLayoutDirection()) - this.C.d(k33Var, k33Var.getLayoutDirection());
        int b = this.D.b(k33Var) - this.C.b(k33Var);
        int c = (this.D.c(k33Var, k33Var.getLayoutDirection()) - this.C.c(k33Var, k33Var.getLayoutDirection())) + d;
        int a = (this.D.a(k33Var) - this.C.a(k33Var)) + b;
        ar3 e = d33Var.e(pd0.i(-c, -a, j));
        return k33Var.z0(pd0.g(e.o + c, j), pd0.f(e.p + a, j), t31.o, new b82(e, d, b));
    }

    @Override // defpackage.x72
    public final de5 e1(de5 de5Var) {
        return new q45(de5Var, this.E);
    }

    @Override // defpackage.x72
    public final void f1() {
        super.f1();
        x92.E(this);
    }
}
