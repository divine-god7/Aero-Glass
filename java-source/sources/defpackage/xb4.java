package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xb4 implements Executor {
    public static final Logger t = Logger.getLogger(xb4.class.getName());
    public final Executor o;
    public final ArrayDeque p = new ArrayDeque();
    public int q = 1;
    public long r = 0;
    public final m30 s = new m30(this);

    public xb4(Executor executor) {
        o35.t(executor);
        this.o = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        o35.t(runnable);
        synchronized (this.p) {
            int i = this.q;
            if (i != 4 && i != 3) {
                long j = this.r;
                boolean z = true;
                p54 p54Var = new p54(runnable, (byte) 1);
                this.p.add(p54Var);
                this.q = 2;
                try {
                    this.o.execute(this.s);
                    if (this.q != 2) {
                        return;
                    }
                    synchronized (this.p) {
                        try {
                            if (this.r == j && this.q == 2) {
                                this.q = 3;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Error | RuntimeException e) {
                    synchronized (this.p) {
                        try {
                            int i2 = this.q;
                            if ((i2 != 1 && i2 != 2) || !this.p.removeLastOccurrence(p54Var)) {
                                z = false;
                            }
                            if (!(e instanceof RejectedExecutionException) || z) {
                                throw e;
                            }
                            return;
                        } finally {
                        }
                    }
                }
            }
            this.p.add(runnable);
        }
    }

    public final String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.o + "}";
    }
}
