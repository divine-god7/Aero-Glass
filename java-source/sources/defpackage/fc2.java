package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class fc2 implements yb2 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater o = AtomicReferenceFieldUpdater.newUpdater(fc2.class, Object.class, "_state$volatile");
    public static final /* synthetic */ long p;
    public static final /* synthetic */ long q;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = cq.a;
        q = unsafe.objectFieldOffset(fc2.class.getDeclaredField("_state$volatile"));
        p = unsafe.objectFieldOffset(fc2.class.getDeclaredField("_parentHandle$volatile"));
    }

    public fc2(boolean z) {
        this._state$volatile = z ? d7.i : d7.h;
    }

    public static g60 a0(ru2 ru2Var) {
        while (ru2Var.k()) {
            ru2Var = ru2Var.j();
        }
        while (true) {
            ru2Var = ru2Var.i();
            if (!ru2Var.k()) {
                if (ru2Var instanceof g60) {
                    return (g60) ru2Var;
                }
                if (ru2Var instanceof eb3) {
                    return null;
                }
            }
        }
    }

    public static String g0(Object obj) {
        if (!(obj instanceof ec2)) {
            return obj instanceof d62 ? ((d62) obj).b() ? "Active" : "New" : obj instanceof t90 ? "Cancelled" : "Completed";
        }
        ec2 ec2Var = (ec2) obj;
        return ec2Var.e() ? "Cancelling" : ec2Var.f() ? "Completing" : "Active";
    }

    @Override // defpackage.yb2
    public final gx0 B(boolean z, boolean z2, ql0 ql0Var) {
        return V(z2, z ? new la2(ql0Var) : new ma2(ql0Var));
    }

    public void C(Object obj) {
        A(obj);
    }

    @Override // defpackage.yb2
    public final Object D(pe0 pe0Var) {
        Object R;
        t45 t45Var;
        do {
            R = R();
            boolean z = R instanceof d62;
            t45Var = t45.a;
            if (!z) {
                or4.q(pe0Var.g());
                return t45Var;
            }
        } while (f0(R) < 0);
        x30 x30Var = new x30(1, n63.E(pe0Var));
        x30Var.u();
        x30Var.x(new s30(or4.F(this, new p24(x30Var)), (byte) 1));
        Object t = x30Var.t();
        bi0 bi0Var = bi0.o;
        if (t != bi0Var) {
            t = t45Var;
        }
        return t == bi0Var ? t : t45Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
    
        if (r0 == defpackage.d7.d) goto L76;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean E(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.E(java.lang.Object):boolean");
    }

    public void G(CancellationException cancellationException) {
        E(cancellationException);
    }

    public final boolean H(Throwable th) {
        if (W()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        f60 f60Var = (f60) cq.a.getObjectVolatile(this, p);
        return (f60Var == null || f60Var == jb3.o) ? z : f60Var.c(th) || z;
    }

    public String I() {
        return "Job was cancelled";
    }

    public boolean J(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return E(th) && O();
    }

    public final void K(d62 d62Var, Object obj) {
        Unsafe unsafe = cq.a;
        long j = p;
        f60 f60Var = (f60) unsafe.getObjectVolatile(this, j);
        if (f60Var != null) {
            f60Var.a();
            unsafe.putObjectVolatile(this, j, jb3.o);
        }
        u90 u90Var = null;
        t90 t90Var = obj instanceof t90 ? (t90) obj : null;
        Throwable th = t90Var != null ? t90Var.a : null;
        if (d62Var instanceof bc2) {
            try {
                ((bc2) d62Var).n(th);
                return;
            } catch (Throwable th2) {
                T(new u90("Exception in completion handler " + d62Var + " for " + this, th2, (byte) 0));
                return;
            }
        }
        eb3 d = d62Var.d();
        if (d != null) {
            d.e(new xs2(1), 1);
            Object h = d.h();
            h.getClass();
            for (ru2 ru2Var = (ru2) h; !ru2Var.equals(d); ru2Var = ru2Var.i()) {
                if (ru2Var instanceof bc2) {
                    try {
                        ((bc2) ru2Var).n(th);
                    } catch (Throwable th3) {
                        if (u90Var != null) {
                            aw6.a(u90Var, th3);
                        } else {
                            u90Var = new u90("Exception in completion handler " + ru2Var + " for " + this, th3, (byte) 0);
                        }
                    }
                }
            }
            if (u90Var != null) {
                T(u90Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Throwable] */
    public final Throwable L(Object obj) {
        CancellationException cancellationException;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        fc2 fc2Var = (fc2) obj;
        Object R = fc2Var.R();
        if (R instanceof ec2) {
            cancellationException = ((ec2) R).c();
        } else if (R instanceof t90) {
            cancellationException = ((t90) R).a;
        } else {
            if (R instanceof d62) {
                kp.l(R, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new zb2("Parent job is ".concat(g0(R)), cancellationException, fc2Var) : cancellationException2;
    }

    public final Object M(ec2 ec2Var, Object obj) {
        ec2 ec2Var2;
        Throwable th;
        Throwable N;
        fc2 fc2Var;
        ec2 ec2Var3;
        t90 t90Var = obj instanceof t90 ? (t90) obj : null;
        Throwable th2 = t90Var != null ? t90Var.a : null;
        synchronized (ec2Var) {
            try {
                ec2Var.e();
                ArrayList g = ec2Var.g(th2);
                N = N(ec2Var, g);
                if (N != null) {
                    try {
                        if (g.size() > 1) {
                            Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(g.size()));
                            int size = g.size();
                            int i = 0;
                            while (i < size) {
                                Object obj2 = g.get(i);
                                i++;
                                Throwable th3 = (Throwable) obj2;
                                if (th3 != N && th3 != N && !(th3 instanceof CancellationException) && newSetFromMap.add(th3)) {
                                    aw6.a(N, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        ec2Var2 = ec2Var;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                ec2Var2 = ec2Var;
                th = th5;
            }
        }
        if (N != null && N != th2) {
            obj = new t90(N, false);
        }
        if (N != null && (H(N) || S(N))) {
            obj.getClass();
            cq.a.compareAndSwapInt((t90) obj, t90.b, 0, 1);
        }
        c0(obj);
        Object e62Var = obj instanceof d62 ? new e62((d62) obj) : obj;
        while (true) {
            Unsafe unsafe = cq.a;
            long j = q;
            fc2Var = this;
            ec2Var3 = ec2Var;
            if (!unsafe.compareAndSwapObject(fc2Var, j, ec2Var3, e62Var) && unsafe.getObjectVolatile(fc2Var, j) == ec2Var3) {
                this = fc2Var;
                ec2Var = ec2Var3;
            }
        }
        fc2Var.K(ec2Var3, obj);
        return obj;
    }

    public final Throwable N(ec2 ec2Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (ec2Var.e()) {
                return new zb2(I(), null, this);
            }
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
            if (!(((Throwable) obj) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof py4) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof py4)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean O() {
        return true;
    }

    public boolean P() {
        return this instanceof q90;
    }

    public final eb3 Q(d62 d62Var) {
        eb3 d = d62Var.d();
        if (d != null) {
            return d;
        }
        if (d62Var instanceof m31) {
            return new eb3();
        }
        if (d62Var instanceof bc2) {
            e0((bc2) d62Var);
            return null;
        }
        kp.l(d62Var, "State should have list: ");
        return null;
    }

    public final Object R() {
        return cq.a.getObjectVolatile(this, q);
    }

    public boolean S(Throwable th) {
        return false;
    }

    public final void U(yb2 yb2Var) {
        long j = p;
        jb3 jb3Var = jb3.o;
        if (yb2Var == null) {
            cq.a.putObjectVolatile(this, j, jb3Var);
            return;
        }
        yb2Var.start();
        f60 k = yb2Var.k(this);
        Unsafe unsafe = cq.a;
        unsafe.putObjectVolatile(this, j, k);
        if (R() instanceof d62) {
            return;
        }
        k.a();
        unsafe.putObjectVolatile(this, j, jb3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x009a, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [c62] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.gx0 V(boolean r7, defpackage.bc2 r8) {
        /*
            r6 = this;
            r8.r = r6
        L2:
            java.lang.Object r4 = r6.R()
            boolean r0 = r4 instanceof defpackage.m31
            if (r0 == 0) goto L3f
            r0 = r4
            m31 r0 = (defpackage.m31) r0
            boolean r1 = r0.o
            if (r1 == 0) goto L2b
        L11:
            sun.misc.Unsafe r0 = defpackage.cq.a
            long r2 = defpackage.fc2.q
            r1 = r6
            r5 = r8
            boolean r6 = r0.compareAndSwapObject(r1, r2, r4, r5)
            r8 = r1
            if (r6 == 0) goto L20
            goto L80
        L20:
            java.lang.Object r6 = r0.getObjectVolatile(r8, r2)
            if (r6 == r4) goto L28
            goto L81
        L28:
            r6 = r8
            r8 = r5
            goto L11
        L2b:
            r5 = r8
            r8 = r6
            eb3 r6 = new eb3
            r6.<init>()
            if (r1 == 0) goto L35
            goto L3b
        L35:
            c62 r1 = new c62
            r1.<init>(r6)
            r6 = r1
        L3b:
            defpackage.ge.o(r8, r0, r6)
            goto L81
        L3f:
            r5 = r8
            r8 = r6
            boolean r6 = r4 instanceof defpackage.d62
            jb3 r0 = defpackage.jb3.o
            r1 = 0
            if (r6 == 0) goto L85
            r6 = r4
            d62 r6 = (defpackage.d62) r6
            eb3 r2 = r6.d()
            if (r2 != 0) goto L57
            bc2 r4 = (defpackage.bc2) r4
            r8.e0(r4)
            goto L81
        L57:
            boolean r3 = r5.m()
            if (r3 == 0) goto L79
            boolean r3 = r6 instanceof defpackage.ec2
            if (r3 == 0) goto L64
            ec2 r6 = (defpackage.ec2) r6
            goto L65
        L64:
            r6 = r1
        L65:
            if (r6 == 0) goto L6b
            java.lang.Throwable r1 = r6.c()
        L6b:
            if (r1 != 0) goto L73
            r6 = 5
            boolean r6 = r2.e(r5, r6)
            goto L7e
        L73:
            if (r7 == 0) goto L9a
            r5.n(r1)
            return r0
        L79:
            r6 = 1
            boolean r6 = r2.e(r5, r6)
        L7e:
            if (r6 == 0) goto L81
        L80:
            return r5
        L81:
            r6 = r8
            r8 = r5
            goto L2
        L85:
            if (r7 == 0) goto L9a
            java.lang.Object r6 = r8.R()
            boolean r7 = r6 instanceof defpackage.t90
            if (r7 == 0) goto L92
            t90 r6 = (defpackage.t90) r6
            goto L93
        L92:
            r6 = r1
        L93:
            if (r6 == 0) goto L97
            java.lang.Throwable r1 = r6.a
        L97:
            r5.n(r1)
        L9a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.V(boolean, bc2):gx0");
    }

    public boolean W() {
        return this instanceof ny;
    }

    public final boolean X(Object obj) {
        Object h0;
        do {
            h0 = h0(R(), obj);
            if (h0 == d7.c) {
                return false;
            }
            if (h0 == d7.d) {
                return true;
            }
        } while (h0 == d7.e);
        A(h0);
        return true;
    }

    public final Object Y(Object obj) {
        Object h0;
        do {
            h0 = h0(R(), obj);
            if (h0 == d7.c) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                t90 t90Var = obj instanceof t90 ? (t90) obj : null;
                throw new IllegalStateException(str, t90Var != null ? t90Var.a : null);
            }
        } while (h0 == d7.e);
        return h0;
    }

    public String Z() {
        return getClass().getSimpleName();
    }

    @Override // defpackage.yb2
    public boolean b() {
        Object R = R();
        return (R instanceof d62) && ((d62) R).b();
    }

    public final void b0(eb3 eb3Var, Throwable th) {
        eb3Var.e(new xs2(4), 4);
        Object h = eb3Var.h();
        h.getClass();
        u90 u90Var = null;
        for (ru2 ru2Var = (ru2) h; !ru2Var.equals(eb3Var); ru2Var = ru2Var.i()) {
            if ((ru2Var instanceof bc2) && ((bc2) ru2Var).m()) {
                try {
                    ((bc2) ru2Var).n(th);
                } catch (Throwable th2) {
                    if (u90Var != null) {
                        aw6.a(u90Var, th2);
                    } else {
                        u90Var = new u90("Exception in completion handler " + ru2Var + " for " + this, th2, (byte) 0);
                    }
                }
            }
        }
        if (u90Var != null) {
            T(u90Var);
        }
        H(th);
    }

    @Override // defpackage.yb2
    public void e(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new zb2(I(), null, this);
        }
        G(cancellationException);
    }

    public final void e0(bc2 bc2Var) {
        bc2 bc2Var2;
        fc2 fc2Var;
        eb3 eb3Var = new eb3();
        Unsafe unsafe = cq.a;
        unsafe.putObjectVolatile(eb3Var, ru2.p, bc2Var);
        long j = ru2.o;
        unsafe.putObjectVolatile(eb3Var, j, bc2Var);
        loop0: while (true) {
            if (bc2Var.h() != bc2Var) {
                bc2Var2 = bc2Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = cq.a;
                bc2Var2 = bc2Var;
                if (unsafe2.compareAndSwapObject(bc2Var2, ru2.o, bc2Var, eb3Var)) {
                    eb3Var.g(bc2Var2);
                    break loop0;
                }
                fc2Var = this;
                bc2Var = bc2Var2;
                if (unsafe2.getObjectVolatile(bc2Var2, j) != bc2Var2) {
                    break;
                } else {
                    this = fc2Var;
                }
            }
            this = fc2Var;
        }
        ru2 i = bc2Var2.i();
        while (true) {
            Unsafe unsafe3 = cq.a;
            long j2 = q;
            fc2 fc2Var2 = this;
            if (unsafe3.compareAndSwapObject(fc2Var2, j2, bc2Var2, i) || unsafe3.getObjectVolatile(fc2Var2, j2) != bc2Var2) {
                return;
            } else {
                this = fc2Var2;
            }
        }
    }

    public Object f() {
        Object R = R();
        if (R instanceof d62) {
            kp.w("This job has not completed yet");
            return null;
        }
        if (R instanceof t90) {
            throw ((t90) R).a;
        }
        return d7.N(R);
    }

    public final int f0(Object obj) {
        Unsafe unsafe;
        Unsafe unsafe2;
        boolean z = obj instanceof m31;
        long j = q;
        if (z) {
            if (((m31) obj).o) {
                return 0;
            }
            m31 m31Var = d7.i;
            do {
                unsafe2 = cq.a;
                if (unsafe2.compareAndSwapObject(this, q, obj, m31Var)) {
                    d0();
                    return 1;
                }
            } while (unsafe2.getObjectVolatile(this, j) == obj);
            return -1;
        }
        if (!(obj instanceof c62)) {
            return 0;
        }
        eb3 eb3Var = ((c62) obj).o;
        do {
            unsafe = cq.a;
            if (unsafe.compareAndSwapObject(this, q, obj, eb3Var)) {
                d0();
                return 1;
            }
        } while (unsafe.getObjectVolatile(this, j) == obj);
        return -1;
    }

    @Override // defpackage.ph0
    public final qh0 getKey() {
        return c53.x;
    }

    public final Object h0(Object obj, Object obj2) {
        Unsafe unsafe;
        long j;
        if (!(obj instanceof d62)) {
            return d7.c;
        }
        if ((!(obj instanceof m31) && !(obj instanceof bc2)) || (obj instanceof g60) || (obj2 instanceof t90)) {
            fc2 fc2Var = this;
            d62 d62Var = (d62) obj;
            eb3 Q = fc2Var.Q(d62Var);
            if (Q == null) {
                return d7.e;
            }
            ec2 ec2Var = d62Var instanceof ec2 ? (ec2) d62Var : null;
            if (ec2Var == null) {
                ec2Var = new ec2(Q, null);
            }
            ec2 ec2Var2 = ec2Var;
            synchronized (ec2Var2) {
                if (ec2Var2.f()) {
                    return d7.c;
                }
                cq.a.putIntVolatile(ec2Var2, ec2.q, 1);
                if (ec2Var2 != d62Var) {
                    do {
                        unsafe = cq.a;
                        j = q;
                        fc2 fc2Var2 = fc2Var;
                        fc2Var = fc2Var2;
                        if (unsafe.compareAndSwapObject(fc2Var2, j, d62Var, ec2Var2)) {
                        }
                    } while (unsafe.getObjectVolatile(fc2Var, j) == d62Var);
                    return d7.e;
                }
                boolean e = ec2Var2.e();
                t90 t90Var = obj2 instanceof t90 ? (t90) obj2 : null;
                if (t90Var != null) {
                    ec2Var2.a(t90Var.a);
                }
                Throwable c = e ? null : ec2Var2.c();
                if (c != null) {
                    fc2Var.b0(Q, c);
                }
                g60 a0 = a0(Q);
                if (a0 != null && fc2Var.i0(ec2Var2, a0, obj2)) {
                    return d7.d;
                }
                Q.e(new xs2(2), 2);
                g60 a02 = a0(Q);
                return (a02 == null || !fc2Var.i0(ec2Var2, a02, obj2)) ? fc2Var.M(ec2Var2, obj2) : d7.d;
            }
        }
        d62 d62Var2 = (d62) obj;
        Object e62Var = obj2 instanceof d62 ? new e62((d62) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = cq.a;
            long j2 = q;
            fc2 fc2Var3 = this;
            if (unsafe2.compareAndSwapObject(fc2Var3, j2, d62Var2, e62Var)) {
                fc2Var3.c0(obj2);
                fc2Var3.K(d62Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(fc2Var3, j2) != d62Var2) {
                return d7.e;
            }
            this = fc2Var3;
        }
    }

    public final boolean i0(ec2 ec2Var, g60 g60Var, Object obj) {
        while (g60Var.s.V(false, new dc2(this, ec2Var, g60Var, obj)) == jb3.o) {
            g60Var = a0(g60Var);
            if (g60Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.yb2
    public final boolean isCancelled() {
        Object R = R();
        if (R instanceof t90) {
            return true;
        }
        return (R instanceof ec2) && ((ec2) R).e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [c62] */
    @Override // defpackage.yb2
    public final f60 k(fc2 fc2Var) {
        fc2 fc2Var2;
        g60 g60Var = new g60(fc2Var);
        g60Var.r = this;
        loop0: while (true) {
            Object R = this.R();
            if (R instanceof m31) {
                m31 m31Var = (m31) R;
                boolean z = m31Var.o;
                if (z) {
                    while (true) {
                        Unsafe unsafe = cq.a;
                        long j = q;
                        fc2Var2 = this;
                        if (unsafe.compareAndSwapObject(fc2Var2, j, R, g60Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(fc2Var2, j) != R) {
                            break;
                        }
                        this = fc2Var2;
                    }
                } else {
                    fc2Var2 = this;
                    eb3 eb3Var = new eb3();
                    if (!z) {
                        eb3Var = new c62(eb3Var);
                    }
                    ge.o(fc2Var2, m31Var, eb3Var);
                }
                this = fc2Var2;
            } else {
                fc2Var2 = this;
                boolean z2 = R instanceof d62;
                jb3 jb3Var = jb3.o;
                if (!z2) {
                    Object R2 = fc2Var2.R();
                    t90 t90Var = R2 instanceof t90 ? (t90) R2 : null;
                    g60Var.n(t90Var != null ? t90Var.a : null);
                    return jb3Var;
                }
                eb3 d = ((d62) R).d();
                if (d == null) {
                    fc2Var2.e0((bc2) R);
                    this = fc2Var2;
                } else if (!d.e(g60Var, 7)) {
                    boolean e = d.e(g60Var, 3);
                    Object R3 = fc2Var2.R();
                    if (R3 instanceof ec2) {
                        r0 = ((ec2) R3).c();
                    } else {
                        t90 t90Var2 = R3 instanceof t90 ? (t90) R3 : null;
                        if (t90Var2 != null) {
                            r0 = t90Var2.a;
                        }
                    }
                    g60Var.n(r0);
                    if (e) {
                        break loop0;
                    }
                    return jb3Var;
                }
            }
        }
        return g60Var;
    }

    @Override // defpackage.rh0
    public final rh0 l(rh0 rh0Var) {
        return w70.Z(this, rh0Var);
    }

    @Override // defpackage.rh0
    public final ph0 q(qh0 qh0Var) {
        return w70.C(this, qh0Var);
    }

    @Override // defpackage.yb2
    public final CancellationException s() {
        CancellationException cancellationException;
        Object R = R();
        if (R instanceof ec2) {
            Throwable c = ((ec2) R).c();
            if (c == null) {
                kp.l(this, "Job is still new or active: ");
                return null;
            }
            String concat = getClass().getSimpleName().concat(" is cancelling");
            cancellationException = c instanceof CancellationException ? (CancellationException) c : null;
            return cancellationException == null ? new zb2(concat, c, this) : cancellationException;
        }
        if (R instanceof d62) {
            kp.l(this, "Job is still new or active: ");
            return null;
        }
        if (!(R instanceof t90)) {
            return new zb2(getClass().getSimpleName().concat(" has completed normally"), null, this);
        }
        Throwable th = ((t90) R).a;
        cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new zb2(I(), th, this) : cancellationException;
    }

    @Override // defpackage.yb2
    public final boolean start() {
        int f0;
        do {
            f0 = f0(R());
            if (f0 == 0) {
                return false;
            }
        } while (f0 != 1);
        return true;
    }

    @Override // defpackage.rh0
    public final Object t(pg1 pg1Var, Object obj) {
        return pg1Var.f(obj, this);
    }

    public final String toString() {
        return (Z() + '{' + g0(R()) + '}') + '@' + kp0.G(this);
    }

    @Override // defpackage.yb2
    public final gx0 w(bg1 bg1Var) {
        return V(true, new ma2(bg1Var));
    }

    @Override // defpackage.rh0
    public final rh0 x(qh0 qh0Var) {
        return w70.V(this, qh0Var);
    }

    public void d0() {
    }

    public void A(Object obj) {
    }

    public void T(u90 u90Var) {
        throw u90Var;
    }

    public void c0(Object obj) {
    }
}
