package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xo4 extends gr0 implements bt3, bc1, sc1 {
    public zf1 E;
    public boolean F;
    public final xq4 G;

    public xo4(zf1 zf1Var) {
        this.E = zf1Var;
        qs2 qs2Var = new qs2(this, (byte) 3);
        qs3 qs3Var = tq4.a;
        xq4 xq4Var = new xq4(null, null, null, qs2Var);
        e1(xq4Var);
        this.G = xq4Var;
    }

    @Override // defpackage.bt3
    public final void S(qs3 qs3Var, rs3 rs3Var, long j) {
        this.G.S(qs3Var, rs3Var, j);
    }

    @Override // defpackage.bc1
    public final void l0(uc1 uc1Var) {
        this.F = uc1Var.a();
    }

    @Override // defpackage.bt3
    public final long t() {
        tu0 tu0Var = x92.X(this).M;
        bg6.a.getClass();
        int i = a15.b;
        return zk6.c(tu0Var.d0(10.0f), tu0Var.d0(40.0f), tu0Var.d0(10.0f), tu0Var.d0(40.0f));
    }

    @Override // defpackage.bt3
    public final void x0() {
        this.G.x0();
    }
}
