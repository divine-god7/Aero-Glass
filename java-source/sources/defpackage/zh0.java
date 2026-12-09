package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class zh0 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater v = AtomicLongFieldUpdater.newUpdater(zh0.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater w = AtomicLongFieldUpdater.newUpdater(zh0.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater x = AtomicIntegerFieldUpdater.newUpdater(zh0.class, "_isTerminated$volatile");
    public static final m04 y = new m04((Object) "NOT_IN_STACK", (byte) 23);
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;
    public final int o;
    public final int p;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;
    public final long q;
    public final String r;
    public final ts1 s;
    public final ts1 t;
    public final r14 u;

    public zh0(int i, int i2, long j, String str) {
        this.o = i;
        this.p = i2;
        this.q = j;
        this.r = str;
        if (i < 1) {
            k64.a(ru3.k(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            k64.a(ru3.i(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            k64.a(ru3.k(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            k64.b("Idle worker keep alive time ", j, " must be positive");
            throw null;
        }
        this.s = new ts1();
        this.t = new ts1();
        this.u = new r14((i + 1) * 2);
        this.controlState$volatile = i << 42;
    }

    public static /* synthetic */ void f(zh0 zh0Var, Runnable runnable, int i) {
        zh0Var.e(runnable, false, (i & 4) == 0);
    }

    public final int b() {
        synchronized (this.u) {
            try {
                if (x.get(this) == 1) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = w;
                long j = atomicLongFieldUpdater.get(this);
                int i = (int) (j & 2097151);
                int i2 = i - ((int) ((j & 4398044413952L) >> 21));
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= this.o) {
                    return 0;
                }
                if (i >= this.p) {
                    return 0;
                }
                int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i3 <= 0 || this.u.b(i3) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                xh0 xh0Var = new xh0(this, i3);
                this.u.c(i3, xh0Var);
                if (i3 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i4 = i2 + 1;
                xh0Var.start();
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x009f, code lost:
    
        if (r1 == null) goto L43;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void close() {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zh0.close():void");
    }

    public final void e(Runnable runnable, boolean z, boolean z2) {
        ks4 os4Var;
        yh0 yh0Var;
        ps4.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof ks4) {
            os4Var = (ks4) runnable;
            os4Var.o = nanoTime;
            os4Var.p = z;
        } else {
            os4Var = new os4(runnable, nanoTime, z);
        }
        boolean z3 = os4Var.p;
        AtomicLongFieldUpdater atomicLongFieldUpdater = w;
        long addAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        xh0 xh0Var = currentThread instanceof xh0 ? (xh0) currentThread : null;
        if (xh0Var == null || xh0Var.v != this) {
            xh0Var = null;
        }
        if (xh0Var != null && (yh0Var = xh0Var.q) != yh0.s && (os4Var.p || yh0Var != yh0.p)) {
            xh0Var.u = true;
            mg5 mg5Var = xh0Var.o;
            if (z2) {
                os4Var = mg5Var.a(os4Var);
            } else {
                mg5Var.getClass();
                ks4 ks4Var = (ks4) cq.a.getAndSetObject(mg5Var, mg5.f, os4Var);
                os4Var = ks4Var == null ? null : mg5Var.a(ks4Var);
            }
        }
        if (os4Var != null) {
            if (!(os4Var.p ? this.t.a(os4Var) : this.s.a(os4Var))) {
                throw new RejectedExecutionException(ru3.q(new StringBuilder(), this.r, " was terminated"));
            }
        }
        if (z3) {
            if (l() || k(addAndGet)) {
                return;
            }
            l();
            return;
        }
        if (l() || k(atomicLongFieldUpdater.get(this))) {
            return;
        }
        l();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        f(this, runnable, 6);
    }

    public final void j(xh0 xh0Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = v;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = xh0Var.c();
                    while (true) {
                        if (c == y) {
                            i3 = -1;
                            break;
                        }
                        if (c == null) {
                            i3 = 0;
                            break;
                        }
                        xh0 xh0Var2 = (xh0) c;
                        int b = xh0Var2.b();
                        if (b != 0) {
                            i3 = b;
                            break;
                        }
                        c = xh0Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                long j3 = j2 | i3;
                zh0 zh0Var = this;
                if (atomicLongFieldUpdater.compareAndSet(zh0Var, j, j3)) {
                    return;
                } else {
                    this = zh0Var;
                }
            }
        }
    }

    public final boolean k(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.o;
        if (i < i2) {
            int b = b();
            if (b == 1 && i2 > 1) {
                b();
            }
            if (b > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean l() {
        zh0 zh0Var;
        m04 m04Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = v;
            long j = atomicLongFieldUpdater.get(this);
            xh0 xh0Var = (xh0) this.u.b((int) (2097151 & j));
            if (xh0Var == null) {
                xh0Var = null;
                zh0Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = xh0Var.c();
                while (true) {
                    m04Var = y;
                    if (c == m04Var) {
                        i = -1;
                        break;
                    }
                    if (c == null) {
                        i = 0;
                        break;
                    }
                    xh0 xh0Var2 = (xh0) c;
                    i = xh0Var2.b();
                    if (i != 0) {
                        break;
                    }
                    c = xh0Var2.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (i >= 0) {
                    zh0 zh0Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(zh0Var2, j, j2 | i);
                    zh0Var = zh0Var2;
                    if (compareAndSet) {
                        xh0Var.g(m04Var);
                    }
                    this = zh0Var;
                } else {
                    continue;
                }
            }
            if (xh0Var == null) {
                return false;
            }
            if (xh0.w.compareAndSet(xh0Var, -1, 0)) {
                LockSupport.unpark(xh0Var);
                return true;
            }
            this = zh0Var;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        r14 r14Var = this.u;
        int a = r14Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            xh0 xh0Var = (xh0) r14Var.b(i6);
            if (xh0Var != null) {
                mg5 mg5Var = xh0Var.o;
                mg5Var.getClass();
                Object objectVolatile = cq.a.getObjectVolatile(mg5Var, mg5.f);
                int b = mg5Var.b();
                if (objectVolatile != null) {
                    b++;
                }
                int ordinal = xh0Var.q.ordinal();
                if (ordinal == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(b);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (ordinal == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(b);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (ordinal == 2) {
                    i3++;
                } else if (ordinal == 3) {
                    i4++;
                    if (b > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(b);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (ordinal != 4) {
                        kp.r();
                        return null;
                    }
                    i5++;
                }
            }
        }
        long j = w.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.r);
        sb4.append('@');
        sb4.append(kp0.G(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.o;
        sb4.append(i7);
        sb4.append(", max = ");
        sb4.append(this.p);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i);
        sb4.append(", blocking = ");
        sb4.append(i2);
        sb4.append(", parked = ");
        sb4.append(i3);
        sb4.append(", dormant = ");
        sb4.append(i4);
        sb4.append(", terminated = ");
        sb4.append(i5);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.s.b());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.t.b());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i7 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
