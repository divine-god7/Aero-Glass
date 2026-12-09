package defpackage;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class e60 extends bc2 {
    public final x30 s;

    public e60(x30 x30Var) {
        this.s = x30Var;
    }

    @Override // defpackage.bc2
    public final boolean m() {
        return true;
    }

    @Override // defpackage.bc2
    public final void n(Throwable th) {
        Unsafe unsafe;
        Unsafe unsafe2;
        fc2 l = l();
        x30 x30Var = this.s;
        Throwable s = x30Var.s(l);
        if (x30Var.y()) {
            qw0 qw0Var = (qw0) x30Var.r;
            long j = qw0.v;
            loop0: while (true) {
                Object objectVolatile = cq.a.getObjectVolatile(qw0Var, j);
                m04 m04Var = e44.b;
                if (x92.j(objectVolatile, m04Var)) {
                    do {
                        unsafe = cq.a;
                        if (unsafe.compareAndSwapObject(qw0Var, qw0.v, m04Var, s)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(qw0Var, j) == m04Var);
                } else {
                    if (objectVolatile instanceof Throwable) {
                        return;
                    }
                    do {
                        unsafe2 = cq.a;
                        if (unsafe2.compareAndSwapObject(qw0Var, qw0.v, objectVolatile, (Object) null)) {
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(qw0Var, j) == objectVolatile);
                }
            }
        }
        x30Var.p(s);
        if (x30Var.y()) {
            return;
        }
        x30Var.q();
    }
}
