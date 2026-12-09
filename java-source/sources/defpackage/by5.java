package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class by5 extends Thread {
    public final WeakReference o;
    public final long p;
    public final CountDownLatch q = new CountDownLatch(1);
    public boolean r = false;

    public by5(e4 e4Var, long j) {
        this.o = new WeakReference(e4Var);
        this.p = j;
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        e4 e4Var;
        WeakReference weakReference = this.o;
        try {
            if (this.q.await(this.p, TimeUnit.MILLISECONDS) || (e4Var = (e4) weakReference.get()) == null) {
                return;
            }
            e4Var.b();
            this.r = true;
        } catch (InterruptedException unused) {
            e4 e4Var2 = (e4) weakReference.get();
            if (e4Var2 != null) {
                e4Var2.b();
                this.r = true;
            }
        }
    }
}
