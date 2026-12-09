package defpackage;

import android.content.res.TypedArray;
import android.os.Build;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract /* synthetic */ class ge {
    public static /* synthetic */ boolean A(i10 i10Var, u94 u94Var, u94 u94Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i10.v;
        while (!atomicReferenceFieldUpdater.compareAndSet(i10Var, u94Var, u94Var2)) {
            if (atomicReferenceFieldUpdater.get(i10Var) != u94Var) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ byte a(int i) {
        byte b = 1;
        if (i != 1) {
            b = 2;
            if (i != 2) {
                b = 3;
                if (i != 3) {
                    if (i == 4) {
                        return (byte) 4;
                    }
                    throw null;
                }
            }
        }
        return b;
    }

    public static /* synthetic */ int b() {
        int i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 36) {
            return i2 * 100000;
        }
        i = Build.VERSION.SDK_INT_FULL;
        return i;
    }

    public static int c(float f, int i, int i2) {
        return (Float.hashCode(f) + i) * i2;
    }

    public static int d(int i, int i2, int i3) {
        return i3 - (Integer.numberOfLeadingZeros(i) * i2);
    }

    public static u90 e(int i, ih1 ih1Var, boolean z) {
        ih1Var.d0(i);
        ih1Var.q(z);
        return new u90(false);
    }

    public static hn3 f(float f, float f2, float f3, float f4, float f5) {
        hn3 hn3Var = new hn3();
        vf2.f(hn3Var, f, f2, f3, f4, f5);
        return hn3Var;
    }

    public static ClassCastException g(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    public static String h(int i, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(i);
        return sb.toString();
    }

    public static String i(String str, StringBuilder sb) {
        return str + ((Object) sb);
    }

    public static String j(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb.toString();
    }

    public static Map k(HashMap hashMap) {
        return Collections.unmodifiableMap(new HashMap(hashMap));
    }

    public static void l(int i, int i2, int i3, int i4, int i5) {
        z17.a(i);
        z17.a(i2);
        z17.a(i3);
        z17.a(i4);
        z17.a(i5);
    }

    public static void m(long j, StringBuilder sb, String str) {
        sb.append((Object) b80.h(j));
        sb.append(str);
    }

    public static void n(ih1 ih1Var, boolean z, boolean z2, boolean z3) {
        ih1Var.q(z);
        ih1Var.q(z2);
        ih1Var.q(z3);
    }

    public static /* synthetic */ void o(fc2 fc2Var, Object obj, d62 d62Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = fc2.o;
        while (!atomicReferenceFieldUpdater.compareAndSet(fc2Var, obj, d62Var) && atomicReferenceFieldUpdater.get(fc2Var) == obj) {
        }
    }

    public static void p(ok2 ok2Var, ok2 ok2Var2, boolean z, w83 w83Var) {
        ok2Var.getClass();
        w83Var.setValue(w70.p(ok2Var2, z));
    }

    public static /* synthetic */ void q(Object obj) {
        if (obj == null) {
            return;
        }
        kp.x();
    }

    public static void r(StringBuilder sb, float f, String str, float f2, String str2) {
        sb.append(f);
        sb.append(str);
        sb.append(f2);
        sb.append(str2);
    }

    public static /* synthetic */ boolean s(i10 i10Var, u94 u94Var, i50 i50Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i10.v;
        while (!atomicReferenceFieldUpdater.compareAndSet(i10Var, u94Var, i50Var)) {
            if (atomicReferenceFieldUpdater.get(i10Var) != u94Var) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean t(i10 i10Var, u94 u94Var, u94 u94Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i10.u;
        while (!atomicReferenceFieldUpdater.compareAndSet(i10Var, u94Var, u94Var2)) {
            if (atomicReferenceFieldUpdater.get(i10Var) != u94Var) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean u(x30 x30Var, r90 r90Var, r90 r90Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = x30.t;
        while (!atomicReferenceFieldUpdater.compareAndSet(x30Var, r90Var, r90Var2)) {
            if (atomicReferenceFieldUpdater.get(x30Var) != r90Var) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean v(x30 x30Var, Object obj, r90 r90Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = x30.t;
        while (!atomicReferenceFieldUpdater.compareAndSet(x30Var, obj, r90Var)) {
            if (atomicReferenceFieldUpdater.get(x30Var) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean w(wc0 wc0Var, Object obj, wc0 wc0Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = wc0.p;
        while (!atomicReferenceFieldUpdater.compareAndSet(wc0Var, obj, wc0Var2)) {
            if (atomicReferenceFieldUpdater.get(wc0Var) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean x(u94 u94Var, u94 u94Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = wc0.o;
        while (!atomicReferenceFieldUpdater.compareAndSet(u94Var, null, u94Var2)) {
            if (atomicReferenceFieldUpdater.get(u94Var) != null) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ void y(Object obj) {
        boolean isTerminated;
        if (obj instanceof AutoCloseable) {
            ((AutoCloseable) obj).close();
            return;
        }
        if (!(obj instanceof ExecutorService)) {
            if (obj instanceof TypedArray) {
                ((TypedArray) obj).recycle();
                return;
            } else {
                kp.k();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) obj;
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

    public static /* synthetic */ boolean z(i10 i10Var, u94 u94Var, u94 u94Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i10.t;
        while (!atomicReferenceFieldUpdater.compareAndSet(i10Var, u94Var, u94Var2)) {
            if (atomicReferenceFieldUpdater.get(i10Var) != u94Var) {
                return false;
            }
        }
        return true;
    }
}
