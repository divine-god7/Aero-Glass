package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class al2 extends cb3 {
    public static final aa r0;
    public xk2 p0;
    public zk2 q0;

    static {
        aa g = x92.g();
        int i = b80.m;
        g.e(b80.g);
        g.l(1.0f);
        g.m(1);
        r0 = g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public al2(gl2 gl2Var, xk2 xk2Var) {
        super(gl2Var);
        this.p0 = xk2Var;
        this.q0 = gl2Var.v != null ? new zk2(this) : null;
        if ((((f53) xk2Var).o.q & 512) == 0) {
            return;
        }
        kp.x();
        throw null;
    }

    @Override // defpackage.u03
    public final int A0(i4 i4Var) {
        int b;
        zk2 zk2Var = this.q0;
        if (zk2Var != null) {
            return zk2Var.Z0(i4Var);
        }
        b = d27.b(this, i4Var);
        return b;
    }

    @Override // defpackage.cb3
    public final void A1(b40 b40Var, tt1 tt1Var) {
        cb3 cb3Var;
        cb3 cb3Var2 = this.J;
        cb3Var2.getClass();
        cb3Var2.d1(b40Var, tt1Var);
        if (!((n6) jl2.a(this.I)).getShowLayoutBounds() || (cb3Var = this.J) == null) {
            return;
        }
        if (b92.a(this.q, cb3Var.q) && t82.a(cb3Var.T, 0L)) {
            return;
        }
        long j = this.q;
        b40Var.s(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N1(xk2 xk2Var) {
        if (xk2Var.equals(this.p0) || (((f53) xk2Var).o.q & 512) == 0) {
            this.p0 = xk2Var;
        } else {
            yk2.o(xk2Var);
            throw null;
        }
    }

    @Override // defpackage.d33
    public final int V(int i) {
        xk2 xk2Var = this.p0;
        cb3 cb3Var = this.J;
        cb3Var.getClass();
        return xk2Var.e0(this, cb3Var, i);
    }

    @Override // defpackage.d33
    public final ar3 e(long j) {
        x0(j);
        xk2 xk2Var = this.p0;
        cb3 cb3Var = this.J;
        cb3Var.getClass();
        E1(xk2Var.e(this, cb3Var, j));
        v1();
        return this;
    }

    @Override // defpackage.cb3
    public final void f1() {
        if (this.q0 == null) {
            this.q0 = new zk2(this);
        }
    }

    @Override // defpackage.d33
    public final int g(int i) {
        xk2 xk2Var = this.p0;
        cb3 cb3Var = this.J;
        cb3Var.getClass();
        return xk2Var.p(this, cb3Var, i);
    }

    @Override // defpackage.d33
    public final int g0(int i) {
        xk2 xk2Var = this.p0;
        cb3 cb3Var = this.J;
        cb3Var.getClass();
        return xk2Var.g(this, cb3Var, i);
    }

    @Override // defpackage.cb3
    public final w03 i1() {
        return this.q0;
    }

    @Override // defpackage.d33
    public final int j0(int i) {
        xk2 xk2Var = this.p0;
        cb3 cb3Var = this.J;
        cb3Var.getClass();
        return xk2Var.K(this, cb3Var, i);
    }

    @Override // defpackage.cb3
    public final f53 k1() {
        return ((f53) this.p0).o;
    }

    @Override // defpackage.ar3
    public final void u0(long j, float f, bg1 bg1Var) {
        B1(j, f, bg1Var);
        if (this.B) {
            return;
        }
        w1();
        cb3 cb3Var = this.J;
        cb3Var.getClass();
        boolean z = cb3Var.C;
        cb3Var.C = this.C;
        R0().b();
        cb3Var.C = z;
    }
}
