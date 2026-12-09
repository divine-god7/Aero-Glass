package defpackage;

import android.content.res.TypedArray;
import android.os.SystemClock;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lb2 implements kr2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lb2(jr2 jr2Var, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.kr2
    public final void a() {
        boolean isTerminated;
        boolean isTerminated2;
        byte b = this.a;
        TimeUnit timeUnit = TimeUnit.DAYS;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case u42.s /* 0 */:
                AutoCloseable autoCloseable = (AutoCloseable) obj;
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
                            while (!isTerminated) {
                                try {
                                    isTerminated = executorService.awaitTermination(1L, timeUnit);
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
            case 1:
                AutoCloseable autoCloseable2 = (AutoCloseable) obj;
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
                                    if (!z) {
                                        executorService2.shutdownNow();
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
                    autoCloseable2.close();
                    break;
                }
                break;
            default:
                ((rm3) obj).i(SystemClock.uptimeMillis());
                break;
        }
    }
}
