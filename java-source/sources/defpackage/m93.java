package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class m93 extends lb4 implements k93 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater w = AtomicReferenceFieldUpdater.newUpdater(m93.class, Object.class, "owner$volatile");
    public static final /* synthetic */ long x = cq.a.objectFieldOffset(m93.class.getDeclaredField("owner$volatile"));
    private volatile /* synthetic */ Object owner$volatile;

    public m93() {
        super(1);
        this.owner$volatile = n63.d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0022, code lost:
    
        r5 = defpackage.m93.w;
        r2 = r0.p;
        r5.set(r2, null);
        r5 = r0.o;
        r5.C(r1, r5.q, new defpackage.fr1(new defpackage.iz1(r2, r0, 19), 2));
     */
    @Override // defpackage.k93
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.ne0 r6) {
        /*
            r5 = this;
            boolean r0 = r5.f()
            t45 r1 = defpackage.t45.a
            if (r0 == 0) goto L9
            goto L52
        L9:
            ne0 r6 = defpackage.n63.E(r6)
            x30 r6 = defpackage.b33.I(r6)
            l93 r0 = new l93     // Catch: java.lang.Throwable -> L53
            r0.<init>(r5, r6)     // Catch: java.lang.Throwable -> L53
        L16:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = defpackage.lb4.s     // Catch: java.lang.Throwable -> L53
            int r2 = r2.getAndDecrement(r5)     // Catch: java.lang.Throwable -> L53
            int r3 = r5.o     // Catch: java.lang.Throwable -> L53
            if (r2 > r3) goto L16
            if (r2 <= 0) goto L3f
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = defpackage.m93.w     // Catch: java.lang.Throwable -> L53
            m93 r2 = r0.p     // Catch: java.lang.Throwable -> L53
            r3 = 0
            r5.set(r2, r3)     // Catch: java.lang.Throwable -> L53
            x30 r5 = r0.o     // Catch: java.lang.Throwable -> L53
            iz1 r3 = new iz1     // Catch: java.lang.Throwable -> L53
            r4 = 19
            r3.<init>(r2, r0, r4)     // Catch: java.lang.Throwable -> L53
            int r0 = r5.q     // Catch: java.lang.Throwable -> L53
            fr1 r2 = new fr1     // Catch: java.lang.Throwable -> L53
            r4 = 2
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L53
            r5.C(r1, r0, r2)     // Catch: java.lang.Throwable -> L53
            goto L45
        L3f:
            boolean r2 = r5.a(r0)     // Catch: java.lang.Throwable -> L53
            if (r2 == 0) goto L16
        L45:
            java.lang.Object r5 = r6.t()
            bi0 r6 = defpackage.bi0.o
            if (r5 != r6) goto L4e
            goto L4f
        L4e:
            r5 = r1
        L4f:
            if (r5 != r6) goto L52
            return r5
        L52:
            return r1
        L53:
            r5 = move-exception
            r6.B()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m93.b(ne0):java.lang.Object");
    }

    public final boolean d() {
        return Math.max(cq.a.getIntVolatile(this, lb4.t), 0) == 0;
    }

    @Override // defpackage.k93
    public final void e(Object obj) {
        while (this.d()) {
            Unsafe unsafe = cq.a;
            long j = x;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            m04 m04Var = n63.d;
            if (objectVolatile != m04Var) {
                if (objectVolatile != obj && obj != null) {
                    kp.j("This mutex is locked by ", objectVolatile, ", but ", obj, " is expected");
                    return;
                }
                while (true) {
                    m93 m93Var = this;
                    if (cq.a.compareAndSwapObject(m93Var, x, objectVolatile, m04Var)) {
                        m93Var.c();
                        return;
                    } else {
                        if (cq.a.getObjectVolatile(m93Var, j) != objectVolatile) {
                            this = m93Var;
                            break;
                        }
                        this = m93Var;
                    }
                }
            }
        }
        kp.w("This mutex is not locked");
    }

    public final boolean f() {
        m93 m93Var;
        while (true) {
            Unsafe unsafe = cq.a;
            long j = lb4.t;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile > this.o) {
                while (true) {
                    Unsafe unsafe2 = cq.a;
                    long j2 = lb4.t;
                    int intVolatile2 = unsafe2.getIntVolatile(this, j2);
                    int i = this.o;
                    if (intVolatile2 <= i) {
                        m93Var = this;
                        break;
                    }
                    m93 m93Var2 = this;
                    m93Var = m93Var2;
                    if (unsafe2.compareAndSwapInt(m93Var2, j2, intVolatile2, i)) {
                        break;
                    }
                    this = m93Var;
                }
            } else {
                m93Var = this;
                if (intVolatile <= 0) {
                    return false;
                }
                if (unsafe.compareAndSwapInt(m93Var, j, intVolatile, intVolatile - 1)) {
                    unsafe.putObjectVolatile(m93Var, x, (Object) null);
                    return true;
                }
            }
            this = m93Var;
        }
    }

    public final String toString() {
        return "Mutex@" + kp0.G(this) + "[isLocked=" + d() + ",owner=" + cq.a.getObjectVolatile(this, x) + ']';
    }
}
