package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class xh0 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater w = AtomicIntegerFieldUpdater.newUpdater(xh0.class, "workerCtl$volatile");
    public static final /* synthetic */ long x = cq.a.objectFieldOffset(xh0.class.getDeclaredField("workerCtl$volatile"));
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    public final mg5 o;
    public final ez3 p;
    public yh0 q;
    public long r;
    public long s;
    public int t;
    public boolean u;
    public final /* synthetic */ zh0 v;
    private volatile /* synthetic */ int workerCtl$volatile;

    public xh0(zh0 zh0Var, int i) {
        this.v = zh0Var;
        setDaemon(true);
        setContextClassLoader(zh0.class.getClassLoader());
        this.o = new mg5();
        this.p = new ez3();
        this.q = yh0.r;
        this.nextParkedWorker = zh0.y;
        int nanoTime = (int) System.nanoTime();
        this.t = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final ks4 a(boolean z) {
        ks4 e;
        ks4 e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        yh0 yh0Var = this.q;
        zh0 zh0Var = this.v;
        ks4 ks4Var = null;
        mg5 mg5Var = this.o;
        yh0 yh0Var2 = yh0.o;
        if (yh0Var != yh0Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = zh0.w;
            do {
                j = atomicLongFieldUpdater.get(zh0Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    mg5Var.getClass();
                    long j2 = mg5.f;
                    loop1: while (true) {
                        unsafe = cq.a;
                        ks4 ks4Var2 = (ks4) unsafe.getObjectVolatile(mg5Var, j2);
                        if (ks4Var2 != null && ks4Var2.p) {
                            do {
                                unsafe2 = cq.a;
                                if (unsafe2.compareAndSwapObject(mg5Var, mg5.f, ks4Var2, (Object) null)) {
                                    ks4Var = ks4Var2;
                                    break loop1;
                                }
                            } while (unsafe2.getObjectVolatile(mg5Var, j2) == ks4Var2);
                        }
                    }
                    int intVolatile = unsafe.getIntVolatile(mg5Var, mg5.e);
                    int intVolatile2 = unsafe.getIntVolatile(mg5Var, mg5.g);
                    while (true) {
                        if (intVolatile == intVolatile2 || cq.a.getIntVolatile(mg5Var, mg5.d) == 0) {
                            break;
                        }
                        intVolatile2--;
                        ks4 d = mg5Var.d(intVolatile2, true);
                        if (d != null) {
                            ks4Var = d;
                            break;
                        }
                    }
                    if (ks4Var != null) {
                        return ks4Var;
                    }
                    ks4 ks4Var3 = (ks4) zh0Var.t.c();
                    return ks4Var3 == null ? i(1) : ks4Var3;
                }
            } while (!zh0.w.compareAndSet(zh0Var, j, j - 4398046511104L));
            this.q = yh0Var2;
        }
        if (z) {
            boolean z2 = d(zh0Var.o * 2) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            mg5Var.getClass();
            ks4 ks4Var4 = (ks4) cq.a.getAndSetObject(mg5Var, mg5.f, (Object) null);
            if (ks4Var4 == null) {
                ks4Var4 = mg5Var.c();
            }
            if (ks4Var4 != null) {
                return ks4Var4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            ks4 e3 = e();
            if (e3 != null) {
                return e3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.t;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.t = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i6 & i5 : (Integer.MAX_VALUE & i5) % i;
    }

    public final ks4 e() {
        int d = d(2);
        zh0 zh0Var = this.v;
        ts1 ts1Var = zh0Var.t;
        ts1 ts1Var2 = zh0Var.s;
        if (d == 0) {
            ks4 ks4Var = (ks4) ts1Var2.c();
            return ks4Var != null ? ks4Var : (ks4) ts1Var.c();
        }
        ks4 ks4Var2 = (ks4) ts1Var.c();
        return ks4Var2 != null ? ks4Var2 : (ks4) ts1Var2.c();
    }

    public final void f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.v.r);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(yh0 yh0Var) {
        yh0 yh0Var2 = this.q;
        boolean z = yh0Var2 == yh0.o;
        if (z) {
            zh0.w.addAndGet(this.v, 4398046511104L);
        }
        if (yh0Var2 != yh0Var) {
            this.q = yh0Var;
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0072, code lost:
    
        r7 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.ks4 i(int r29) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh0.i(int):ks4");
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh0.run():void");
    }
}
