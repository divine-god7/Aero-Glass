package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class j35 extends AtomicReference implements Runnable {
    public static final pm5 r = new pm5((byte) 1);
    public static final pm5 s = new pm5((byte) 1);
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ k35 p;
    public final Object q;

    public j35(k35 k35Var, Callable callable) {
        this.p = k35Var;
        callable.getClass();
        this.q = callable;
    }

    public final void a(Object obj) {
        byte b = this.o;
        k35 k35Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                k35Var.w((bt2) obj);
                break;
            default:
                k35Var.u(obj);
                break;
        }
    }

    public final void b(Thread thread) {
        Runnable runnable = (Runnable) get();
        m92 m92Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof m92;
            pm5 pm5Var = s;
            if (!z2 && runnable != pm5Var) {
                break;
            }
            if (z2) {
                m92Var = (m92) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == pm5Var || compareAndSet(runnable, pm5Var)) {
                z = Thread.interrupted() || z;
                LockSupport.park(m92Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean isDone;
        Thread currentThread = Thread.currentThread();
        Object obj = null;
        if (compareAndSet(null, currentThread)) {
            byte b = this.o;
            k35 k35Var = this.p;
            switch (b) {
                case u42.s /* 0 */:
                    isDone = k35Var.isDone();
                    break;
                default:
                    isDone = k35Var.isDone();
                    break;
            }
            pm5 pm5Var = r;
            if (!isDone) {
                Object obj2 = this.q;
                try {
                    switch (b) {
                        case u42.s /* 0 */:
                            tz5 tz5Var = (tz5) obj2;
                            Callable callable = (Callable) tz5Var.p;
                            kw0 kw0Var = kw0.o;
                            k35 k35Var2 = new k35(callable);
                            kw0Var.execute(k35Var2);
                            uy5.e(k35Var2, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", tz5Var);
                            obj = k35Var2;
                            break;
                        default:
                            obj = ((Callable) obj2).call();
                            break;
                    }
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(currentThread, pm5Var)) {
                            b(currentThread);
                        }
                        if (isDone) {
                            return;
                        }
                        switch (b) {
                            case u42.s /* 0 */:
                                k35Var.v(th);
                                return;
                            default:
                                k35Var.v(th);
                                return;
                        }
                    } finally {
                        if (!compareAndSet(currentThread, pm5Var)) {
                            b(currentThread);
                        }
                        if (!isDone) {
                            a(obj);
                        }
                    }
                }
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        String obj;
        Runnable runnable = (Runnable) get();
        if (runnable == r) {
            str = "running=[DONE]";
        } else if (runnable instanceof m92) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(", ");
        byte b = this.o;
        Object obj2 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                obj = ((tz5) obj2).toString();
                break;
            default:
                obj = ((Callable) obj2).toString();
                break;
        }
        sb.append(obj);
        return sb.toString();
    }

    public j35(k35 k35Var, tz5 tz5Var) {
        this.p = k35Var;
        this.q = tz5Var;
    }
}
