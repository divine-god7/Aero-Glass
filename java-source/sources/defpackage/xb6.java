package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xb6 extends yl6 {
    public static final AtomicLong y = new AtomicLong(Long.MIN_VALUE);
    public ub6 q;
    public ub6 r;
    public final PriorityBlockingQueue s;
    public final LinkedBlockingQueue t;
    public final ob6 u;
    public final ob6 v;
    public final Object w;
    public final Semaphore x;

    public xb6(ui6 ui6Var) {
        super(ui6Var);
        this.w = new Object();
        this.x = new Semaphore(2);
        this.s = new PriorityBlockingQueue();
        this.t = new LinkedBlockingQueue();
        this.u = new ob6(this, "Thread death: Uncaught exception on worker thread");
        this.v = new ob6(this, "Thread death: Uncaught exception on network thread");
    }

    @Override // defpackage.ur5
    public final void G() {
        if (Thread.currentThread() == this.q) {
            return;
        }
        kp.w("Call expected from worker thread");
    }

    public final void V(rb6 rb6Var) {
        synchronized (this.w) {
            try {
                PriorityBlockingQueue priorityBlockingQueue = this.s;
                priorityBlockingQueue.add(rb6Var);
                ub6 ub6Var = this.q;
                if (ub6Var == null) {
                    ub6 ub6Var2 = new ub6(this, "Measurement Worker", priorityBlockingQueue);
                    this.q = ub6Var2;
                    ub6Var2.setUncaughtExceptionHandler(this.u);
                    this.q.start();
                } else {
                    Object obj = ub6Var.o;
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void W() {
        if (Thread.currentThread() == this.r) {
            return;
        }
        kp.w("Call expected from network thread");
    }

    public final void X() {
        if (Thread.currentThread() != this.q) {
            return;
        }
        kp.w("Call not expected from worker thread");
    }

    public final boolean Y() {
        return Thread.currentThread() == this.q;
    }

    public final rb6 Z(Callable callable) {
        T();
        rb6 rb6Var = new rb6(this, callable, false);
        if (Thread.currentThread() != this.q) {
            V(rb6Var);
            return rb6Var;
        }
        if (!this.s.isEmpty()) {
            gf6 gf6Var = ((ui6) this.o).t;
            ui6.m(gf6Var);
            gf6Var.w.a("Callable skipped the worker queue.");
        }
        rb6Var.run();
        return rb6Var;
    }

    public final rb6 a0(Callable callable) {
        T();
        rb6 rb6Var = new rb6(this, callable, true);
        if (Thread.currentThread() == this.q) {
            rb6Var.run();
            return rb6Var;
        }
        V(rb6Var);
        return rb6Var;
    }

    public final void b0(Runnable runnable) {
        T();
        V(new rb6(this, runnable, false, "Task exception on worker thread"));
    }

    public final Object c0(AtomicReference atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            xb6 xb6Var = ((ui6) this.o).u;
            ui6.m(xb6Var);
            xb6Var.b0(runnable);
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                gf6 gf6Var = ((ui6) this.o).t;
                ui6.m(gf6Var);
                af6 af6Var = gf6Var.w;
                StringBuilder sb = new StringBuilder(str.length() + 24);
                sb.append("Interrupted waiting for ");
                sb.append(str);
                af6Var.a(sb.toString());
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            gf6 gf6Var2 = ((ui6) this.o).t;
            ui6.m(gf6Var2);
            gf6Var2.w.a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final void d0(Runnable runnable) {
        T();
        V(new rb6(this, runnable, true, "Task exception on worker thread"));
    }

    public final void e0(Runnable runnable) {
        T();
        rb6 rb6Var = new rb6(this, runnable, false, "Task exception on network thread");
        synchronized (this.w) {
            try {
                LinkedBlockingQueue linkedBlockingQueue = this.t;
                linkedBlockingQueue.add(rb6Var);
                ub6 ub6Var = this.r;
                if (ub6Var == null) {
                    ub6 ub6Var2 = new ub6(this, "Measurement Network", linkedBlockingQueue);
                    this.r = ub6Var2;
                    ub6Var2.setUncaughtExceptionHandler(this.v);
                    this.r.start();
                } else {
                    Object obj = ub6Var.o;
                    synchronized (obj) {
                        obj.notifyAll();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
