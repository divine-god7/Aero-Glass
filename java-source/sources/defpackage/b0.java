package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class b0 extends fc2 implements ne0, ai0 {
    public final rh0 r;

    public b0(rh0 rh0Var, boolean z) {
        super(z);
        U((yb2) rh0Var.q(c53.x));
        this.r = rh0Var.l(this);
    }

    @Override // defpackage.fc2
    public final String I() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // defpackage.fc2
    public final void T(u90 u90Var) {
        b33.J(this.r, u90Var);
    }

    @Override // defpackage.fc2
    public String Z() {
        return super.Z();
    }

    @Override // defpackage.fc2
    public final void c0(Object obj) {
        if (!(obj instanceof t90)) {
            k0(obj);
        } else {
            t90 t90Var = (t90) obj;
            j0(t90Var.a, cq.a.getIntVolatile(t90Var, t90.b) == 1);
        }
    }

    @Override // defpackage.ne0
    public final rh0 g() {
        return this.r;
    }

    @Override // defpackage.ne0
    public final void h(Object obj) {
        Throwable a = l24.a(obj);
        if (a != null) {
            obj = new t90(a, false);
        }
        Object Y = Y(obj);
        if (Y == d7.d) {
            return;
        }
        C(Y);
    }

    @Override // defpackage.ai0
    public final rh0 j() {
        return this.r;
    }

    public final void l0(di0 di0Var, b0 b0Var, pg1 pg1Var) {
        Object f;
        int ordinal = di0Var.ordinal();
        t45 t45Var = t45.a;
        if (ordinal == 0) {
            try {
                e44.R(n63.E(n63.q(b0Var, this, pg1Var)), t45Var);
                return;
            } finally {
                th = th;
                if (th instanceof pw0) {
                    th = ((pw0) th).o;
                }
                h(new k24(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                pg1Var.getClass();
                n63.E(n63.q(b0Var, this, pg1Var)).h(t45Var);
                return;
            }
            if (ordinal != 3) {
                kp.r();
                return;
            }
            try {
                rh0 rh0Var = this.r;
                Object W = u42.W(rh0Var, null);
                try {
                    if (pg1Var instanceof ax) {
                        o35.l(2, pg1Var);
                        f = pg1Var.f(b0Var, this);
                    } else {
                        f = n63.T(pg1Var, b0Var, this);
                    }
                    u42.L(rh0Var, W);
                    if (f != bi0.o) {
                        h(f);
                    }
                } catch (Throwable th) {
                    u42.L(rh0Var, W);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public void j0(Throwable th, boolean z) {
    }

    public void k0(Object obj) {
    }
}
