package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ik0 implements Executor {
    public final ExecutorService o;
    public final Object p = new Object();
    public t67 q = dh6.h(null);

    public ik0(ExecutorService executorService) {
        this.o = executorService;
    }

    public final t67 a(Runnable runnable) {
        t67 f;
        synchronized (this.p) {
            f = this.q.f(this.o, new yc(runnable, (byte) 6));
            this.q = f;
        }
        return f;
    }

    public final t67 b(Callable callable) {
        t67 f;
        synchronized (this.p) {
            f = this.q.f(this.o, new yc(callable, (byte) 5));
            this.q = f;
        }
        return f;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.o.execute(runnable);
    }
}
