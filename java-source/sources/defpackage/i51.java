package defpackage;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class i51 extends d51 implements dr0 {
    public static final /* synthetic */ long u;
    public static final /* synthetic */ long v;
    public static final /* synthetic */ long w;
    public static final /* synthetic */ int x = 0;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = cq.a;
        w = unsafe.objectFieldOffset(i51.class.getDeclaredField("_queue$volatile"));
        u = unsafe.objectFieldOffset(i51.class.getDeclaredField("_delayed$volatile"));
        v = unsafe.objectFieldOffset(i51.class.getDeclaredField("_isCompleted$volatile"));
    }

    @Override // defpackage.th0
    public final void F(rh0 rh0Var, Runnable runnable) {
        O(runnable);
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x001b, code lost:
    
        r6 = r3;
        r13 = null;
     */
    @Override // defpackage.d51
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long M() {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i51.M():long");
    }

    public void O(Runnable runnable) {
        P();
        if (!Q(runnable)) {
            pp0.y.O(runnable);
            return;
        }
        Thread R = R();
        if (Thread.currentThread() != R) {
            LockSupport.unpark(R);
        }
    }

    public final void P() {
        g51 g51Var;
        h51 h51Var = (h51) cq.a.getObjectVolatile(this, u);
        if (h51Var == null || h51Var.b() == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (h51Var) {
                try {
                    g51[] g51VarArr = h51Var.a;
                    g51Var = null;
                    g51 g51Var2 = g51VarArr != null ? g51VarArr[0] : null;
                    if (g51Var2 != null) {
                        if (nanoTime - g51Var2.o >= 0 ? Q(g51Var2) : false) {
                            g51Var = h51Var.c(0);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (g51Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0074, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Q(java.lang.Runnable r10) {
        /*
            r9 = this;
        L0:
            sun.misc.Unsafe r0 = defpackage.cq.a
            long r6 = defpackage.i51.w
            java.lang.Object r4 = r0.getObjectVolatile(r9, r6)
            long r2 = defpackage.i51.v
            int r0 = r0.getIntVolatile(r9, r2)
            r8 = 1
            if (r0 != r8) goto L12
            goto L57
        L12:
            if (r4 != 0) goto L29
        L14:
            sun.misc.Unsafe r0 = defpackage.cq.a
            long r2 = defpackage.i51.w
            r4 = 0
            r1 = r9
            r5 = r10
            boolean r2 = r0.compareAndSwapObject(r1, r2, r4, r5)
            if (r2 == 0) goto L22
            goto L74
        L22:
            java.lang.Object r0 = r0.getObjectVolatile(r9, r6)
            if (r0 == 0) goto L14
            goto L0
        L29:
            boolean r0 = r4 instanceof defpackage.uu2
            if (r0 == 0) goto L53
            r0 = r4
            uu2 r0 = (defpackage.uu2) r0
            int r2 = r0.a(r10)
            if (r2 == 0) goto L74
            if (r2 == r8) goto L3c
            r0 = 2
            if (r2 == r0) goto L57
            goto L0
        L3c:
            uu2 r5 = r0.c()
        L40:
            sun.misc.Unsafe r0 = defpackage.cq.a
            long r2 = defpackage.i51.w
            r1 = r9
            boolean r2 = r0.compareAndSwapObject(r1, r2, r4, r5)
            if (r2 == 0) goto L4c
            goto L0
        L4c:
            java.lang.Object r0 = r0.getObjectVolatile(r9, r6)
            if (r0 == r4) goto L40
            goto L0
        L53:
            m04 r0 = defpackage.u42.k
            if (r4 != r0) goto L59
        L57:
            r0 = 0
            return r0
        L59:
            uu2 r5 = new uu2
            r0 = 8
            r5.<init>(r0, r8)
            r0 = r4
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r5.a(r0)
            r5.a(r10)
        L69:
            sun.misc.Unsafe r0 = defpackage.cq.a
            long r2 = defpackage.i51.w
            r1 = r9
            boolean r2 = r0.compareAndSwapObject(r1, r2, r4, r5)
            if (r2 == 0) goto L75
        L74:
            return r8
        L75:
            java.lang.Object r0 = r0.getObjectVolatile(r9, r6)
            if (r0 == r4) goto L69
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i51.Q(java.lang.Runnable):boolean");
    }

    public abstract Thread R();

    public final boolean S() {
        rp rpVar = this.s;
        if (rpVar != null ? rpVar.isEmpty() : true) {
            Unsafe unsafe = cq.a;
            h51 h51Var = (h51) unsafe.getObjectVolatile(this, u);
            if (h51Var != null && h51Var.b() != 0) {
                return false;
            }
            Object objectVolatile = unsafe.getObjectVolatile(this, w);
            if (objectVolatile != null) {
                if (objectVolatile instanceof uu2) {
                    long longVolatile = unsafe.getLongVolatile((uu2) objectVolatile, uu2.h);
                    return ((int) (1073741823 & longVolatile)) == ((int) ((longVolatile & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == u42.k) {
                }
            }
            return true;
        }
        return false;
    }

    public void T(long j, g51 g51Var) {
        pp0.y.U(j, g51Var);
    }

    public final void U(long j, g51 g51Var) {
        i51 i51Var;
        int b;
        Unsafe unsafe;
        Thread R;
        long j2 = u;
        Unsafe unsafe2 = cq.a;
        if (unsafe2.getIntVolatile(this, v) == 1) {
            i51Var = this;
            b = 1;
        } else {
            h51 h51Var = (h51) unsafe2.getObjectVolatile(this, j2);
            if (h51Var == null) {
                h51 h51Var2 = new h51();
                h51Var2.c = j;
                while (true) {
                    unsafe = cq.a;
                    i51Var = this;
                    if (!unsafe.compareAndSwapObject(i51Var, u, (Object) null, h51Var2) && unsafe.getObjectVolatile(i51Var, j2) == null) {
                        this = i51Var;
                    }
                }
                Object objectVolatile = unsafe.getObjectVolatile(i51Var, j2);
                objectVolatile.getClass();
                h51Var = (h51) objectVolatile;
                unsafe2 = unsafe;
            } else {
                i51Var = this;
            }
            b = g51Var.b(j, h51Var, i51Var);
        }
        if (b != 0) {
            if (b == 1) {
                i51Var.T(j, g51Var);
                return;
            } else {
                if (b == 2) {
                    return;
                }
                kp.w("unexpected result");
                return;
            }
        }
        h51 h51Var3 = (h51) unsafe2.getObjectVolatile(i51Var, j2);
        if (h51Var3 != null) {
            synchronized (h51Var3) {
                g51[] g51VarArr = h51Var3.a;
                r12 = g51VarArr != null ? g51VarArr[0] : null;
            }
        }
        if (r12 != g51Var || Thread.currentThread() == (R = i51Var.R())) {
            return;
        }
        LockSupport.unpark(R);
    }

    @Override // defpackage.dr0
    public final void j(long j, x30 x30Var) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            e51 e51Var = new e51(this, j2 + nanoTime, x30Var);
            U(nanoTime, e51Var);
            x30Var.x(new s30(e51Var, (byte) 1));
        }
    }

    @Override // defpackage.d51
    public void shutdown() {
        m04 m04Var;
        Unsafe unsafe;
        g51 c;
        tx4.a.set(null);
        cq.a.putIntVolatile(this, v, 1);
        m04 m04Var2 = u42.k;
        long j = w;
        loop0: while (true) {
            Object objectVolatile = cq.a.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                while (true) {
                    Unsafe unsafe2 = cq.a;
                    m04Var = m04Var2;
                    if (unsafe2.compareAndSwapObject(this, w, (Object) null, m04Var2)) {
                        break loop0;
                    } else if (unsafe2.getObjectVolatile(this, j) != null) {
                        break;
                    } else {
                        m04Var2 = m04Var;
                    }
                }
                m04Var2 = m04Var;
            } else {
                m04Var = m04Var2;
                if (objectVolatile instanceof uu2) {
                    ((uu2) objectVolatile).b();
                    break;
                }
                if (objectVolatile == m04Var) {
                    break;
                }
                uu2 uu2Var = new uu2(8, true);
                uu2Var.a((Runnable) objectVolatile);
                do {
                    unsafe = cq.a;
                    if (unsafe.compareAndSwapObject(this, w, objectVolatile, uu2Var)) {
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                m04Var2 = m04Var;
            }
        }
        while (M() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            h51 h51Var = (h51) cq.a.getObjectVolatile(this, u);
            if (h51Var == null) {
                return;
            }
            synchronized (h51Var) {
                c = h51Var.b() > 0 ? h51Var.c(0) : null;
            }
            if (c == null) {
                return;
            } else {
                T(nanoTime, c);
            }
        }
    }
}
