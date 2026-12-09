package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pu4 implements cu4 {
    public final /* synthetic */ tu4 a;

    public pu4(tu4 tu4Var) {
        this.a = tu4Var;
    }

    @Override // defpackage.cu4
    public final void a() {
        tu4 tu4Var = this.a;
        tu4Var.q(null);
        tu4Var.p(null);
    }

    @Override // defpackage.cu4
    public final void b() {
        tu4 tu4Var = this.a;
        tu4Var.q(null);
        tu4Var.p(null);
    }

    @Override // defpackage.cu4
    public final void d(long j, g24 g24Var) {
        rv4 d;
        tu4 tu4Var = this.a;
        long a = oa4.a(tu4Var.j(true));
        vp2 vp2Var = tu4Var.d;
        if (vp2Var == null || (d = vp2Var.d()) == null) {
            return;
        }
        long e = d.e(a);
        tu4Var.n = e;
        tu4Var.p(new qc3(e));
        tu4Var.p = 0L;
        tu4Var.q(lu1.o);
        tu4Var.u(false);
    }

    @Override // defpackage.cu4
    public final void e(long j) {
        rv4 d;
        vu1 vu1Var;
        tu4 tu4Var = this.a;
        tu4Var.p = qc3.f(tu4Var.p, j);
        vp2 vp2Var = tu4Var.d;
        if (vp2Var == null || (d = vp2Var.d()) == null) {
            return;
        }
        tu4Var.p(new qc3(qc3.f(tu4Var.n, tu4Var.p)));
        kx3 kx3Var = tu4Var.b;
        qc3 g = tu4Var.g();
        g.getClass();
        int b = d.b(true, g.a);
        kx3Var.b(b);
        long a = im4.a(b, b);
        if (aw4.b(a, tu4Var.l().b)) {
            return;
        }
        vp2 vp2Var2 = tu4Var.d;
        if ((vp2Var2 == null || ((Boolean) vp2Var2.q.getValue()).booleanValue()) && (vu1Var = tu4Var.j) != null) {
            vu1Var.a(9);
        }
        tu4Var.c.k(tu4.b(tu4Var.l().a, a));
        tu4Var.v = new aw4(a);
    }

    @Override // defpackage.cu4
    public final void c() {
    }

    @Override // defpackage.cu4
    public final void onCancel() {
    }
}
