package defpackage;

import android.content.res.TypedArray;
import android.media.AudioManager;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class gc implements AutoCloseable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    public /* synthetic */ gc(Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        boolean isTerminated;
        boolean isTerminated2;
        byte b = this.o;
        Object obj = this.q;
        Object obj2 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((AudioManager) ((c23) obj2).p).removeOnModeChangedListener((fc) obj);
                break;
            default:
                AutoCloseable autoCloseable = (yb) obj2;
                AutoCloseable autoCloseable2 = (AutoCloseable) obj;
                boolean z = autoCloseable instanceof AutoCloseable;
                TimeUnit timeUnit = TimeUnit.DAYS;
                boolean z2 = false;
                if (!z) {
                    if (!(autoCloseable instanceof ExecutorService)) {
                        kp.k();
                        break;
                    } else {
                        ExecutorService executorService = (ExecutorService) autoCloseable;
                        if (executorService != ForkJoinPool.commonPool() && !(isTerminated = executorService.isTerminated())) {
                            executorService.shutdown();
                            boolean z3 = false;
                            while (!isTerminated) {
                                try {
                                    isTerminated = executorService.awaitTermination(1L, timeUnit);
                                } catch (InterruptedException unused) {
                                    if (!z3) {
                                        executorService.shutdownNow();
                                        z3 = true;
                                    }
                                }
                            }
                            if (z3) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    }
                } else {
                    autoCloseable.close();
                }
                if (!(autoCloseable2 instanceof AutoCloseable)) {
                    if (!(autoCloseable2 instanceof ExecutorService)) {
                        if (!(autoCloseable2 instanceof TypedArray)) {
                            kp.k();
                            break;
                        } else {
                            ((TypedArray) autoCloseable2).recycle();
                            break;
                        }
                    } else {
                        ExecutorService executorService2 = (ExecutorService) autoCloseable2;
                        if (executorService2 != ForkJoinPool.commonPool() && !(isTerminated2 = executorService2.isTerminated())) {
                            executorService2.shutdown();
                            while (!isTerminated2) {
                                try {
                                    isTerminated2 = executorService2.awaitTermination(1L, timeUnit);
                                } catch (InterruptedException unused2) {
                                    if (!z2) {
                                        executorService2.shutdownNow();
                                        z2 = true;
                                    }
                                }
                            }
                            if (z2) {
                                Thread.currentThread().interrupt();
                                break;
                            }
                        }
                    }
                } else {
                    autoCloseable2.close();
                    break;
                }
                break;
        }
    }
}
