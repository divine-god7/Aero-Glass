package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qu4 implements cu4 {
    public final /* synthetic */ tu4 a;
    public final /* synthetic */ boolean b;

    public qu4(tu4 tu4Var, boolean z) {
        this.a = tu4Var;
        this.b = z;
    }

    @Override // defpackage.cu4
    public final void a() {
        tu4 tu4Var = this.a;
        tu4Var.q(null);
        tu4Var.p(null);
        tu4Var.u(true);
    }

    @Override // defpackage.cu4
    public final void b() {
        tu4 tu4Var = this.a;
        tu4Var.q(null);
        tu4Var.p(null);
        tu4Var.u(true);
    }

    @Override // defpackage.cu4
    public final void c() {
        rv4 d;
        boolean z = this.b;
        lu1 lu1Var = z ? lu1.p : lu1.q;
        tu4 tu4Var = this.a;
        tu4Var.q(lu1Var);
        long a = oa4.a(tu4Var.j(z));
        vp2 vp2Var = tu4Var.d;
        if (vp2Var == null || (d = vp2Var.d()) == null) {
            return;
        }
        long e = d.e(a);
        tu4Var.n = e;
        tu4Var.p(new qc3(e));
        tu4Var.p = 0L;
        tu4Var.s = -1;
        vp2 vp2Var2 = tu4Var.d;
        if (vp2Var2 != null) {
            vp2Var2.q.setValue(Boolean.TRUE);
        }
        tu4Var.u(false);
    }

    @Override // defpackage.cu4
    public final void e(long j) {
        tu4 tu4Var = this.a;
        long f = qc3.f(tu4Var.p, j);
        tu4Var.p = f;
        tu4Var.p(new qc3(qc3.f(tu4Var.n, f)));
        bv4 l = tu4Var.l();
        qc3 g = tu4Var.g();
        g.getClass();
        tu4Var.v(l, g.a, false, this.b, t57.A, true, new wu1(9));
        tu4Var.u(false);
    }

    @Override // defpackage.cu4
    public final void d(long j, g24 g24Var) {
    }

    @Override // defpackage.cu4
    public final void onCancel() {
    }
}
