package defpackage;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class ru2 {
    public static final /* synthetic */ long o;
    public static final /* synthetic */ long p;
    public static final /* synthetic */ long q;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = cq.a;
        o = unsafe.objectFieldOffset(ru2.class.getDeclaredField("_next$volatile"));
        p = unsafe.objectFieldOffset(ru2.class.getDeclaredField("_prev$volatile"));
        q = unsafe.objectFieldOffset(ru2.class.getDeclaredField("_removedRef$volatile"));
    }

    public final boolean e(ru2 ru2Var, int i) {
        ru2 ru2Var2;
        ru2 ru2Var3;
        while (true) {
            ru2 j = this.j();
            if (j instanceof xs2) {
                return (((xs2) j).r & i) == 0 && j.e(ru2Var, i);
            }
            Unsafe unsafe = cq.a;
            unsafe.putObjectVolatile(ru2Var, p, j);
            long j2 = o;
            unsafe.putObjectVolatile(ru2Var, j2, this);
            while (true) {
                Unsafe unsafe2 = cq.a;
                ru2Var2 = this;
                ru2Var3 = ru2Var;
                if (unsafe2.compareAndSwapObject(j, o, ru2Var2, ru2Var3)) {
                    ru2Var3.g(ru2Var2);
                    return true;
                }
                if (unsafe2.getObjectVolatile(j, j2) != ru2Var2) {
                    break;
                }
                this = ru2Var2;
                ru2Var = ru2Var3;
            }
            this = ru2Var2;
            ru2Var = ru2Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x002a, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.ru2 f() {
        /*
            r15 = this;
        L0:
            sun.misc.Unsafe r0 = defpackage.cq.a
            long r1 = defpackage.ru2.p
            java.lang.Object r0 = r0.getObjectVolatile(r15, r1)
            r7 = r0
            ru2 r7 = (defpackage.ru2) r7
            r0 = 0
            r9 = r0
            r8 = r7
        Le:
            if (r8 == 0) goto L7b
            sun.misc.Unsafe r3 = defpackage.cq.a
            long r4 = defpackage.ru2.o
            java.lang.Object r6 = r3.getObjectVolatile(r8, r4)
            if (r6 != r15) goto L36
            if (r7 != r8) goto L1d
            goto L2a
        L1d:
            sun.misc.Unsafe r3 = defpackage.cq.a
            long r5 = defpackage.ru2.p
            r4 = r15
            boolean r15 = r3.compareAndSwapObject(r4, r5, r7, r8)
            r14 = r7
            r7 = r4
            if (r15 == 0) goto L2b
        L2a:
            return r8
        L2b:
            java.lang.Object r15 = r3.getObjectVolatile(r7, r1)
            if (r15 == r14) goto L33
        L31:
            r15 = r7
            goto L0
        L33:
            r15 = r7
            r7 = r14
            goto L1d
        L36:
            r14 = r7
            r7 = r15
            boolean r15 = r7.k()
            if (r15 == 0) goto L3f
            return r0
        L3f:
            boolean r15 = r6 instanceof defpackage.r04
            if (r15 == 0) goto L72
            if (r9 == 0) goto L62
            r04 r6 = (defpackage.r04) r6
            ru2 r13 = r6.a
        L49:
            r12 = r8
            sun.misc.Unsafe r8 = defpackage.cq.a
            long r10 = defpackage.ru2.o
            boolean r15 = r8.compareAndSwapObject(r9, r10, r12, r13)
            r3 = r8
            r8 = r12
            if (r15 == 0) goto L5b
            r15 = r7
            r8 = r9
            r7 = r14
            r9 = r0
            goto Le
        L5b:
            java.lang.Object r15 = r3.getObjectVolatile(r9, r4)
            if (r15 == r8) goto L49
            goto L31
        L62:
            if (r8 == 0) goto L6e
            java.lang.Object r15 = r3.getObjectVolatile(r8, r1)
            r8 = r15
            ru2 r8 = (defpackage.ru2) r8
        L6b:
            r15 = r7
            r7 = r14
            goto Le
        L6e:
            defpackage.kp.x()
            return r0
        L72:
            r6.getClass()
            r15 = r6
            ru2 r15 = (defpackage.ru2) r15
            r9 = r8
            r8 = r15
            goto L6b
        L7b:
            defpackage.kp.x()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru2.f():ru2");
    }

    public final void g(ru2 ru2Var) {
        ru2 ru2Var2;
        while (true) {
            Unsafe unsafe = cq.a;
            long j = p;
            ru2 ru2Var3 = (ru2) unsafe.getObjectVolatile(ru2Var, j);
            if (this.h() != ru2Var) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = cq.a;
                ru2Var2 = this;
                ru2 ru2Var4 = ru2Var;
                if (unsafe2.compareAndSwapObject(ru2Var4, p, ru2Var3, ru2Var2)) {
                    if (ru2Var2.k()) {
                        ru2Var4.f();
                        return;
                    }
                    return;
                } else {
                    ru2Var = ru2Var4;
                    if (unsafe2.getObjectVolatile(ru2Var4, j) != ru2Var3) {
                        break;
                    } else {
                        this = ru2Var2;
                    }
                }
            }
            this = ru2Var2;
        }
    }

    public final Object h() {
        return cq.a.getObjectVolatile(this, o);
    }

    public final ru2 i() {
        Object h = h();
        r04 r04Var = h instanceof r04 ? (r04) h : null;
        if (r04Var != null) {
            return r04Var.a;
        }
        h.getClass();
        return (ru2) h;
    }

    public final ru2 j() {
        ru2 f = f();
        if (f != null) {
            return f;
        }
        Unsafe unsafe = cq.a;
        long j = p;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        while (true) {
            ru2 ru2Var = (ru2) objectVolatile;
            if (!ru2Var.k()) {
                return ru2Var;
            }
            objectVolatile = cq.a.getObjectVolatile(ru2Var, j);
        }
    }

    public boolean k() {
        return h() instanceof r04;
    }

    public String toString() {
        return new im2(this) + '@' + kp0.G(this);
    }
}
