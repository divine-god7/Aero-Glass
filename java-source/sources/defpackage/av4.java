package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class av4 extends f53 implements lc0, xk2 {
    public final iw4 C;
    public a45 D;
    public yu4 E;

    public av4(iw4 iw4Var) {
        this.C = iw4Var;
    }

    @Override // defpackage.fr0
    public final void N0() {
        yu4 yu4Var = this.E;
        if (yu4Var != null) {
            yu4.a(yu4Var, x92.X(this).N, null, null, 30);
        }
        x92.E(this);
    }

    @Override // defpackage.f53
    public final boolean T0() {
        return false;
    }

    @Override // defpackage.f53
    public final void W0() {
        iw4 f = tn4.f(this.C, x92.X(this).N);
        od1 od1Var = (od1) x92.s(this, qc0.k);
        e1(f, od1Var);
        pk2 pk2Var = x92.X(this).N;
        tu0 tu0Var = x92.X(this).M;
        a45 a45Var = this.D;
        if (a45Var == null) {
            throw ru3.A("Font resolution state is not set.");
        }
        this.E = new yu4(pk2Var, tu0Var, od1Var, f, a45Var.getValue());
    }

    @Override // defpackage.f53
    public final void X0() {
        this.D = null;
        this.E = null;
    }

    @Override // defpackage.fr0
    public final void a() {
        yu4 yu4Var = this.E;
        if (yu4Var != null) {
            yu4.a(yu4Var, null, x92.X(this).M, null, 29);
        }
        x92.E(this);
    }

    @Override // defpackage.xk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        yu4 yu4Var = this.E;
        if (yu4Var == null) {
            throw ru3.A("Min size state is not set.");
        }
        tm3 tm3Var = yu4Var.f;
        a45 a45Var = this.D;
        if (a45Var == null) {
            throw ru3.A("Font resolution state is not set.");
        }
        Object value = a45Var.getValue();
        if (!x92.j(value, yu4Var.e)) {
            yu4Var.e = value;
            tm3Var.setValue(Boolean.TRUE);
        }
        if (((Boolean) tm3Var.getValue()).booleanValue()) {
            yu4Var.g = du4.a(yu4Var.d, yu4Var.b, yu4Var.c);
            tm3Var.setValue(Boolean.FALSE);
        }
        long j2 = yu4Var.g;
        ar3 e = d33Var.e(pd0.e(j, pd0.b((int) (j2 >> 32), 0, (int) (j2 & 4294967295L), 0, 10)));
        return k33Var.z0(e.o, e.p, t31.o, new eq(e, (byte) 8));
    }

    public final void e1(iw4 iw4Var, od1 od1Var) {
        kk4 kk4Var = iw4Var.a;
        pd1 pd1Var = kk4Var.f;
        qe1 qe1Var = kk4Var.c;
        if (qe1Var == null) {
            qe1Var = qe1.t;
        }
        me1 me1Var = kk4Var.d;
        int i = me1Var != null ? me1Var.a : 0;
        ne1 ne1Var = kk4Var.e;
        this.D = ((qd1) od1Var).b(pd1Var, qe1Var, i, ne1Var != null ? ne1Var.a : 65535);
        x92.E(this);
    }
}
