package defpackage;

import android.os.Trace;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class yx {
    public static final t11 a = new t11(new l3((byte) 8), (byte) 1);
    public static Boolean b;

    public static final void a(final rg rgVar, final iw4 iw4Var, final od1 od1Var, final List list, final boolean z, ih1 ih1Var) {
        Executor executor = (Executor) ih1Var.j(a);
        if (executor == null || !b(rgVar.p.length())) {
            ih1Var.d0(317137883);
            ih1Var.q(false);
            return;
        }
        ih1Var.d0(315439796);
        final pk2 pk2Var = (pk2) ih1Var.j(qc0.n);
        final tu0 tu0Var = (tu0) ih1Var.j(qc0.h);
        try {
            executor.execute(new Runnable() { // from class: wx
                @Override // java.lang.Runnable
                public final void run() {
                    v83 C;
                    iw4 iw4Var2 = iw4.this;
                    pk2 pk2Var2 = pk2Var;
                    rg rgVar2 = rgVar;
                    tu0 tu0Var2 = tu0Var;
                    od1 od1Var2 = od1Var;
                    boolean z2 = z;
                    Trace.beginSection("BackgroundTextMeasurement");
                    try {
                        xi4 h = ej4.h();
                        v83 v83Var = h instanceof v83 ? (v83) h : null;
                        if (v83Var == null || (C = v83Var.C(null, null)) == null) {
                            throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                        }
                        try {
                            xi4 j = C.j();
                            try {
                                iw4 f = tn4.f(iw4Var2, pk2Var2);
                                List list2 = list;
                                if (list2 == null) {
                                    list2 = s31.o;
                                }
                                sk2 sk2Var = new sk2(rgVar2, tu0Var2, od1Var2, f, list2, z2);
                                sk2Var.c();
                                sk2Var.a();
                                xi4.q(j);
                                C.w().t();
                                C.c();
                                Trace.endSection();
                            } catch (Throwable th) {
                                xi4.q(j);
                                throw th;
                            }
                        } finally {
                        }
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
        ih1Var.q(false);
    }

    public static final boolean b(int i) {
        if (i >= 8 && i < 1000) {
            Boolean bool = b;
            if (bool == null) {
                bool = Boolean.valueOf(Runtime.getRuntime().availableProcessors() >= 4);
                b = bool;
            }
            if (bool.booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
