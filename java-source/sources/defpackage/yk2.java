package defpackage;

import android.content.res.TypedArray;
import android.view.View;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract /* synthetic */ class yk2 {
    public static /* synthetic */ int a(Object obj) {
        if (obj instanceof String) {
            return 2;
        }
        if (obj instanceof Boolean) {
            return 1;
        }
        if (obj instanceof Long) {
            return 3;
        }
        if (obj instanceof Double) {
            return 4;
        }
        throw new AssertionError("invalid tag type: ".concat(String.valueOf(obj.getClass())));
    }

    public static int b(int i, int i2, long j) {
        return (Long.hashCode(j) + i) * i2;
    }

    public static int c(int i, int i2, boolean z) {
        return (Boolean.hashCode(z) + i) * i2;
    }

    public static int d(iw4 iw4Var, int i, int i2) {
        return (iw4Var.hashCode() + i) * i2;
    }

    public static int e(List list, int i, int i2) {
        return (list.hashCode() + i) * i2;
    }

    public static String f(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static String g(StringBuilder sb, boolean z, String str) {
        sb.append(z);
        sb.append(str);
        return sb.toString();
    }

    public static HashMap h(Class cls, dq5 dq5Var) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, dq5Var);
        return hashMap;
    }

    public static dq5 i(HashMap hashMap, int i) {
        Collections.unmodifiableMap(new HashMap(hashMap));
        return new dq5(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void j(gc gcVar) {
        boolean isTerminated;
        if (gcVar instanceof AutoCloseable) {
            gcVar.close();
            return;
        }
        if (!(gcVar instanceof ExecutorService)) {
            kp.k();
            return;
        }
        ExecutorService executorService = (ExecutorService) gcVar;
        if (executorService == ForkJoinPool.commonPool() || (isTerminated = executorService.isTerminated())) {
            return;
        }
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
        }
    }

    public static /* synthetic */ void k(su2 su2Var, uu2 uu2Var, uu2 uu2Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = su2.a;
        while (!atomicReferenceFieldUpdater.compareAndSet(su2Var, uu2Var, uu2Var2) && atomicReferenceFieldUpdater.get(su2Var) == uu2Var) {
        }
    }

    public static /* synthetic */ void l(uu2 uu2Var, uu2 uu2Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = uu2.e;
        while (!atomicReferenceFieldUpdater.compareAndSet(uu2Var, null, uu2Var2) && atomicReferenceFieldUpdater.get(uu2Var) == null) {
        }
    }

    public static /* synthetic */ void m(View view) {
        throw new ClassCastException();
    }

    public static /* synthetic */ void n(AutoCloseable autoCloseable) {
        boolean isTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
                return;
            } else {
                kp.k();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
        if (executorService == ForkJoinPool.commonPool() || (isTerminated = executorService.isTerminated())) {
            return;
        }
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
        }
    }

    public static /* synthetic */ void o(Object obj) {
        throw new ClassCastException();
    }

    public static void p(StringBuilder sb, boolean z, String str, boolean z2, String str2) {
        sb.append(z);
        sb.append(str);
        sb.append(z2);
        sb.append(str2);
    }

    public static void q(HashMap hashMap) {
        Collections.unmodifiableMap(new HashMap(hashMap));
    }

    public static /* synthetic */ void r(AtomicReference atomicReference) {
        ho3 ho3Var;
        do {
            ho3Var = ho3.t;
            if (atomicReference.compareAndSet(ho3Var, ho3.r)) {
                return;
            }
        } while (atomicReference.get() == ho3Var);
    }

    public static /* synthetic */ boolean s(r54 r54Var, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = r54.q;
        c53 c53Var = c53.A;
        while (!atomicReferenceFieldUpdater.compareAndSet(r54Var, c53Var, obj)) {
            if (atomicReferenceFieldUpdater.get(r54Var) != c53Var) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean t(x94 x94Var, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = x94.t;
        m04 m04Var = d7.l;
        while (!atomicReferenceFieldUpdater.compareAndSet(x94Var, obj, m04Var)) {
            if (atomicReferenceFieldUpdater.get(x94Var) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean u(AtomicReferenceArray atomicReferenceArray, int i, ks4 ks4Var) {
        while (!atomicReferenceArray.compareAndSet(i, ks4Var, null)) {
            if (atomicReferenceArray.get(i) != ks4Var) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ void v() {
    }
}
