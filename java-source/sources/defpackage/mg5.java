package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class mg5 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b;
    public static final /* synthetic */ AtomicIntegerFieldUpdater c;
    public static final /* synthetic */ long d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    public final AtomicReferenceArray a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    static {
        Unsafe unsafe = cq.a;
        f = unsafe.objectFieldOffset(mg5.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(mg5.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(mg5.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(mg5.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(mg5.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(mg5.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final ks4 a(ks4 ks4Var) {
        if (b() == 127) {
            return ks4Var;
        }
        if (ks4Var.p) {
            c.incrementAndGet(this);
        }
        int intVolatile = cq.a.getIntVolatile(this, g) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.a;
            if (atomicReferenceArray.get(intVolatile) == null) {
                atomicReferenceArray.lazySet(intVolatile, ks4Var);
                b.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    public final int b() {
        return cq.a.getIntVolatile(this, g) - cq.a.getIntVolatile(this, e);
    }

    public final ks4 c() {
        ks4 ks4Var;
        while (true) {
            Unsafe unsafe = cq.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            mg5 mg5Var = this;
            if (unsafe.compareAndSwapInt(mg5Var, j, intVolatile, intVolatile + 1) && (ks4Var = (ks4) mg5Var.a.getAndSet(i, null)) != null) {
                if (ks4Var.p) {
                    c.decrementAndGet(mg5Var);
                }
                return ks4Var;
            }
            this = mg5Var;
        }
    }

    public final ks4 d(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        ks4 ks4Var = (ks4) atomicReferenceArray.get(i2);
        if (ks4Var == null || ks4Var.p != z || !yk2.u(atomicReferenceArray, i2, ks4Var)) {
            return null;
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return ks4Var;
    }
}
