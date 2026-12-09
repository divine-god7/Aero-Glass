package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class i15 implements Executor {
    public final Executor o;
    public Runnable q;
    public final ArrayDeque p = new ArrayDeque();
    public final Object r = new Object();

    public i15(Executor executor) {
        this.o = executor;
    }

    public final void a() {
        synchronized (this.r) {
            Object poll = this.p.poll();
            Runnable runnable = (Runnable) poll;
            this.q = runnable;
            if (poll != null) {
                this.o.execute(runnable);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.r) {
            this.p.offer(new ba0(runnable, this, (byte) 4));
            if (this.q == null) {
                a();
            }
        }
    }
}
