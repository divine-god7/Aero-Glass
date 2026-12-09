package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class qw0 extends sw0 implements ci0, ne0 {
    public static final /* synthetic */ long v = cq.a.objectFieldOffset(qw0.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final th0 r;
    public final pe0 s;
    public Object t;
    public final Object u;

    public qw0(th0 th0Var, pe0 pe0Var) {
        super(-1);
        this.r = th0Var;
        this.s = pe0Var;
        this.t = e44.a;
        this.u = u42.Q(pe0Var.g());
    }

    @Override // defpackage.ci0
    public final ci0 d() {
        return this.s;
    }

    @Override // defpackage.ne0
    public final rh0 g() {
        return this.s.g();
    }

    @Override // defpackage.ne0
    public final void h(Object obj) {
        Throwable a = l24.a(obj);
        Object t90Var = a == null ? obj : new t90(a, false);
        pe0 pe0Var = this.s;
        rh0 g = pe0Var.g();
        th0 th0Var = this.r;
        if (e44.T(th0Var, g)) {
            this.t = t90Var;
            this.q = 0;
            e44.S(th0Var, pe0Var.g(), this);
            return;
        }
        d51 a2 = tx4.a();
        if (a2.q >= 4294967296L) {
            this.t = t90Var;
            this.q = 0;
            a2.K(this);
            return;
        }
        a2.L(true);
        try {
            rh0 g2 = pe0Var.g();
            Object W = u42.W(g2, this.u);
            try {
                pe0Var.h(obj);
                while (a2.N()) {
                }
            } finally {
                u42.L(g2, W);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // defpackage.sw0
    public final Object k() {
        Object obj = this.t;
        this.t = e44.a;
        return obj;
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.r + ", " + kp0.Y(this.s) + ']';
    }

    @Override // defpackage.sw0
    public final ne0 c() {
        return this;
    }
}
