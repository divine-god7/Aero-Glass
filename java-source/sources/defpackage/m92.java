package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class m92 extends AbstractOwnableSynchronizer implements Runnable {
    public final j35 o;

    public m92(j35 j35Var) {
        this.o = j35Var;
    }

    public final void a(Thread thread) {
        setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.o.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
    }
}
