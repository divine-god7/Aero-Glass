package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class lq0 extends p51 {
    public static final lq0 r;
    public zh0 q;

    static {
        int i = ps4.c;
        int i2 = ps4.d;
        long j = ps4.e;
        String str = ps4.a;
        lq0 lq0Var = new lq0();
        lq0Var.q = new zh0(i, i2, j, str);
        r = lq0Var;
    }

    @Override // defpackage.th0
    public final void F(rh0 rh0Var, Runnable runnable) {
        zh0.f(this.q, runnable, 6);
    }

    @Override // defpackage.th0
    public final void G(rh0 rh0Var, Runnable runnable) {
        zh0.f(this.q, runnable, 2);
    }

    @Override // defpackage.p51
    public final Executor J() {
        return this.q;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // defpackage.th0
    public final String toString() {
        return "Dispatchers.Default";
    }
}
