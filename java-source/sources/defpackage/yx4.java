package defpackage;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yx4 extends bc2 {
    public static final /* synthetic */ long u = cq.a.objectFieldOffset(yx4.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ int _state$volatile;
    public final Thread s = Thread.currentThread();
    public gx0 t;

    public static void p(int i) {
        throw new IllegalStateException(("Illegal state " + i).toString());
    }

    @Override // defpackage.bc2
    public final boolean m() {
        return true;
    }

    @Override // defpackage.bc2
    public final void n(Throwable th) {
        while (true) {
            Unsafe unsafe = cq.a;
            long j = u;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1 || intVolatile == 2 || intVolatile == 3) {
                    return;
                }
                p(intVolatile);
                throw null;
            }
            yx4 yx4Var = this;
            if (unsafe.compareAndSwapInt(yx4Var, u, intVolatile, 2)) {
                yx4Var.s.interrupt();
                unsafe.putIntVolatile(yx4Var, j, 3);
                return;
            }
            this = yx4Var;
        }
    }

    public final void o() {
        yx4 yx4Var;
        while (true) {
            Unsafe unsafe = cq.a;
            long j = u;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == 0) {
                yx4Var = this;
                if (unsafe.compareAndSwapInt(yx4Var, j, intVolatile, 1)) {
                    gx0 gx0Var = yx4Var.t;
                    if (gx0Var != null) {
                        gx0Var.a();
                        return;
                    }
                    return;
                }
            } else {
                if (intVolatile != 2) {
                    if (intVolatile == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        p(intVolatile);
                        throw null;
                    }
                }
                yx4Var = this;
            }
            this = yx4Var;
        }
    }
}
