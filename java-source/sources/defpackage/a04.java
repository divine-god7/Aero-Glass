package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class a04 implements ai0, xz3 {
    public static final a40 r = new a40(0);
    public final rh0 o;
    public final a04 p = this;
    public volatile rh0 q;

    public a04(rh0 rh0Var) {
        this.o = rh0Var;
    }

    public final void b() {
        synchronized (this.p) {
            try {
                rh0 rh0Var = this.q;
                if (rh0Var == null) {
                    this.q = r;
                } else {
                    or4.h(rh0Var, new xe1());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.xz3
    public final void c() {
        b();
    }

    @Override // defpackage.xz3
    public final void d() {
        b();
    }

    @Override // defpackage.ai0
    public final rh0 j() {
        rh0 rh0Var;
        rh0 rh0Var2 = this.q;
        if (rh0Var2 == null || rh0Var2 == r) {
            ic0 ic0Var = (ic0) this.o.q(ic0.p);
            rh0 zz3Var = ic0Var != null ? new zz3(ic0Var, this) : p31.o;
            synchronized (this.p) {
                try {
                    rh0 rh0Var3 = this.q;
                    if (rh0Var3 == null) {
                        rh0 rh0Var4 = this.o;
                        rh0Var = rh0Var4.l(new ac2((yb2) rh0Var4.q(c53.x))).l(p31.o).l(zz3Var);
                    } else if (rh0Var3 == r) {
                        rh0 rh0Var5 = this.o;
                        ac2 ac2Var = new ac2((yb2) rh0Var5.q(c53.x));
                        ac2Var.E(new xe1());
                        rh0Var = rh0Var5.l(ac2Var).l(p31.o).l(zz3Var);
                    } else {
                        rh0Var = rh0Var3;
                    }
                    this.q = rh0Var;
                } catch (Throwable th) {
                    throw th;
                }
            }
            rh0Var2 = rh0Var;
        }
        rh0Var2.getClass();
        return rh0Var2;
    }

    @Override // defpackage.xz3
    public final void a() {
    }
}
