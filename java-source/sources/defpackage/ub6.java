package defpackage;

import android.os.Process;
import java.util.concurrent.BlockingQueue;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ub6 extends Thread {
    public final Object o;
    public final BlockingQueue p;
    public boolean q = false;
    public final /* synthetic */ xb6 r;

    public ub6(xb6 xb6Var, String str, BlockingQueue blockingQueue) {
        this.r = xb6Var;
        o35.t(blockingQueue);
        this.o = new Object();
        this.p = blockingQueue;
        setName(str);
    }

    public final void a() {
        xb6 xb6Var = this.r;
        synchronized (xb6Var.w) {
            try {
                if (!this.q) {
                    xb6Var.x.release();
                    xb6Var.w.notifyAll();
                    if (this == xb6Var.q) {
                        xb6Var.q = null;
                    } else if (this == xb6Var.r) {
                        xb6Var.r = null;
                    } else {
                        xb6Var.d().t.a("Current scheduler thread is neither worker nor network");
                    }
                    this.q = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z = false;
        while (!z) {
            try {
                this.r.x.acquire();
                z = true;
            } catch (InterruptedException e) {
                this.r.d().w.b(e, String.valueOf(getName()).concat(" was interrupted"));
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                BlockingQueue blockingQueue = this.p;
                rb6 rb6Var = (rb6) blockingQueue.poll();
                if (rb6Var != null) {
                    Process.setThreadPriority(true != rb6Var.p ? 10 : threadPriority);
                    rb6Var.run();
                } else {
                    Object obj = this.o;
                    synchronized (obj) {
                        if (blockingQueue.peek() == null) {
                            this.r.getClass();
                            try {
                                obj.wait(30000L);
                            } catch (InterruptedException e2) {
                                this.r.d().w.b(e2, String.valueOf(getName()).concat(" was interrupted"));
                            }
                        }
                    }
                    synchronized (this.r.w) {
                        if (this.p.peek() == null) {
                            a();
                            a();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            a();
            throw th;
        }
    }
}
