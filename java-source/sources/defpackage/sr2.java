package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class sr2 extends th0 implements dr0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater v = AtomicIntegerFieldUpdater.newUpdater(sr2.class, "runningWorkers$volatile");
    public static final /* synthetic */ long w = cq.a.objectFieldOffset(sr2.class.getDeclaredField("runningWorkers$volatile"));
    public final /* synthetic */ dr0 q;
    public final th0 r;
    private volatile /* synthetic */ int runningWorkers$volatile;
    public final int s;
    public final su2 t;
    public final Object u;

    /* JADX WARN: Multi-variable type inference failed */
    public sr2(th0 th0Var, int i) {
        dr0 dr0Var = th0Var instanceof dr0 ? (dr0) th0Var : null;
        this.q = dr0Var == null ? qp0.a : dr0Var;
        this.r = th0Var;
        this.s = i;
        this.t = new su2();
        this.u = new Object();
    }

    @Override // defpackage.th0
    public final void F(rh0 rh0Var, Runnable runnable) {
        Runnable J;
        this.t.a(runnable);
        if (cq.a.getIntVolatile(this, w) >= this.s || !K() || (J = J()) == null) {
            return;
        }
        try {
            e44.S(this.r, this, new rr2(this, J, (byte) 0));
        } catch (Throwable th) {
            v.decrementAndGet(this);
            throw th;
        }
    }

    @Override // defpackage.th0
    public final void G(rh0 rh0Var, Runnable runnable) {
        Runnable J;
        this.t.a(runnable);
        if (cq.a.getIntVolatile(this, w) >= this.s || !K() || (J = J()) == null) {
            return;
        }
        try {
            this.r.G(this, new rr2(this, J, (byte) 0));
        } catch (Throwable th) {
            v.decrementAndGet(this);
            throw th;
        }
    }

    public final Runnable J() {
        while (true) {
            Runnable runnable = (Runnable) this.t.c();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.u) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = v;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.t.b() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean K() {
        synchronized (this.u) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = v;
            if (cq.a.getIntVolatile(this, w) >= this.s) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // defpackage.dr0
    public final void j(long j, x30 x30Var) {
        this.q.j(j, x30Var);
    }

    @Override // defpackage.th0
    public final String toString() {
        return this.r + ".limitedParallelism(" + this.s + ')';
    }

    @Override // defpackage.dr0
    public final gx0 u(long j, Runnable runnable, rh0 rh0Var) {
        return this.q.u(j, runnable, rh0Var);
    }
}
