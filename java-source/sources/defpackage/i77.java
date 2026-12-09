package defpackage;

import android.os.Trace;
import java.util.ArrayDeque;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class i77 {
    public static final AtomicReference a;
    public static final WeakHashMap b;
    public static final e61 c;

    static {
        v52.q("androidx.fragment.app.FragmentViewLifecycleOwner.handleLifecycleEvent", "com.google.android.libraries.logging.logger.transmitters.clearcut", "com.google.android.libraries.performance.primes.transmitter.clearcut", "com.google.android.libraries.performance.primes.metrics.crash.CrashMetricServiceImpl", "com.google.android.libraries.performance.primes.metrics.crash.applicationexit.ApplicationExitMetricServiceImpl", "com.google.apps.tiktok.tracing.contrib.mdd.MddTraceFlush", new String[0]);
        a = new AtomicReference(qz3.x);
        b = new WeakHashMap();
        c = new e61((byte) 4);
        new ArrayDeque();
        new ArrayDeque();
    }

    public static a77 a() {
        s77 c2 = c();
        a77 a77Var = c2.b;
        if (a77Var != null && a77Var != m77.u) {
            return a77Var;
        }
        c77 c77Var = l77.t;
        j77 j77Var = j77.c;
        long a2 = j77Var.a() & (-61441);
        long a3 = j77Var.a() >>> 2;
        UUID uuid = j77Var.a;
        UUID uuid2 = new UUID(a2 ^ uuid.getMostSignificantBits(), a3 ^ uuid.getLeastSignificantBits());
        String b2 = a77.b(uuid2);
        v52 v52Var = (v52) a.get();
        if (!v52Var.isEmpty()) {
            v52Var.forEach(new k77());
        }
        c77 c77Var2 = l77.t;
        return new l77("<missing root>", uuid2, b2, c2);
    }

    public static a77 b(s77 s77Var, a77 a77Var) {
        s77Var.getClass();
        a77 a77Var2 = s77Var.b;
        if (a77Var2 != a77Var) {
            if (a77Var2 == null) {
                s77Var.a = Trace.isEnabled();
            }
            if (s77Var.a) {
                if (a77Var2 != null) {
                    if (a77Var != null) {
                        if (a77Var2.o == a77Var && !dt6.d(a77Var2)) {
                            Trace.endSection();
                        } else if (a77Var2 == a77Var.o && !dt6.d(a77Var)) {
                            dt6.e(a77Var);
                        }
                    }
                    dt6.c(a77Var2);
                }
                if (a77Var != null) {
                    dt6.b(a77Var);
                }
            }
            if (a77Var2 != a77Var) {
                s77Var.b = a77Var;
                return a77Var2;
            }
        }
        return a77Var;
    }

    public static s77 c() {
        return (s77) c.get();
    }
}
