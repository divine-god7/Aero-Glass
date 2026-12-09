package defpackage;

import android.content.res.TypedArray;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vw2 implements cr2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vw2(fr2 fr2Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.cr2
    public final void a() {
        boolean isTerminated;
        switch (this.a) {
            case u42.s /* 0 */:
                AutoCloseable autoCloseable = (AutoCloseable) this.b;
                if (!(autoCloseable instanceof AutoCloseable)) {
                    if (!(autoCloseable instanceof ExecutorService)) {
                        if (!(autoCloseable instanceof TypedArray)) {
                            kp.k();
                            break;
                        } else {
                            ((TypedArray) autoCloseable).recycle();
                            break;
                        }
                    } else {
                        ExecutorService executorService = (ExecutorService) autoCloseable;
                        if (executorService != ForkJoinPool.commonPool() && !(isTerminated = executorService.isTerminated())) {
                            executorService.shutdown();
                            boolean z = false;
                            while (!isTerminated) {
                                try {
                                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                                } catch (InterruptedException unused) {
                                    if (!z) {
                                        executorService.shutdownNow();
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                Thread.currentThread().interrupt();
                                break;
                            }
                        }
                    }
                } else {
                    autoCloseable.close();
                    break;
                }
                break;
            default:
                ((io3) this.b).c = null;
                break;
        }
    }
}
