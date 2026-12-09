package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ye1 extends xb1 {
    public final bt2 t;

    public ye1(bt2 bt2Var) {
        this.t = bt2Var;
    }

    @Override // defpackage.e0, defpackage.bt2
    public final void a(Runnable runnable, Executor executor) {
        this.t.a(runnable, executor);
    }

    @Override // defpackage.e0, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return this.t.cancel(z);
    }

    @Override // defpackage.f0, java.util.concurrent.Future
    public final Object get() {
        return this.t.get();
    }

    @Override // defpackage.e0, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.t.isCancelled();
    }

    @Override // defpackage.e0, java.util.concurrent.Future
    public final boolean isDone() {
        return this.t.isDone();
    }

    @Override // defpackage.e0
    public final String toString() {
        return this.t.toString();
    }

    @Override // defpackage.f0, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.t.get(j, timeUnit);
    }
}
