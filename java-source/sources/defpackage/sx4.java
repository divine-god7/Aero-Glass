package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class sx4 implements ph0 {
    public final Object o;
    public final ThreadLocal p;
    public final ux4 q;

    public sx4(Object obj, ThreadLocal threadLocal) {
        this.o = obj;
        this.p = threadLocal;
        this.q = new ux4(threadLocal);
    }

    public final void a(Object obj) {
        this.p.set(obj);
    }

    public final Object c() {
        ThreadLocal threadLocal = this.p;
        Object obj = threadLocal.get();
        threadLocal.set(this.o);
        return obj;
    }

    @Override // defpackage.ph0
    public final qh0 getKey() {
        return this.q;
    }

    @Override // defpackage.rh0
    public final rh0 l(rh0 rh0Var) {
        return w70.Z(this, rh0Var);
    }

    @Override // defpackage.rh0
    public final ph0 q(qh0 qh0Var) {
        if (this.q.equals(qh0Var)) {
            return this;
        }
        return null;
    }

    @Override // defpackage.rh0
    public final Object t(pg1 pg1Var, Object obj) {
        return pg1Var.f(obj, this);
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.o + ", threadLocal = " + this.p + ')';
    }

    @Override // defpackage.rh0
    public final rh0 x(qh0 qh0Var) {
        return this.q.equals(qh0Var) ? p31.o : this;
    }
}
