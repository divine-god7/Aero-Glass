package defpackage;

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ny extends b0 {
    public final Thread s;
    public final d51 t;

    public ny(rh0 rh0Var, Thread thread, d51 d51Var) {
        super(rh0Var, true);
        this.s = thread;
        this.t = d51Var;
    }

    @Override // defpackage.fc2
    public final void A(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.s;
        if (x92.j(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
