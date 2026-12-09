package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class b64 implements zq2, AutoCloseable {
    public final String o;
    public final a64 p;
    public boolean q;

    public b64(String str, a64 a64Var) {
        this.o = str;
        this.p = a64Var;
    }

    public final void b(er2 er2Var, f44 f44Var) {
        f44Var.getClass();
        er2Var.getClass();
        if (this.q) {
            kp.w("Already attached to lifecycleOwner");
            return;
        }
        this.q = true;
        er2Var.a(this);
        f44Var.B(this.o, (ea0) this.p.a.e);
    }

    public final a64 j() {
        return this.p;
    }

    @Override // defpackage.zq2
    public final void l(br2 br2Var, qq2 qq2Var) {
        if (qq2Var == qq2.ON_DESTROY) {
            this.q = false;
            br2Var.h().f(this);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
