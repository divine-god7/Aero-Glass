package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class xc0 extends i10 {
    public final b10 F;

    public xc0(int i, b10 b10Var) {
        super(i);
        this.F = b10Var;
        if (b10Var == b10.o) {
            kp.h("This implementation does not support suspension for senders, use ", fz3.a(i10.class).c(), " instead");
            throw null;
        }
        if (i >= 1) {
            return;
        }
        k64.a(ru3.k(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
        throw null;
    }

    @Override // defpackage.i10
    public final boolean A() {
        return this.F == b10.p;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object O(java.lang.Object r16, boolean r17) {
        /*
            r15 = this;
            b10 r1 = r15.F
            b10 r2 = defpackage.b10.q
            t45 r8 = defpackage.t45.a
            if (r1 != r2) goto L17
            java.lang.Object r0 = super.c(r16)
            boolean r1 = r0 instanceof defpackage.g50
            if (r1 == 0) goto L16
            boolean r1 = r0 instanceof defpackage.f50
            if (r1 == 0) goto L15
            goto L16
        L15:
            return r8
        L16:
            return r0
        L17:
            m04 r6 = defpackage.k10.d
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = defpackage.i10.t
            java.lang.Object r1 = r1.get(r15)
            i50 r1 = (defpackage.i50) r1
        L21:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = defpackage.i10.p
            long r2 = r2.getAndIncrement(r15)
            r4 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r4 = r4 & r2
            r7 = 0
            boolean r7 = r15.w(r7, r2)
            int r9 = defpackage.k10.b
            long r10 = (long) r9
            long r2 = r4 / r10
            long r12 = r4 % r10
            int r12 = (int) r12
            long r13 = r1.s
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 == 0) goto L53
            i50 r2 = r15.j(r2, r1)
            if (r2 != 0) goto L52
            if (r7 == 0) goto L21
            java.lang.Throwable r0 = r15.q()
            f50 r1 = new f50
            r1.<init>(r0)
            return r1
        L52:
            r1 = r2
        L53:
            r0 = r15
            r3 = r16
            r2 = r12
            int r12 = r0.L(r1, r2, r3, r4, r6, r7)
            if (r12 == 0) goto Lb3
            r3 = 1
            if (r12 == r3) goto Lb2
            r3 = 2
            r13 = 0
            if (r12 == r3) goto L8d
            r2 = 3
            if (r12 == r2) goto L87
            r2 = 4
            if (r12 == r2) goto L72
            r2 = 5
            if (r12 == r2) goto L6e
            goto L21
        L6e:
            r1.a()
            goto L21
        L72:
            long r2 = r15.p()
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 >= 0) goto L7d
            r1.a()
        L7d:
            java.lang.Throwable r0 = r15.q()
            f50 r1 = new f50
            r1.<init>(r0)
            return r1
        L87:
            java.lang.String r0 = "unexpected"
            defpackage.kp.w(r0)
            return r13
        L8d:
            if (r7 == 0) goto L9c
            r1.i()
            java.lang.Throwable r0 = r15.q()
            f50 r1 = new f50
            r1.<init>(r0)
            return r1
        L9c:
            boolean r3 = r6 instanceof defpackage.c95
            if (r3 == 0) goto La3
            r13 = r6
            c95 r13 = (defpackage.c95) r13
        La3:
            if (r13 == 0) goto Laa
            int r12 = r2 + r9
            r13.a(r1, r12)
        Laa:
            long r3 = r1.s
            long r3 = r3 * r10
            long r1 = (long) r2
            long r3 = r3 + r1
            r15.g(r3)
        Lb2:
            return r8
        Lb3:
            r1.a()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc0.O(java.lang.Object, boolean):java.lang.Object");
    }

    @Override // defpackage.i10, defpackage.pb4
    public final Object a(ne0 ne0Var, Object obj) {
        if (O(obj, true) instanceof f50) {
            throw q();
        }
        return t45.a;
    }

    @Override // defpackage.i10, defpackage.pb4
    public final Object c(Object obj) {
        return O(obj, false);
    }
}
