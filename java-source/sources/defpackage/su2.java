package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class su2 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(su2.class, Object.class, "_cur$volatile");
    public static final /* synthetic */ long b = cq.a.objectFieldOffset(su2.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new uu2(8, false);

    public final boolean a(Runnable runnable) {
        su2 su2Var;
        while (true) {
            Unsafe unsafe = cq.a;
            long j = b;
            uu2 uu2Var = (uu2) unsafe.getObjectVolatile(this, j);
            int a2 = uu2Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 == 1) {
                uu2 c = uu2Var.c();
                while (true) {
                    Unsafe unsafe2 = cq.a;
                    su2Var = this;
                    if (!unsafe2.compareAndSwapObject(su2Var, b, uu2Var, c) && unsafe2.getObjectVolatile(su2Var, j) == uu2Var) {
                        this = su2Var;
                    }
                }
            } else {
                if (a2 == 2) {
                    return false;
                }
                su2Var = this;
            }
            this = su2Var;
        }
    }

    public final int b() {
        uu2 uu2Var = (uu2) cq.a.getObjectVolatile(this, b);
        uu2Var.getClass();
        long longVolatile = cq.a.getLongVolatile(uu2Var, uu2.h);
        return 1073741823 & (((int) ((longVolatile & 1152921503533105152L) >> 30)) - ((int) (1073741823 & longVolatile)));
    }

    public final Object c() {
        su2 su2Var;
        while (true) {
            Unsafe unsafe = cq.a;
            long j = b;
            uu2 uu2Var = (uu2) unsafe.getObjectVolatile(this, j);
            Object d = uu2Var.d();
            if (d != uu2.f) {
                return d;
            }
            uu2 c = uu2Var.c();
            while (true) {
                su2Var = this;
                if (!cq.a.compareAndSwapObject(su2Var, b, uu2Var, c) && cq.a.getObjectVolatile(su2Var, j) == uu2Var) {
                    this = su2Var;
                }
            }
            this = su2Var;
        }
    }
}
