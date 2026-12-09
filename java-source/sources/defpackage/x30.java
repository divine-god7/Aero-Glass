package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class x30 extends sw0 implements w30, ci0, c95 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater t;
    public static final /* synthetic */ long u;
    public static final /* synthetic */ long v;
    public static final /* synthetic */ long w;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final ne0 r;
    public final rh0 s;

    static {
        Unsafe unsafe = cq.a;
        u = unsafe.objectFieldOffset(x30.class.getDeclaredField("_decisionAndIndex$volatile"));
        t = AtomicReferenceFieldUpdater.newUpdater(x30.class, Object.class, "_state$volatile");
        w = unsafe.objectFieldOffset(x30.class.getDeclaredField("_state$volatile"));
        v = unsafe.objectFieldOffset(x30.class.getDeclaredField("_parentHandle$volatile"));
    }

    public x30(int i, ne0 ne0Var) {
        super(i);
        this.r = ne0Var;
        this.s = ne0Var.g();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = w2.o;
    }

    public static Object E(pb3 pb3Var, Object obj, int i, qg1 qg1Var) {
        if (obj instanceof t90) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (qg1Var != null || (pb3Var instanceof t30)) {
            return new r90(obj, pb3Var instanceof t30 ? (t30) pb3Var : null, qg1Var, (Throwable) null, 16);
        }
        return obj;
    }

    public static void z(pb3 pb3Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + pb3Var + ", already has " + obj).toString());
    }

    public String A() {
        return "CancellableContinuation";
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (r2 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
    
        r9.q();
        r9.p(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void B() {
        /*
            r10 = this;
            ne0 r0 = r10.r
            boolean r1 = r0 instanceof defpackage.qw0
            r2 = 0
            if (r1 == 0) goto Lb
            qw0 r0 = (defpackage.qw0) r0
            r4 = r0
            goto Lc
        Lb:
            r4 = r2
        Lc:
            if (r4 == 0) goto L63
            long r0 = defpackage.qw0.v
        L10:
            sun.misc.Unsafe r3 = defpackage.cq.a
            java.lang.Object r7 = r3.getObjectVolatile(r4, r0)
            r3 = r7
            m04 r7 = defpackage.e44.b
            if (r3 != r7) goto L32
        L1b:
            sun.misc.Unsafe r3 = defpackage.cq.a
            long r5 = defpackage.qw0.v
            r8 = r10
            boolean r10 = r3.compareAndSwapObject(r4, r5, r7, r8)
            r9 = r8
            if (r10 == 0) goto L28
            goto L46
        L28:
            java.lang.Object r10 = r3.getObjectVolatile(r4, r0)
            if (r10 == r7) goto L30
            r10 = r9
            goto L10
        L30:
            r10 = r9
            goto L1b
        L32:
            r9 = r10
            boolean r10 = r3 instanceof java.lang.Throwable
            if (r10 == 0) goto L5d
            r7 = r3
        L38:
            sun.misc.Unsafe r3 = defpackage.cq.a
            long r5 = defpackage.qw0.v
            r8 = 0
            boolean r10 = r3.compareAndSwapObject(r4, r5, r7, r8)
            if (r10 == 0) goto L50
            r2 = r7
            java.lang.Throwable r2 = (java.lang.Throwable) r2
        L46:
            if (r2 != 0) goto L49
            goto L63
        L49:
            r9.q()
            r9.p(r2)
            return
        L50:
            java.lang.Object r10 = r3.getObjectVolatile(r4, r0)
            if (r10 != r7) goto L57
            goto L38
        L57:
            java.lang.String r10 = "Failed requirement."
            defpackage.kp.q(r10)
            return
        L5d:
            r7 = r3
            java.lang.String r10 = "Inconsistent state "
            defpackage.kp.l(r7, r10)
        L63:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x30.B():void");
    }

    public final void C(Object obj, int i, qg1 qg1Var) {
        x30 x30Var;
        while (true) {
            Unsafe unsafe = cq.a;
            long j = w;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof pb3)) {
                x30 x30Var2 = this;
                if (objectVolatile instanceof z30) {
                    z30 z30Var = (z30) objectVolatile;
                    if (unsafe.compareAndSwapInt(z30Var, z30.c, 0, 1)) {
                        if (qg1Var != null) {
                            x30Var2.m(qg1Var, z30Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                kp.l(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object E = E((pb3) objectVolatile, obj, i, qg1Var);
            while (true) {
                Unsafe unsafe2 = cq.a;
                x30Var = this;
                if (unsafe2.compareAndSwapObject(x30Var, w, objectVolatile, E)) {
                    if (!x30Var.y()) {
                        x30Var.q();
                    }
                    x30Var.r(i);
                    return;
                } else if (unsafe2.getObjectVolatile(x30Var, j) != objectVolatile) {
                    break;
                } else {
                    this = x30Var;
                }
            }
            this = x30Var;
        }
    }

    public final void D(th0 th0Var) {
        ne0 ne0Var = this.r;
        qw0 qw0Var = ne0Var instanceof qw0 ? (qw0) ne0Var : null;
        C(t45.a, (qw0Var != null ? qw0Var.r : null) == th0Var ? 4 : this.q, null);
    }

    @Override // defpackage.w30
    public final void F(Object obj) {
        r(this.q);
    }

    public final m04 G(Object obj, qg1 qg1Var) {
        x30 x30Var;
        m04 m04Var = n63.a;
        while (true) {
            Unsafe unsafe = cq.a;
            long j = w;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof pb3)) {
                return null;
            }
            Object E = E((pb3) objectVolatile, obj, this.q, qg1Var);
            while (true) {
                Unsafe unsafe2 = cq.a;
                x30Var = this;
                if (unsafe2.compareAndSwapObject(x30Var, w, objectVolatile, E)) {
                    if (!x30Var.y()) {
                        x30Var.q();
                    }
                    return m04Var;
                }
                if (unsafe2.getObjectVolatile(x30Var, j) != objectVolatile) {
                    break;
                }
                this = x30Var;
            }
            this = x30Var;
        }
    }

    @Override // defpackage.c95
    public final void a(u94 u94Var, int i) {
        while (true) {
            Unsafe unsafe = cq.a;
            long j = u;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                kp.w("invokeOnCancellation should be called at most once");
                return;
            }
            x30 x30Var = this;
            if (unsafe.compareAndSwapInt(x30Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                x30Var.x(u94Var);
                return;
            }
            this = x30Var;
        }
    }

    @Override // defpackage.sw0
    public final void b(CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            Object objectVolatile = cq.a.getObjectVolatile(this, w);
            if (objectVolatile instanceof pb3) {
                kp.w("Not completed");
                return;
            }
            if (objectVolatile instanceof t90) {
                return;
            }
            if (objectVolatile instanceof r90) {
                r90 r90Var = (r90) objectVolatile;
                if (r90Var.e != null) {
                    kp.w("Must be called at most once");
                    return;
                }
                if (ge.u(this, r90Var, r90.a(r90Var, null, cancellationException, 15))) {
                    t30 t30Var = r90Var.b;
                    if (t30Var != null) {
                        l(t30Var, cancellationException);
                    }
                    qg1 qg1Var = r90Var.c;
                    if (qg1Var != null) {
                        m(qg1Var, cancellationException, r90Var.a);
                        return;
                    }
                    return;
                }
                cancellationException2 = cancellationException;
            } else {
                cancellationException2 = cancellationException;
                if (ge.v(this, objectVolatile, new r90(objectVolatile, (t30) null, (qg1) null, cancellationException2, 14))) {
                    return;
                }
            }
            cancellationException = cancellationException2;
        }
    }

    @Override // defpackage.sw0
    public final ne0 c() {
        return this.r;
    }

    @Override // defpackage.ci0
    public final ci0 d() {
        ne0 ne0Var = this.r;
        if (ne0Var instanceof ci0) {
            return (ci0) ne0Var;
        }
        return null;
    }

    @Override // defpackage.sw0
    public final Throwable e(Object obj) {
        Throwable e = super.e(obj);
        if (e != null) {
            return e;
        }
        return null;
    }

    @Override // defpackage.sw0
    public final Object f(Object obj) {
        return obj instanceof r90 ? ((r90) obj).a : obj;
    }

    @Override // defpackage.ne0
    public final rh0 g() {
        return this.s;
    }

    @Override // defpackage.ne0
    public final void h(Object obj) {
        Throwable a = l24.a(obj);
        if (a != null) {
            obj = new t90(a, false);
        }
        C(obj, this.q, null);
    }

    @Override // defpackage.w30
    public final void i(Object obj, qg1 qg1Var) {
        C(obj, this.q, qg1Var);
    }

    public final void l(t30 t30Var, Throwable th) {
        try {
            t30Var.b(th);
        } catch (Throwable th2) {
            b33.J(this.s, new u90("Exception in invokeOnCancellation handler for " + this, th2, (byte) 0));
        }
    }

    public final void m(qg1 qg1Var, Throwable th, Object obj) {
        rh0 rh0Var = this.s;
        try {
            qg1Var.e(th, obj, rh0Var);
        } catch (Throwable th2) {
            b33.J(rh0Var, new u90("Exception in resume onCancellation handler for " + this, th2, (byte) 0));
        }
    }

    public final void n(u94 u94Var, Throwable th) {
        rh0 rh0Var = this.s;
        int intVolatile = cq.a.getIntVolatile(this, u) & 536870911;
        if (intVolatile == 536870911) {
            kp.w("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            u94Var.h(intVolatile, rh0Var);
        } catch (Throwable th2) {
            b33.J(rh0Var, new u90("Exception in invokeOnCancellation handler for " + this, th2, (byte) 0));
        }
    }

    @Override // defpackage.w30
    public final m04 o(Object obj, qg1 qg1Var) {
        return G(obj, qg1Var);
    }

    @Override // defpackage.w30
    public final boolean p(Throwable th) {
        Throwable th2;
        x30 x30Var;
        while (true) {
            Unsafe unsafe = cq.a;
            long j = w;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof pb3)) {
                return false;
            }
            boolean z = (objectVolatile instanceof t30) || (objectVolatile instanceof u94);
            if (th == null) {
                th2 = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                th2 = th;
            }
            z30 z30Var = new z30(th2, z);
            while (true) {
                Unsafe unsafe2 = cq.a;
                x30Var = this;
                if (unsafe2.compareAndSwapObject(x30Var, w, objectVolatile, z30Var)) {
                    pb3 pb3Var = (pb3) objectVolatile;
                    if (pb3Var instanceof t30) {
                        x30Var.l((t30) objectVolatile, th);
                    } else if (pb3Var instanceof u94) {
                        x30Var.n((u94) objectVolatile, th);
                    }
                    if (!x30Var.y()) {
                        x30Var.q();
                    }
                    x30Var.r(x30Var.q);
                    return true;
                }
                if (unsafe2.getObjectVolatile(x30Var, j) != objectVolatile) {
                    break;
                }
                this = x30Var;
            }
            this = x30Var;
        }
    }

    public final void q() {
        Unsafe unsafe = cq.a;
        long j = v;
        gx0 gx0Var = (gx0) unsafe.getObjectVolatile(this, j);
        if (gx0Var == null) {
            return;
        }
        gx0Var.a();
        unsafe.putObjectVolatile(this, j, jb3.o);
    }

    public final void r(int i) {
        while (true) {
            Unsafe unsafe = cq.a;
            long j = u;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    kp.w("Already resumed");
                    return;
                }
                boolean z = i == 4;
                ne0 ne0Var = this.r;
                if (!z && (ne0Var instanceof qw0)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.q;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        qw0 qw0Var = (qw0) ne0Var;
                        th0 th0Var = qw0Var.r;
                        rh0 g = qw0Var.s.g();
                        if (e44.T(th0Var, g)) {
                            e44.S(th0Var, g, this);
                            return;
                        }
                        d51 a = tx4.a();
                        if (a.q >= 4294967296L) {
                            a.K(this);
                            return;
                        }
                        a.L(true);
                        try {
                            e44.Q(this, ne0Var, true);
                            do {
                            } while (a.N());
                        } finally {
                            try {
                                return;
                            } finally {
                            }
                        }
                        return;
                    }
                }
                e44.Q(this, ne0Var, z);
                return;
            }
            x30 x30Var = this;
            if (unsafe.compareAndSwapInt(x30Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            } else {
                this = x30Var;
            }
        }
    }

    public Throwable s(fc2 fc2Var) {
        return fc2Var.s();
    }

    public final Object t() {
        yb2 yb2Var;
        boolean y = y();
        while (true) {
            Unsafe unsafe = cq.a;
            long j = u;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    kp.w("Already suspended");
                    return null;
                }
                if (y) {
                    this.B();
                }
                Object objectVolatile = unsafe.getObjectVolatile(this, w);
                if (objectVolatile instanceof t90) {
                    throw ((t90) objectVolatile).a;
                }
                int i2 = this.q;
                if ((i2 != 1 && i2 != 2) || (yb2Var = (yb2) this.s.q(c53.x)) == null || yb2Var.b()) {
                    return this.f(objectVolatile);
                }
                CancellationException s = yb2Var.s();
                this.b(s);
                throw s;
            }
            x30 x30Var = this;
            if (unsafe.compareAndSwapInt(x30Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((gx0) unsafe.getObjectVolatile(x30Var, v)) == null) {
                    x30Var.v();
                }
                if (y) {
                    x30Var.B();
                }
                return bi0.o;
            }
            this = x30Var;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(A());
        sb.append('(');
        sb.append(kp0.Y(this.r));
        sb.append("){");
        Object objectVolatile = cq.a.getObjectVolatile(this, w);
        sb.append(objectVolatile instanceof pb3 ? "Active" : objectVolatile instanceof z30 ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(kp0.G(this));
        return sb.toString();
    }

    public final void u() {
        gx0 v2 = v();
        if (v2 == null) {
            return;
        }
        Unsafe unsafe = cq.a;
        if (unsafe.getObjectVolatile(this, w) instanceof pb3) {
            return;
        }
        v2.a();
        unsafe.putObjectVolatile(this, v, jb3.o);
    }

    public final gx0 v() {
        yb2 yb2Var = (yb2) this.s.q(c53.x);
        if (yb2Var == null) {
            return null;
        }
        gx0 F = or4.F(yb2Var, new e60(this));
        while (true) {
            Unsafe unsafe = cq.a;
            long j = v;
            x30 x30Var = this;
            if (!unsafe.compareAndSwapObject(x30Var, j, (Object) null, F) && unsafe.getObjectVolatile(x30Var, j) == null) {
                this = x30Var;
            }
        }
        return F;
    }

    public final void w(bg1 bg1Var) {
        x(new s30(bg1Var, (byte) 0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x00c6, code lost:
    
        z(r9, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00c9, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x(defpackage.pb3 r11) {
        /*
            Method dump skipped, instructions count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x30.x(pb3):void");
    }

    public final boolean y() {
        if (this.q == 2) {
            return cq.a.getObjectVolatile((qw0) this.r, qw0.v) != null;
        }
        return false;
    }
}
