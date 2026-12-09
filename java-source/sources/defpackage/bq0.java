package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class bq0 extends p51 implements Executor {
    public static final bq0 q = new bq0();
    public static final th0 r;

    static {
        y45 y45Var = y45.q;
        int i = lr4.a;
        if (64 >= i) {
            i = 64;
        }
        r = y45Var.I(w55.i(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // defpackage.th0
    public final void G(rh0 rh0Var, Runnable runnable) {
        r.G(rh0Var, runnable);
    }

    @Override // defpackage.th0
    public final th0 I(int i) {
        return y45.q.I(i);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        F(p31.o, runnable);
    }

    @Override // defpackage.th0
    public final String toString() {
        return "Dispatchers.IO";
    }

    @Override // defpackage.p51
    public final Executor J() {
        return this;
    }
}
