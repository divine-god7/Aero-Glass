package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class lb4 {
    public static final /* synthetic */ AtomicLongFieldUpdater q;
    public static final /* synthetic */ AtomicLongFieldUpdater r;
    public static final /* synthetic */ AtomicIntegerFieldUpdater s;
    public static final /* synthetic */ long t;
    public static final /* synthetic */ long u;
    public static final /* synthetic */ long v;
    private volatile /* synthetic */ int _availablePermits$volatile;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    public final int o;
    public final dj1 p;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = cq.a;
        u = unsafe.objectFieldOffset(lb4.class.getDeclaredField("head$volatile"));
        q = AtomicLongFieldUpdater.newUpdater(lb4.class, "deqIdx$volatile");
        v = unsafe.objectFieldOffset(lb4.class.getDeclaredField("tail$volatile"));
        r = AtomicLongFieldUpdater.newUpdater(lb4.class, "enqIdx$volatile");
        s = AtomicIntegerFieldUpdater.newUpdater(lb4.class, "_availablePermits$volatile");
        t = unsafe.objectFieldOffset(lb4.class.getDeclaredField("_availablePermits$volatile"));
    }

    public lb4(int i) {
        this.o = i;
        if (i <= 0) {
            k64.a(ru3.j(i, "Semaphore should have at least 1 permit, but had "));
            throw null;
        }
        if (i < 0) {
            k64.a(ru3.j(i, "The number of acquired permits should be in 0.."));
            throw null;
        }
        ob4 ob4Var = new ob4(0L, null, 2);
        this.head$volatile = ob4Var;
        this.tail$volatile = ob4Var;
        this._availablePermits$volatile = i;
        this.p = new dj1((Object) this, (byte) 2);
    }

    public final boolean a(c95 c95Var) {
        Object t2;
        Unsafe unsafe;
        lb4 lb4Var = this;
        Unsafe unsafe2 = cq.a;
        long j = v;
        ob4 ob4Var = (ob4) unsafe2.getObjectVolatile(lb4Var, j);
        long andIncrement = r.getAndIncrement(lb4Var);
        jb4 jb4Var = jb4.v;
        long j2 = andIncrement / nb4.f;
        loop0: while (true) {
            t2 = u42.t(ob4Var, j2, jb4Var);
            if (w70.M(t2)) {
                break;
            }
            u94 J = w70.J(t2);
            while (true) {
                u94 u94Var = (u94) cq.a.getObjectVolatile(lb4Var, j);
                if (u94Var.s >= J.s) {
                    lb4Var = this;
                    break loop0;
                }
                if (!J.j()) {
                    break;
                }
                do {
                    unsafe = cq.a;
                    lb4Var = this;
                    if (unsafe.compareAndSwapObject(lb4Var, v, u94Var, J)) {
                        if (u94Var.f()) {
                            u94Var.e();
                        }
                    }
                } while (unsafe.getObjectVolatile(lb4Var, j) == u94Var);
                if (J.f()) {
                    J.e();
                }
            }
            lb4Var = this;
        }
        ob4 ob4Var2 = (ob4) w70.J(t2);
        AtomicReferenceArray atomicReferenceArray = ob4Var2.v;
        int i = (int) (andIncrement % nb4.f);
        while (!atomicReferenceArray.compareAndSet(i, null, c95Var)) {
            if (atomicReferenceArray.get(i) != null) {
                m04 m04Var = nb4.b;
                m04 m04Var2 = nb4.c;
                while (!atomicReferenceArray.compareAndSet(i, m04Var, m04Var2)) {
                    if (atomicReferenceArray.get(i) != m04Var) {
                        return false;
                    }
                }
                ((w30) c95Var).i(t45.a, lb4Var.p);
                return true;
            }
        }
        c95Var.a(ob4Var2, i);
        return true;
    }

    public final void c() {
        Unsafe unsafe;
        long j;
        int intVolatile;
        int i;
        Object t2;
        boolean z;
        Unsafe unsafe2;
        do {
            int andIncrement = s.getAndIncrement(this);
            int i2 = this.o;
            if (andIncrement >= i2) {
                do {
                    unsafe = cq.a;
                    j = t;
                    intVolatile = unsafe.getIntVolatile(this, j);
                    i = this.o;
                    if (intVolatile <= i) {
                        break;
                    }
                } while (!unsafe.compareAndSwapInt(this, j, intVolatile, i));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i2).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            Unsafe unsafe3 = cq.a;
            long j2 = u;
            ob4 ob4Var = (ob4) unsafe3.getObjectVolatile(this, j2);
            long andIncrement2 = q.getAndIncrement(this);
            long j3 = andIncrement2 / nb4.f;
            kb4 kb4Var = kb4.v;
            while (true) {
                t2 = u42.t(ob4Var, j3, kb4Var);
                if (w70.M(t2)) {
                    break;
                }
                u94 J = w70.J(t2);
                while (true) {
                    u94 u94Var = (u94) cq.a.getObjectVolatile(this, j2);
                    if (u94Var.s >= J.s) {
                        break;
                    }
                    if (!J.j()) {
                        break;
                    }
                    do {
                        unsafe2 = cq.a;
                        if (unsafe2.compareAndSwapObject(this, u, u94Var, J)) {
                            if (u94Var.f()) {
                                u94Var.e();
                            }
                        }
                    } while (unsafe2.getObjectVolatile(this, j2) == u94Var);
                    if (J.f()) {
                        J.e();
                    }
                }
            }
            ob4 ob4Var2 = (ob4) w70.J(t2);
            AtomicReferenceArray atomicReferenceArray = ob4Var2.v;
            ob4Var2.a();
            z = false;
            if (ob4Var2.s <= j3) {
                int i3 = (int) (andIncrement2 % nb4.f);
                Object andSet = atomicReferenceArray.getAndSet(i3, nb4.b);
                if (andSet == null) {
                    int i4 = nb4.a;
                    for (int i5 = 0; i5 < i4; i5++) {
                        if (atomicReferenceArray.get(i3) == nb4.c) {
                            z = true;
                            break;
                        }
                    }
                    m04 m04Var = nb4.b;
                    m04 m04Var2 = nb4.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i3, m04Var, m04Var2)) {
                            if (atomicReferenceArray.get(i3) != m04Var) {
                                break;
                            }
                        } else {
                            z = true;
                            break;
                        }
                    }
                    z = !z;
                } else if (andSet != nb4.e) {
                    boolean z2 = andSet instanceof w30;
                    t45 t45Var = t45.a;
                    if (!z2) {
                        if (!(andSet instanceof x94)) {
                            kp.l(andSet, "unexpected: ");
                            return;
                        }
                        if (((x94) andSet).g(this, t45Var) != 0) {
                        }
                        z = true;
                        break;
                        break;
                    }
                    w30 w30Var = (w30) andSet;
                    m04 o = w30Var.o(t45Var, this.p);
                    if (o != null) {
                        w30Var.F(o);
                        z = true;
                        break;
                        break;
                    }
                }
            }
        } while (!z);
    }
}
