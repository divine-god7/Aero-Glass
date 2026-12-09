package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class u94 extends wc0 implements pb3 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater t = AtomicIntegerFieldUpdater.newUpdater(u94.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long u = cq.a.objectFieldOffset(u94.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long s;

    public u94(long j, u94 u94Var, int i) {
        super(u94Var);
        this.s = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // defpackage.wc0
    public final boolean d() {
        return cq.a.getIntVolatile(this, u) == g() && c() != null;
    }

    public final boolean f() {
        return t.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, rh0 rh0Var);

    public final void i() {
        if (t.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        while (true) {
            Unsafe unsafe = cq.a;
            long j = u;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.g() && this.c() != null) {
                return false;
            }
            u94 u94Var = this;
            if (unsafe.compareAndSwapInt(u94Var, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = u94Var;
        }
    }
}
