package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class k35 extends wb1 implements RunnableFuture {
    public volatile j35 t;

    public k35(Callable callable) {
        this.t = new j35(this, callable);
    }

    @Override // defpackage.e0
    public final void m() {
        j35 j35Var;
        if (x() && (j35Var = this.t) != null) {
            pm5 pm5Var = j35.s;
            pm5 pm5Var2 = j35.r;
            Runnable runnable = (Runnable) j35Var.get();
            if (runnable instanceof Thread) {
                m92 m92Var = new m92(j35Var);
                m92Var.a(Thread.currentThread());
                if (j35Var.compareAndSet(runnable, m92Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                    } finally {
                        if (((Runnable) j35Var.getAndSet(pm5Var2)) == pm5Var) {
                            LockSupport.unpark((Thread) runnable);
                        }
                    }
                }
            }
        }
        this.t = null;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        j35 j35Var = this.t;
        if (j35Var != null) {
            j35Var.run();
        }
        this.t = null;
    }

    @Override // defpackage.e0
    public final String t() {
        j35 j35Var = this.t;
        if (j35Var == null) {
            return super.t();
        }
        return "task=[" + j35Var + "]";
    }
}
