package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class i10 implements v40 {
    public static final /* synthetic */ long A;
    public static final /* synthetic */ long B;
    public static final /* synthetic */ long C;
    public static final /* synthetic */ long D;
    public static final /* synthetic */ long E;
    public static final /* synthetic */ AtomicLongFieldUpdater p = AtomicLongFieldUpdater.newUpdater(i10.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater q;
    public static final /* synthetic */ AtomicLongFieldUpdater r;
    public static final /* synthetic */ AtomicLongFieldUpdater s;
    public static final /* synthetic */ AtomicReferenceFieldUpdater t;
    public static final /* synthetic */ AtomicReferenceFieldUpdater u;
    public static final /* synthetic */ AtomicReferenceFieldUpdater v;
    public static final /* synthetic */ long w;
    public static final /* synthetic */ long x;
    public static final /* synthetic */ long y;
    public static final /* synthetic */ long z;
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    public final int o;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    static {
        Unsafe unsafe = cq.a;
        E = unsafe.objectFieldOffset(i10.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        q = AtomicLongFieldUpdater.newUpdater(i10.class, "receivers$volatile");
        C = unsafe.objectFieldOffset(i10.class.getDeclaredField("receivers$volatile"));
        r = AtomicLongFieldUpdater.newUpdater(i10.class, "bufferEnd$volatile");
        x = unsafe.objectFieldOffset(i10.class.getDeclaredField("bufferEnd$volatile"));
        s = AtomicLongFieldUpdater.newUpdater(i10.class, "completedExpandBuffersAndPauseFlag$volatile");
        A = unsafe.objectFieldOffset(i10.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        t = AtomicReferenceFieldUpdater.newUpdater(i10.class, Object.class, "sendSegment$volatile");
        D = unsafe.objectFieldOffset(i10.class.getDeclaredField("sendSegment$volatile"));
        u = AtomicReferenceFieldUpdater.newUpdater(i10.class, Object.class, "receiveSegment$volatile");
        B = unsafe.objectFieldOffset(i10.class.getDeclaredField("receiveSegment$volatile"));
        v = AtomicReferenceFieldUpdater.newUpdater(i10.class, Object.class, "bufferEndSegment$volatile");
        y = unsafe.objectFieldOffset(i10.class.getDeclaredField("bufferEndSegment$volatile"));
        w = unsafe.objectFieldOffset(i10.class.getDeclaredField("_closeCause$volatile"));
        z = unsafe.objectFieldOffset(i10.class.getDeclaredField("closeHandler$volatile"));
    }

    public i10(int i) {
        this.o = i;
        if (i < 0) {
            k64.a(ru3.k(i, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        i50 i50Var = k10.a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = k();
        i50 i50Var2 = new i50(0L, null, this, 3);
        this.sendSegment$volatile = i50Var2;
        this.receiveSegment$volatile = i50Var2;
        if (B()) {
            i50Var2 = k10.a;
            i50Var2.getClass();
        }
        this.bufferEndSegment$volatile = i50Var2;
        this._closeCause$volatile = k10.s;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object F(defpackage.i10 r13, defpackage.pe0 r14) {
        /*
            boolean r0 = r14 instanceof defpackage.g10
            if (r0 == 0) goto L14
            r0 = r14
            g10 r0 = (defpackage.g10) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.t = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            g10 r0 = new g10
            r0.<init>(r13, r14)
            goto L12
        L1a:
            java.lang.Object r14 = r6.r
            int r0 = r6.t
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L32
            if (r0 != r2) goto L2c
            defpackage.u42.R(r14)
            h50 r14 = (defpackage.h50) r14
            java.lang.Object r13 = r14.a
            return r13
        L2c:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r13)
            return r1
        L32:
            defpackage.u42.R(r14)
            if (r13 == 0) goto La9
            sun.misc.Unsafe r14 = defpackage.cq.a
            long r3 = defpackage.i10.B
            java.lang.Object r14 = r14.getObjectVolatile(r13, r3)
            i50 r14 = (defpackage.i50) r14
        L41:
            boolean r0 = r13.x()
            if (r0 == 0) goto L51
            java.lang.Throwable r13 = r13.l()
            f50 r14 = new f50
            r14.<init>(r13)
            return r14
        L51:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = defpackage.i10.q
            long r4 = r0.getAndIncrement(r13)
            int r0 = defpackage.k10.b
            long r7 = (long) r0
            long r9 = r4 / r7
            long r7 = r4 % r7
            int r3 = (int) r7
            long r7 = r14.s
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 == 0) goto L6e
            i50 r0 = r13.i(r9, r14)
            if (r0 != 0) goto L6c
            goto L41
        L6c:
            r8 = r0
            goto L6f
        L6e:
            r8 = r14
        L6f:
            r12 = 0
            r7 = r13
            r9 = r3
            r10 = r4
            java.lang.Object r13 = r7.K(r8, r9, r10, r12)
            m04 r14 = defpackage.k10.m
            if (r13 == r14) goto La3
            m04 r14 = defpackage.k10.o
            if (r13 != r14) goto L8d
            long r13 = r7.r()
            int r13 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r13 >= 0) goto L8a
            r8.a()
        L8a:
            r13 = r7
            r14 = r8
            goto L41
        L8d:
            m04 r14 = defpackage.k10.n
            if (r13 != r14) goto L9f
            r6.t = r2
            r1 = r7
            r2 = r8
            java.lang.Object r13 = r1.G(r2, r3, r4, r6)
            bi0 r14 = defpackage.bi0.o
            if (r13 != r14) goto L9e
            return r14
        L9e:
            return r13
        L9f:
            r8.a()
            return r13
        La3:
            java.lang.String r13 = "unexpected"
            defpackage.kp.w(r13)
            return r1
        La9:
            defpackage.kp.x()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i10.F(i10, pe0):java.lang.Object");
    }

    public boolean A() {
        return false;
    }

    public final boolean B() {
        long k = k();
        return k == 0 || k == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void C(long r5, defpackage.i50 r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.s
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            wc0 r0 = r7.c()
            i50 r0 = (defpackage.i50) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.d()
            if (r5 == 0) goto L22
            wc0 r5 = r7.c()
            i50 r5 = (defpackage.i50) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            sun.misc.Unsafe r5 = defpackage.cq.a
            long r0 = defpackage.i10.y
            java.lang.Object r5 = r5.getObjectVolatile(r4, r0)
            u94 r5 = (defpackage.u94) r5
            long r0 = r5.s
            long r2 = r7.s
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 < 0) goto L35
            goto L4b
        L35:
            boolean r6 = r7.j()
            if (r6 != 0) goto L3c
            goto L11
        L3c:
            boolean r6 = defpackage.ge.s(r4, r5, r7)
            if (r6 == 0) goto L4c
            boolean r4 = r5.f()
            if (r4 == 0) goto L4b
            r5.e()
        L4b:
            return
        L4c:
            boolean r5 = r7.f()
            if (r5 == 0) goto L22
            r7.e()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i10.C(long, i50):void");
    }

    public final Object D(ne0 ne0Var, Object obj) {
        x30 x30Var = new x30(1, n63.E(ne0Var));
        x30Var.u();
        x30Var.h(new k24(q()));
        Object t2 = x30Var.t();
        return t2 == bi0.o ? t2 : t45.a;
    }

    public final void E(Object obj, x30 x30Var) {
        x30Var.h(new k24(q()));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object G(defpackage.i50 r10, int r11, long r12, defpackage.pe0 r14) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i10.G(i50, int, long, pe0):java.lang.Object");
    }

    public final void H(c95 c95Var, boolean z2) {
        if (c95Var instanceof w30) {
            ((ne0) c95Var).h(new k24(z2 ? o() : q()));
            return;
        }
        if (c95Var instanceof by3) {
            ((by3) c95Var).o.h(new h50(new f50(l())));
            return;
        }
        if (!(c95Var instanceof d10)) {
            if (c95Var instanceof x94) {
                ((x94) c95Var).g(this, k10.l);
                return;
            } else {
                kp.l(c95Var, "Unexpected waiter: ");
                return;
            }
        }
        d10 d10Var = (d10) c95Var;
        x30 x30Var = d10Var.p;
        x30Var.getClass();
        d10Var.p = null;
        d10Var.o = k10.l;
        Throwable l = d10Var.q.l();
        if (l == null) {
            x30Var.h(Boolean.FALSE);
        } else {
            x30Var.h(new k24(l));
        }
    }

    public final boolean I(Object obj, Object obj2) {
        if (obj instanceof x94) {
            return ((x94) obj).g(this, obj2) == 0;
        }
        if (obj instanceof by3) {
            x30 x30Var = ((by3) obj).o;
            h50 h50Var = new h50(obj2);
            i50 i50Var = k10.a;
            m04 o = x30Var.o(h50Var, null);
            if (o == null) {
                return false;
            }
            x30Var.F(o);
            return true;
        }
        if (!(obj instanceof d10)) {
            if (!(obj instanceof w30)) {
                kp.l(obj, "Unexpected receiver type: ");
                return false;
            }
            w30 w30Var = (w30) obj;
            i50 i50Var2 = k10.a;
            m04 o2 = w30Var.o(obj2, null);
            if (o2 == null) {
                return false;
            }
            w30Var.F(o2);
            return true;
        }
        d10 d10Var = (d10) obj;
        x30 x30Var2 = d10Var.p;
        x30Var2.getClass();
        d10Var.p = null;
        d10Var.o = obj2;
        Boolean bool = Boolean.TRUE;
        d10Var.q.getClass();
        i50 i50Var3 = k10.a;
        m04 o3 = x30Var2.o(bool, null);
        if (o3 == null) {
            return false;
        }
        x30Var2.F(o3);
        return true;
    }

    public final boolean J(Object obj, i50 i50Var, int i) {
        l35 l35Var;
        boolean z2 = obj instanceof w30;
        t45 t45Var = t45.a;
        if (z2) {
            w30 w30Var = (w30) obj;
            i50 i50Var2 = k10.a;
            m04 o = w30Var.o(t45Var, null);
            if (o == null) {
                return false;
            }
            w30Var.F(o);
            return true;
        }
        if (!(obj instanceof x94)) {
            kp.l(obj, "Unexpected waiter: ");
            return false;
        }
        int g = ((x94) obj).g(this, t45Var);
        l35 l35Var2 = l35.o;
        l35 l35Var3 = l35.p;
        if (g == 0) {
            l35Var = l35Var2;
        } else if (g == 1) {
            l35Var = l35Var3;
        } else if (g == 2) {
            l35Var = l35.q;
        } else {
            if (g != 3) {
                throw new IllegalStateException(("Unexpected internal result: " + g).toString());
            }
            l35Var = l35.r;
        }
        if (l35Var == l35Var3) {
            i50Var.n(i, null);
        }
        return l35Var == l35Var2;
    }

    public final Object K(i50 i50Var, int i, long j, Object obj) {
        Object l = i50Var.l(i);
        AtomicReferenceArray atomicReferenceArray = i50Var.w;
        long j2 = E;
        if (l == null) {
            if (j >= (cq.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return k10.n;
                }
                if (i50Var.k(i, l, obj)) {
                    h();
                    return k10.m;
                }
            }
        } else if (l == k10.d && i50Var.k(i, l, k10.i)) {
            h();
            Object obj2 = atomicReferenceArray.get(i * 2);
            i50Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = i50Var.l(i);
            if (l2 == null || l2 == k10.e) {
                if (j < (cq.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                    if (i50Var.k(i, l2, k10.h)) {
                        h();
                        return k10.o;
                    }
                } else {
                    if (obj == null) {
                        return k10.n;
                    }
                    if (i50Var.k(i, l2, obj)) {
                        h();
                        return k10.m;
                    }
                }
            } else if (l2 != k10.d) {
                m04 m04Var = k10.j;
                if (l2 == m04Var) {
                    return k10.o;
                }
                if (l2 == k10.h) {
                    return k10.o;
                }
                if (l2 == k10.l) {
                    h();
                    return k10.o;
                }
                if (l2 != k10.g && i50Var.k(i, l2, k10.f)) {
                    boolean z2 = l2 instanceof d95;
                    if (z2) {
                        l2 = ((d95) l2).a;
                    }
                    if (J(l2, i50Var, i)) {
                        i50Var.o(i, k10.i);
                        h();
                        Object obj3 = atomicReferenceArray.get(i * 2);
                        i50Var.n(i, null);
                        return obj3;
                    }
                    i50Var.o(i, m04Var);
                    i50Var.i();
                    if (z2) {
                        h();
                    }
                    return k10.o;
                }
            } else if (i50Var.k(i, l2, k10.i)) {
                h();
                Object obj4 = atomicReferenceArray.get(i * 2);
                i50Var.n(i, null);
                return obj4;
            }
        }
    }

    public final int L(i50 i50Var, int i, Object obj, long j, Object obj2, boolean z2) {
        i50Var.n(i, obj);
        if (z2) {
            return M(i50Var, i, obj, j, obj2, z2);
        }
        Object l = i50Var.l(i);
        if (l == null) {
            if (b(j)) {
                if (i50Var.k(i, null, k10.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (i50Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof c95) {
            i50Var.n(i, null);
            if (I(l, obj)) {
                i50Var.o(i, k10.i);
                return 0;
            }
            m04 m04Var = k10.k;
            if (i50Var.w.getAndSet((i * 2) + 1, m04Var) == m04Var) {
                return 5;
            }
            i50Var.m(i, true);
            return 5;
        }
        return M(i50Var, i, obj, j, obj2, z2);
    }

    public final int M(i50 i50Var, int i, Object obj, long j, Object obj2, boolean z2) {
        while (true) {
            Object l = i50Var.l(i);
            if (l == null) {
                if (!b(j) || z2) {
                    if (z2) {
                        if (i50Var.k(i, null, k10.j)) {
                            i50Var.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (i50Var.k(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (i50Var.k(i, null, k10.d)) {
                    break;
                }
            } else {
                if (l != k10.e) {
                    m04 m04Var = k10.k;
                    if (l == m04Var) {
                        i50Var.n(i, null);
                        return 5;
                    }
                    if (l == k10.h) {
                        i50Var.n(i, null);
                        return 5;
                    }
                    if (l == k10.l) {
                        i50Var.n(i, null);
                        y();
                        return 4;
                    }
                    i50Var.n(i, null);
                    if (l instanceof d95) {
                        l = ((d95) l).a;
                    }
                    if (I(l, obj)) {
                        i50Var.o(i, k10.i);
                        return 0;
                    }
                    if (i50Var.w.getAndSet((i * 2) + 1, m04Var) != m04Var) {
                        i50Var.m(i, true);
                    }
                    return 5;
                }
                if (i50Var.k(i, l, k10.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void N(long j) {
        i10 i10Var = this;
        if (i10Var.B()) {
            return;
        }
        while (i10Var.k() <= j) {
            i10Var = this;
        }
        int i = k10.c;
        int i2 = 0;
        while (true) {
            long j2 = A;
            if (i2 < i) {
                long k = i10Var.k();
                if (k == (cq.a.getLongVolatile(i10Var, j2) & 4611686018427387903L) && k == i10Var.k()) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    Unsafe unsafe = cq.a;
                    long longVolatile = unsafe.getLongVolatile(i10Var, j2);
                    if (unsafe.compareAndSwapLong(i10Var, A, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                        break;
                    } else {
                        i10Var = this;
                    }
                }
                while (true) {
                    long k2 = i10Var.k();
                    Unsafe unsafe2 = cq.a;
                    long longVolatile2 = unsafe2.getLongVolatile(i10Var, j2);
                    long j3 = longVolatile2 & 4611686018427387903L;
                    boolean z2 = (longVolatile2 & 4611686018427387904L) != 0;
                    if (k2 == j3 && k2 == i10Var.k()) {
                        break;
                    }
                    if (z2) {
                        i10Var = this;
                    } else {
                        i10Var = this;
                        unsafe2.compareAndSwapLong(i10Var, A, longVolatile2, j3 + 4611686018427387904L);
                    }
                }
                while (true) {
                    Unsafe unsafe3 = cq.a;
                    long longVolatile3 = unsafe3.getLongVolatile(i10Var, j2);
                    if (unsafe3.compareAndSwapLong(i10Var, A, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                        return;
                    } else {
                        i10Var = this;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0165 A[RETURN] */
    @Override // defpackage.pb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(defpackage.ne0 r27, java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i10.a(ne0, java.lang.Object):java.lang.Object");
    }

    public final boolean b(long j) {
        return j < k() || j < p() + ((long) this.o);
    }

    @Override // defpackage.pb4
    public Object c(Object obj) {
        i10 i10Var = this;
        Unsafe unsafe = cq.a;
        long j = 1152921504606846975L;
        boolean z2 = i10Var.w(false, unsafe.getLongVolatile(i10Var, E)) ? false : !i10Var.b(r2 & 1152921504606846975L);
        g50 g50Var = h50.b;
        if (z2) {
            return g50Var;
        }
        Object obj2 = k10.j;
        i50 i50Var = (i50) unsafe.getObjectVolatile(i10Var, D);
        while (true) {
            long andIncrement = p.getAndIncrement(i10Var);
            long j2 = andIncrement & j;
            boolean w2 = i10Var.w(false, andIncrement);
            int i = k10.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (i50Var.s != j4) {
                i50 j5 = i10Var.j(j4, i50Var);
                if (j5 != null) {
                    i50Var = j5;
                } else {
                    if (w2) {
                        return new f50(i10Var.q());
                    }
                    j = 1152921504606846975L;
                }
            }
            int L = i10Var.L(i50Var, i2, obj, j2, obj2, w2);
            t45 t45Var = t45.a;
            if (L == 0) {
                i50Var.a();
                return t45Var;
            }
            if (L == 1) {
                return t45Var;
            }
            if (L == 2) {
                if (w2) {
                    i50Var.i();
                    return new f50(q());
                }
                c95 c95Var = obj2 instanceof c95 ? (c95) obj2 : null;
                if (c95Var != null) {
                    c95Var.a(i50Var, i2 + i);
                }
                i50Var.i();
                return g50Var;
            }
            if (L == 3) {
                kp.w("unexpected");
                return null;
            }
            if (L == 4) {
                if (j2 < p()) {
                    i50Var.a();
                }
                return new f50(q());
            }
            if (L == 5) {
                i50Var.a();
            }
            j = 1152921504606846975L;
            i10Var = this;
        }
    }

    public final boolean d(Throwable th, boolean z2) {
        boolean z3;
        Unsafe unsafe;
        long j;
        long longVolatile;
        long j2;
        Object objectVolatile;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j3;
        long longVolatile2;
        i10 i10Var = this;
        if (z2) {
            while (true) {
                Unsafe unsafe4 = cq.a;
                long j4 = E;
                long longVolatile3 = unsafe4.getLongVolatile(i10Var, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                i50 i50Var = k10.a;
                if (unsafe4.compareAndSwapLong(i10Var, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                i10Var = this;
            }
        }
        m04 m04Var = k10.s;
        while (true) {
            Unsafe unsafe5 = cq.a;
            long j5 = w;
            if (unsafe5.compareAndSwapObject(this, j5, m04Var, th)) {
                z3 = true;
                break;
            }
            if (unsafe5.getObjectVolatile(this, j5) != m04Var) {
                z3 = false;
                break;
            }
        }
        if (z2) {
            do {
                unsafe3 = cq.a;
                j3 = E;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = cq.a;
                j = E;
                longVolatile = unsafe.getLongVolatile(this, j);
                int i = (int) (longVolatile >> 60);
                if (i == 0) {
                    j2 = (longVolatile & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i != 1) {
                        break;
                    }
                    j2 = (longVolatile & 1152921504606846975L) + 3458764513820540928L;
                }
            } while (!unsafe.compareAndSwapLong(this, j, longVolatile, j2));
        }
        y();
        if (z3) {
            loop3: while (true) {
                Unsafe unsafe6 = cq.a;
                long j6 = z;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                m04 m04Var2 = objectVolatile == null ? k10.q : k10.r;
                do {
                    unsafe2 = cq.a;
                    if (unsafe2.compareAndSwapObject(this, z, objectVolatile, m04Var2)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                o35.l(1, objectVolatile);
                ((bg1) objectVolatile).k(l());
                return z3;
            }
        }
        return z3;
    }

    @Override // defpackage.v40
    public final void e(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        d(cancellationException, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0097, code lost:
    
        r0 = (defpackage.i50) ((defpackage.wc0) defpackage.cq.a.getObjectVolatile(r0, defpackage.wc0.r));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.i50 f(long r12) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i10.f(long):i50");
    }

    public final void g(long j) {
        i50 i50Var = (i50) cq.a.getObjectVolatile(this, B);
        while (true) {
            Unsafe unsafe = cq.a;
            long j2 = C;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(this.o + longVolatile, this.k())) {
                return;
            }
            i10 i10Var = this;
            if (unsafe.compareAndSwapLong(i10Var, j2, longVolatile, 1 + longVolatile)) {
                long j3 = k10.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (i50Var.s != j4) {
                    i50 i2 = i10Var.i(j4, i50Var);
                    if (i2 != null) {
                        i50Var = i2;
                    }
                }
                i50 i50Var2 = i50Var;
                if (i10Var.K(i50Var2, i, longVolatile, null) != k10.o) {
                    i50Var2.a();
                } else if (longVolatile < i10Var.r()) {
                    i50Var2.a();
                }
                this = i10Var;
                i50Var = i50Var2;
            }
            this = i10Var;
        }
    }

    public final void h() {
        long j;
        Object t2;
        if (B()) {
            return;
        }
        Unsafe unsafe = cq.a;
        long j2 = y;
        i50 i50Var = (i50) unsafe.getObjectVolatile(this, j2);
        loop0: while (true) {
            long andIncrement = r.getAndIncrement(this);
            long j3 = andIncrement / k10.b;
            if (r() <= andIncrement) {
                if (i50Var.s < j3 && i50Var.c() != null) {
                    C(j3, i50Var);
                }
                s(1L);
                return;
            }
            if (i50Var.s != j3) {
                j10 j10Var = j10.v;
                while (true) {
                    t2 = u42.t(i50Var, j3, j10Var);
                    if (!w70.M(t2)) {
                        u94 J = w70.J(t2);
                        while (true) {
                            u94 u94Var = (u94) cq.a.getObjectVolatile(this, j2);
                            j = j2;
                            if (u94Var.s >= J.s) {
                                break;
                            }
                            if (!J.j()) {
                                break;
                            }
                            if (!ge.A(this, u94Var, J)) {
                                if (J.f()) {
                                    J.e();
                                }
                                j2 = j;
                            } else if (u94Var.f()) {
                                u94Var.e();
                            }
                        }
                    } else {
                        j = j2;
                        break;
                    }
                    j2 = j;
                }
                i50 i50Var2 = null;
                if (w70.M(t2)) {
                    y();
                    C(j3, i50Var);
                    s(1L);
                } else {
                    i50 i50Var3 = (i50) w70.J(t2);
                    long j4 = i50Var3.s;
                    if (j4 > j3) {
                        long j5 = k10.b * j4;
                        if (cq.a.compareAndSwapLong(this, x, 1 + andIncrement, j5)) {
                            s(j5 - andIncrement);
                        } else {
                            s(1L);
                        }
                    } else {
                        i50Var2 = i50Var3;
                    }
                }
                if (i50Var2 == null) {
                    continue;
                    j2 = j;
                } else {
                    i50Var = i50Var2;
                }
            } else {
                j = j2;
            }
            int i = (int) (andIncrement % k10.b);
            Object l = i50Var.l(i);
            boolean z2 = l instanceof c95;
            long j6 = C;
            if (!z2 || andIncrement < cq.a.getLongVolatile(this, j6) || !i50Var.k(i, l, k10.g)) {
                while (true) {
                    Object l2 = i50Var.l(i);
                    if (!(l2 instanceof c95)) {
                        if (l2 != k10.j) {
                            if (l2 != null) {
                                if (l2 == k10.d || l2 == k10.h || l2 == k10.i || l2 == k10.k || l2 == k10.l) {
                                    break loop0;
                                } else if (l2 != k10.f) {
                                    kp.l(l2, "Unexpected cell state: ");
                                    return;
                                }
                            } else if (i50Var.k(i, l2, k10.e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < cq.a.getLongVolatile(this, j6)) {
                        if (i50Var.k(i, l2, new d95((c95) l2))) {
                            break loop0;
                        }
                    } else if (i50Var.k(i, l2, k10.g)) {
                        if (J(l2, i50Var, i)) {
                            i50Var.o(i, k10.d);
                            break;
                        } else {
                            i50Var.o(i, k10.j);
                            i50Var.i();
                        }
                    }
                }
                s(1L);
            } else if (J(l, i50Var, i)) {
                i50Var.o(i, k10.d);
                break;
            } else {
                i50Var.o(i, k10.j);
                i50Var.i();
                s(1L);
            }
            j2 = j;
        }
        s(1L);
    }

    public final i50 i(long j, i50 i50Var) {
        Object t2;
        i10 i10Var;
        i50 i50Var2 = k10.a;
        j10 j10Var = j10.v;
        loop0: while (true) {
            t2 = u42.t(i50Var, j, j10Var);
            if (!w70.M(t2)) {
                u94 J = w70.J(t2);
                while (true) {
                    u94 u94Var = (u94) cq.a.getObjectVolatile(this, B);
                    if (u94Var.s >= J.s) {
                        break loop0;
                    }
                    if (!J.j()) {
                        break;
                    }
                    if (ge.t(this, u94Var, J)) {
                        if (u94Var.f()) {
                            u94Var.e();
                        }
                    } else if (J.f()) {
                        J.e();
                    }
                }
            } else {
                break;
            }
        }
        if (w70.M(t2)) {
            y();
            if (i50Var.s * k10.b < r()) {
                i50Var.a();
                return null;
            }
        } else {
            i50 i50Var3 = (i50) w70.J(t2);
            long j2 = i50Var3.s;
            if (!B() && j <= k() / k10.b) {
                while (true) {
                    u94 u94Var2 = (u94) cq.a.getObjectVolatile(this, y);
                    if (u94Var2.s >= j2 || !i50Var3.j()) {
                        break;
                    }
                    if (ge.s(this, u94Var2, i50Var3)) {
                        if (u94Var2.f()) {
                            u94Var2.e();
                        }
                    } else if (i50Var3.f()) {
                        i50Var3.e();
                    }
                }
            }
            if (j2 <= j) {
                return i50Var3;
            }
            long j3 = j2 * k10.b;
            while (true) {
                Unsafe unsafe = cq.a;
                long j4 = C;
                long longVolatile = unsafe.getLongVolatile(this, j4);
                if (longVolatile >= j3) {
                    i10Var = this;
                    break;
                }
                i10Var = this;
                if (unsafe.compareAndSwapLong(i10Var, j4, longVolatile, j3)) {
                    break;
                }
                this = i10Var;
            }
            if (j2 * k10.b < i10Var.r()) {
                i50Var3.a();
            }
        }
        return null;
    }

    @Override // defpackage.v40
    public final d10 iterator() {
        return new d10(this);
    }

    public final i50 j(long j, i50 i50Var) {
        Object t2;
        i50 i50Var2;
        i50 i50Var3;
        i10 i10Var = this;
        i50 i50Var4 = k10.a;
        j10 j10Var = j10.v;
        loop0: while (true) {
            t2 = u42.t(i50Var, j, j10Var);
            if (!w70.M(t2)) {
                u94 J = w70.J(t2);
                while (true) {
                    u94 u94Var = (u94) cq.a.getObjectVolatile(i10Var, D);
                    if (u94Var.s >= J.s) {
                        break loop0;
                    }
                    if (!J.j()) {
                        break;
                    }
                    if (ge.z(i10Var, u94Var, J)) {
                        if (u94Var.f()) {
                            u94Var.e();
                        }
                    } else if (J.f()) {
                        J.e();
                    }
                }
            } else {
                break;
            }
        }
        i50 i50Var5 = null;
        if (w70.M(t2)) {
            i10Var.y();
            if (i50Var.s * k10.b >= i10Var.p()) {
                return null;
            }
            i50Var.a();
            return null;
        }
        i50 i50Var6 = (i50) w70.J(t2);
        long j2 = i50Var6.s;
        if (j2 <= j) {
            return i50Var6;
        }
        long j3 = j2 * k10.b;
        while (true) {
            Unsafe unsafe = cq.a;
            long j4 = E;
            long longVolatile = unsafe.getLongVolatile(i10Var, j4);
            long j5 = 1152921504606846975L & longVolatile;
            if (j5 >= j3) {
                i50Var2 = i50Var5;
                i50Var3 = i50Var6;
                break;
            }
            i50Var2 = i50Var5;
            i50Var3 = i50Var6;
            if (unsafe.compareAndSwapLong(i10Var, j4, longVolatile, j5 + (((int) (longVolatile >> 60)) << 60))) {
                break;
            }
            i10Var = this;
            i50Var6 = i50Var3;
            i50Var5 = i50Var2;
        }
        if (j2 * k10.b >= p()) {
            return i50Var2;
        }
        i50Var3.a();
        return i50Var2;
    }

    public final long k() {
        return cq.a.getLongVolatile(this, x);
    }

    public final Throwable l() {
        return (Throwable) cq.a.getObjectVolatile(this, w);
    }

    @Override // defpackage.v40
    public final Object m(ne0 ne0Var) {
        i50 i50Var;
        Throwable th;
        i50 i50Var2;
        Unsafe unsafe = cq.a;
        long j = B;
        i50 i50Var3 = (i50) unsafe.getObjectVolatile(this, j);
        while (!this.x()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = q;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j2 = k10.b;
            long j3 = andIncrement / j2;
            int i = (int) (andIncrement % j2);
            if (i50Var3.s != j3) {
                i50 i2 = this.i(j3, i50Var3);
                if (i2 == null) {
                    continue;
                } else {
                    i50Var = i2;
                }
            } else {
                i50Var = i50Var3;
            }
            i10 i10Var = this;
            Object K = i10Var.K(i50Var, i, andIncrement, null);
            m04 m04Var = k10.m;
            if (K == m04Var) {
                kp.w("unexpected");
                return null;
            }
            m04 m04Var2 = k10.o;
            if (K == m04Var2) {
                if (andIncrement < i10Var.r()) {
                    i50Var.a();
                }
                this = i10Var;
                i50Var3 = i50Var;
            } else {
                if (K != k10.n) {
                    i50Var.a();
                    return K;
                }
                x30 I = b33.I(n63.E(ne0Var));
                try {
                    Object K2 = i10Var.K(i50Var, i, andIncrement, I);
                    if (K2 == m04Var) {
                        I.a(i50Var, i);
                    } else {
                        if (K2 == m04Var2) {
                            if (andIncrement < i10Var.r()) {
                                i50Var.a();
                            }
                            i50 i50Var4 = (i50) cq.a.getObjectVolatile(i10Var, j);
                            while (true) {
                                if (i10Var.x()) {
                                    I.h(new k24(i10Var.o()));
                                    break;
                                }
                                x30 x30Var = I;
                                try {
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(i10Var);
                                    long j4 = k10.b;
                                    long j5 = andIncrement2 / j4;
                                    int i3 = (int) (andIncrement2 % j4);
                                    if (i50Var4.s != j5) {
                                        try {
                                            i50 i4 = i10Var.i(j5, i50Var4);
                                            if (i4 == null) {
                                                I = x30Var;
                                            } else {
                                                i50Var2 = i4;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            I = x30Var;
                                            I.B();
                                            throw th;
                                        }
                                    } else {
                                        i50Var2 = i50Var4;
                                    }
                                    i10 i10Var2 = i10Var;
                                    K2 = i10Var2.K(i50Var2, i3, andIncrement2, x30Var);
                                    i10Var = i10Var2;
                                    i50 i50Var5 = i50Var2;
                                    I = x30Var;
                                    if (K2 == k10.m) {
                                        I.a(i50Var5, i3);
                                        break;
                                    }
                                    if (K2 == k10.o) {
                                        if (andIncrement2 < i10Var.r()) {
                                            i50Var5.a();
                                        }
                                        i50Var4 = i50Var5;
                                    } else {
                                        if (K2 == k10.n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        i50Var5.a();
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    I = x30Var;
                                    th = th;
                                    I.B();
                                    throw th;
                                }
                            }
                        } else {
                            i50Var.a();
                        }
                        I.i(K2, null);
                    }
                    return I.t();
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
        Throwable o = this.o();
        int i5 = om4.a;
        throw o;
    }

    @Override // defpackage.v40
    public final f44 n() {
        o35.l(3, e10.v);
        o35.l(3, f10.v);
        return new f44(this, (c10) null);
    }

    public final Throwable o() {
        Throwable l = l();
        return l == null ? new k70() : l;
    }

    public final long p() {
        return cq.a.getLongVolatile(this, C);
    }

    public final Throwable q() {
        Throwable l = l();
        return l == null ? new l70("Channel was closed") : l;
    }

    public final long r() {
        return cq.a.getLongVolatile(this, E) & 1152921504606846975L;
    }

    public final void s(long j) {
        if ((s.addAndGet(this, j) & 4611686018427387904L) != 0) {
            while ((cq.a.getLongVolatile(this, A) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x01c2, code lost:
    
        r16 = r8;
        r15 = null;
        r3 = (defpackage.i50) r3.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01cc, code lost:
    
        if (r3 != null) goto L100;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 519
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i10.toString():java.lang.String");
    }

    @Override // defpackage.v40
    public final Object u() {
        i50 i50Var;
        Unsafe unsafe = cq.a;
        long longVolatile = unsafe.getLongVolatile(this, C);
        long longVolatile2 = unsafe.getLongVolatile(this, E);
        if (w(true, longVolatile2)) {
            return new f50(l());
        }
        long j = longVolatile2 & 1152921504606846975L;
        g50 g50Var = h50.b;
        if (longVolatile >= j) {
            return g50Var;
        }
        Object obj = k10.k;
        i50 i50Var2 = (i50) unsafe.getObjectVolatile(this, B);
        while (!this.x()) {
            long andIncrement = q.getAndIncrement(this);
            long j2 = k10.b;
            long j3 = andIncrement / j2;
            int i = (int) (andIncrement % j2);
            if (i50Var2.s != j3) {
                i50 i2 = this.i(j3, i50Var2);
                if (i2 == null) {
                    continue;
                } else {
                    i50Var = i2;
                }
            } else {
                i50Var = i50Var2;
            }
            i10 i10Var = this;
            Object K = i10Var.K(i50Var, i, andIncrement, obj);
            i50Var2 = i50Var;
            if (K == k10.m) {
                c95 c95Var = obj instanceof c95 ? (c95) obj : null;
                if (c95Var != null) {
                    c95Var.a(i50Var2, i);
                }
                i10Var.N(andIncrement);
                i50Var2.i();
                return g50Var;
            }
            if (K != k10.o) {
                if (K != k10.n) {
                    i50Var2.a();
                    return K;
                }
                kp.w("unexpected");
                return null;
            }
            if (andIncrement < i10Var.r()) {
                i50Var2.a();
            }
            this = i10Var;
        }
        return new f50(this.l());
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x0165, code lost:
    
        defpackage.cq.a.compareAndSwapLong(r11, defpackage.i10.C, r7, r7 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00a1, code lost:
    
        r12 = (defpackage.i50) ((defpackage.wc0) defpackage.cq.a.getObjectVolatile(r12, defpackage.wc0.r));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean w(boolean r12, long r13) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i10.w(boolean, long):boolean");
    }

    public final boolean x() {
        return w(true, cq.a.getLongVolatile(this, E));
    }

    public final boolean y() {
        return w(false, cq.a.getLongVolatile(this, E));
    }

    @Override // defpackage.v40
    public final Object z(d90 d90Var) {
        return F(this, d90Var);
    }
}
