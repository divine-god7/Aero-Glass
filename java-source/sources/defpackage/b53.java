package defpackage;

import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class b53 implements Closeable, ar2 {
    public static final rv0 s = new rv0("MobileVisionBase");
    public final AtomicBoolean o = new AtomicBoolean(false);
    public final nk6 p;
    public final tz5 q;
    public final Executor r;

    public b53(nk6 nk6Var, Executor executor) {
        this.p = nk6Var;
        tz5 tz5Var = new tz5((byte) 3);
        this.q = tz5Var;
        this.r = executor;
        nk6Var.b.incrementAndGet();
        nk6Var.a(executor, wx5.b, (tz5) tz5Var.p).b(av1.z);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @nd3(qq2.ON_DESTROY)
    public synchronized void close() {
        boolean z = true;
        if (this.o.getAndSet(true)) {
            return;
        }
        this.q.i();
        nk6 nk6Var = this.p;
        Executor executor = this.r;
        if (nk6Var.b.get() <= 0) {
            z = false;
        }
        o35.A(z);
        nk6Var.a.a(new m30((Object) nk6Var, (Object) new ms4(), (byte) 20), executor);
    }
}
