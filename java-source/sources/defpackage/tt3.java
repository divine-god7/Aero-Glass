package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class tt3 implements l15, ux3 {
    public final av1 a;
    public final id0 b;
    public final boolean c;
    public final rp d;
    public volatile boolean e;

    public tt3(av1 av1Var, id0 id0Var, boolean z) {
        av1Var.getClass();
        this.a = av1Var;
        this.b = id0Var;
        this.c = z;
        this.d = new rp();
    }

    @Override // defpackage.l15
    public final Object a(k15 k15Var, pg1 pg1Var, rq4 rq4Var) {
        if (this.e) {
            or4.g0(21, "Connection is recycled");
            throw null;
        }
        rh0 rh0Var = rq4Var.p;
        rh0Var.getClass();
        yc0 yc0Var = (yc0) rh0Var.q(this.a);
        if (yc0Var != null && yc0Var.p == this) {
            return g(k15Var, pg1Var, rq4Var);
        }
        or4.g0(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    @Override // defpackage.l15
    public final Boolean b(ne0 ne0Var) {
        if (this.e) {
            or4.g0(21, "Connection is recycled");
            throw null;
        }
        rh0 rh0Var = ((pe0) ne0Var).p;
        rh0Var.getClass();
        yc0 yc0Var = (yc0) rh0Var.q(this.a);
        if (yc0Var != null && yc0Var.p == this) {
            return Boolean.valueOf(!this.d.isEmpty() || this.b.o.n());
        }
        or4.g0(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // defpackage.lt3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.lang.String r7, defpackage.bg1 r8, defpackage.pe0 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.st3
            if (r0 == 0) goto L13
            r0 = r9
            st3 r0 = (defpackage.st3) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w = r1
            goto L18
        L13:
            st3 r0 = new st3
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.u
            bi0 r1 = defpackage.bi0.o
            int r2 = r0.w
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L36
            if (r2 != r3) goto L30
            id0 r7 = r0.t
            bg1 r8 = r0.s
            java.lang.String r0 = r0.r
            defpackage.u42.R(r9)
            r9 = r7
            r7 = r0
            goto L65
        L30:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r6)
            return r4
        L36:
            defpackage.u42.R(r9)
            boolean r9 = r6.e
            r2 = 21
            if (r9 != 0) goto L8e
            rh0 r9 = r0.p
            r9.getClass()
            av1 r5 = r6.a
            ph0 r9 = r9.q(r5)
            yc0 r9 = (defpackage.yc0) r9
            if (r9 == 0) goto L88
            tt3 r9 = r9.p
            if (r9 != r6) goto L88
            id0 r9 = r6.b
            r0.r = r7
            r0.s = r8
            r0.t = r9
            r0.w = r3
            k93 r2 = r9.p
            java.lang.Object r0 = r2.b(r0)
            if (r0 != r1) goto L65
            return r1
        L65:
            mt3 r0 = new mt3     // Catch: java.lang.Throwable -> L7b
            id0 r1 = r6.b     // Catch: java.lang.Throwable -> L7b
            i54 r7 = r1.E(r7)     // Catch: java.lang.Throwable -> L7b
            r0.<init>(r6, r7)     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r6 = r8.k(r0)     // Catch: java.lang.Throwable -> L7d
            defpackage.b33.u(r0, r4)     // Catch: java.lang.Throwable -> L7b
            r9.e(r4)
            return r6
        L7b:
            r6 = move-exception
            goto L84
        L7d:
            r6 = move-exception
            throw r6     // Catch: java.lang.Throwable -> L7f
        L7f:
            r7 = move-exception
            defpackage.b33.u(r0, r6)     // Catch: java.lang.Throwable -> L7b
            throw r7     // Catch: java.lang.Throwable -> L7b
        L84:
            r9.e(r4)
            throw r6
        L88:
            java.lang.String r6 = "Attempted to use connection on a different coroutine"
            defpackage.or4.g0(r2, r6)
            throw r4
        L8e:
            java.lang.String r6 = "Connection is recycled"
            defpackage.or4.g0(r2, r6)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tt3.c(java.lang.String, bg1, pe0):java.lang.Object");
    }

    @Override // defpackage.ux3
    public final b54 d() {
        return this.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0055 A[Catch: all -> 0x0066, TryCatch #0 {all -> 0x0066, blocks: (B:11:0x004d, B:13:0x0055, B:18:0x0060, B:19:0x008f, B:23:0x0068, B:24:0x006e, B:25:0x006f, B:26:0x0075, B:27:0x007b), top: B:10:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b A[Catch: all -> 0x0066, TryCatch #0 {all -> 0x0066, blocks: (B:11:0x004d, B:13:0x0055, B:18:0x0060, B:19:0x008f, B:23:0x0068, B:24:0x006e, B:25:0x006f, B:26:0x0075, B:27:0x007b), top: B:10:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.k15 r7, defpackage.pe0 r8) {
        /*
            r6 = this;
            rp r0 = r6.d
            java.lang.String r1 = "SAVEPOINT '"
            boolean r2 = r8 instanceof defpackage.pt3
            if (r2 == 0) goto L17
            r2 = r8
            pt3 r2 = (defpackage.pt3) r2
            int r3 = r2.v
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.v = r3
            goto L1c
        L17:
            pt3 r2 = new pt3
            r2.<init>(r6, r8)
        L1c:
            java.lang.Object r8 = r2.t
            int r3 = r2.v
            r4 = 1
            id0 r6 = r6.b
            r5 = 0
            if (r3 == 0) goto L38
            if (r3 != r4) goto L32
            id0 r7 = r2.s
            k15 r2 = r2.r
            defpackage.u42.R(r8)
            r8 = r7
            r7 = r2
            goto L4d
        L32:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r6)
            return r5
        L38:
            defpackage.u42.R(r8)
            r2.r = r7
            r2.s = r6
            r2.v = r4
            k93 r8 = r6.p
            java.lang.Object r8 = r8.b(r2)
            bi0 r2 = defpackage.bi0.o
            if (r8 != r2) goto L4c
            return r2
        L4c:
            r8 = r6
        L4d:
            int r2 = r0.q     // Catch: java.lang.Throwable -> L66
            boolean r3 = r0.isEmpty()     // Catch: java.lang.Throwable -> L66
            if (r3 == 0) goto L7b
            int r7 = r7.ordinal()     // Catch: java.lang.Throwable -> L66
            if (r7 == 0) goto L75
            if (r7 == r4) goto L6f
            r1 = 2
            if (r7 != r1) goto L68
            java.lang.String r7 = "BEGIN EXCLUSIVE TRANSACTION"
            defpackage.or4.s(r6, r7)     // Catch: java.lang.Throwable -> L66
            goto L8f
        L66:
            r6 = move-exception
            goto L9d
        L68:
            u90 r6 = new u90     // Catch: java.lang.Throwable -> L66
            r7 = 0
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L66
            throw r6     // Catch: java.lang.Throwable -> L66
        L6f:
            java.lang.String r7 = "BEGIN IMMEDIATE TRANSACTION"
            defpackage.or4.s(r6, r7)     // Catch: java.lang.Throwable -> L66
            goto L8f
        L75:
            java.lang.String r7 = "BEGIN DEFERRED TRANSACTION"
            defpackage.or4.s(r6, r7)     // Catch: java.lang.Throwable -> L66
            goto L8f
        L7b:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L66
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L66
            r7.append(r2)     // Catch: java.lang.Throwable -> L66
            r1 = 39
            r7.append(r1)     // Catch: java.lang.Throwable -> L66
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L66
            defpackage.or4.s(r6, r7)     // Catch: java.lang.Throwable -> L66
        L8f:
            ot3 r6 = new ot3     // Catch: java.lang.Throwable -> L66
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L66
            r0.addLast(r6)     // Catch: java.lang.Throwable -> L66
            t45 r6 = defpackage.t45.a     // Catch: java.lang.Throwable -> L66
            r8.e(r5)
            return r6
        L9d:
            r8.e(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tt3.e(k15, pe0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0053 A[Catch: all -> 0x006c, TryCatch #0 {all -> 0x006c, blocks: (B:11:0x004d, B:13:0x0053, B:15:0x005d, B:17:0x0066, B:18:0x00a3, B:22:0x006e, B:23:0x0083, B:25:0x0089, B:26:0x008f, B:27:0x00a9, B:28:0x00b0), top: B:10:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a9 A[Catch: all -> 0x006c, TRY_ENTER, TryCatch #0 {all -> 0x006c, blocks: (B:11:0x004d, B:13:0x0053, B:15:0x005d, B:17:0x0066, B:18:0x00a3, B:22:0x006e, B:23:0x0083, B:25:0x0089, B:26:0x008f, B:27:0x00a9, B:28:0x00b0), top: B:10:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(boolean r8, defpackage.pe0 r9) {
        /*
            r7 = this;
            rp r0 = r7.d
            java.lang.String r1 = "ROLLBACK TRANSACTION TO SAVEPOINT '"
            java.lang.String r2 = "RELEASE SAVEPOINT '"
            boolean r3 = r9 instanceof defpackage.qt3
            if (r3 == 0) goto L19
            r3 = r9
            qt3 r3 = (defpackage.qt3) r3
            int r4 = r3.v
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.v = r4
            goto L1e
        L19:
            qt3 r3 = new qt3
            r3.<init>(r7, r9)
        L1e:
            java.lang.Object r9 = r3.t
            int r4 = r3.v
            r5 = 1
            id0 r7 = r7.b
            r6 = 0
            if (r4 == 0) goto L38
            if (r4 != r5) goto L32
            boolean r8 = r3.r
            id0 r3 = r3.s
            defpackage.u42.R(r9)
            goto L4d
        L32:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r7)
            return r6
        L38:
            defpackage.u42.R(r9)
            r3.s = r7
            r3.r = r8
            r3.v = r5
            k93 r9 = r7.p
            java.lang.Object r9 = r9.b(r3)
            bi0 r3 = defpackage.bi0.o
            if (r9 != r3) goto L4c
            return r3
        L4c:
            r3 = r7
        L4d:
            boolean r9 = r0.isEmpty()     // Catch: java.lang.Throwable -> L6c
            if (r9 != 0) goto La9
            java.lang.Object r9 = defpackage.a80.m0(r0)     // Catch: java.lang.Throwable -> L6c
            ot3 r9 = (defpackage.ot3) r9     // Catch: java.lang.Throwable -> L6c
            r4 = 39
            if (r8 == 0) goto L83
            r9.getClass()     // Catch: java.lang.Throwable -> L6c
            boolean r8 = r0.isEmpty()     // Catch: java.lang.Throwable -> L6c
            if (r8 == 0) goto L6e
            java.lang.String r8 = "END TRANSACTION"
            defpackage.or4.s(r7, r8)     // Catch: java.lang.Throwable -> L6c
            goto La3
        L6c:
            r7 = move-exception
            goto Lb1
        L6e:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6c
            r8.<init>(r2)     // Catch: java.lang.Throwable -> L6c
            int r9 = r9.a     // Catch: java.lang.Throwable -> L6c
            r8.append(r9)     // Catch: java.lang.Throwable -> L6c
            r8.append(r4)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L6c
            defpackage.or4.s(r7, r8)     // Catch: java.lang.Throwable -> L6c
            goto La3
        L83:
            boolean r8 = r0.isEmpty()     // Catch: java.lang.Throwable -> L6c
            if (r8 == 0) goto L8f
            java.lang.String r8 = "ROLLBACK TRANSACTION"
            defpackage.or4.s(r7, r8)     // Catch: java.lang.Throwable -> L6c
            goto La3
        L8f:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6c
            r8.<init>(r1)     // Catch: java.lang.Throwable -> L6c
            int r9 = r9.a     // Catch: java.lang.Throwable -> L6c
            r8.append(r9)     // Catch: java.lang.Throwable -> L6c
            r8.append(r4)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L6c
            defpackage.or4.s(r7, r8)     // Catch: java.lang.Throwable -> L6c
        La3:
            t45 r7 = defpackage.t45.a     // Catch: java.lang.Throwable -> L6c
            r3.e(r6)
            return r7
        La9:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L6c
            java.lang.String r8 = "Not in a transaction"
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L6c
            throw r7     // Catch: java.lang.Throwable -> L6c
        Lb1:
            r3.e(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tt3.f(boolean, pe0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x007b, code lost:
    
        if (r12 != r7) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0069, code lost:
    
        if (e(r10, r0) == r7) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(defpackage.k15 r10, defpackage.pg1 r11, defpackage.pe0 r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof defpackage.rt3
            if (r0 == 0) goto L13
            r0 = r12
            rt3 r0 = (defpackage.rt3) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w = r1
            goto L18
        L13:
            rt3 r0 = new rt3
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.u
            int r1 = r0.w
            r2 = 0
            r3 = 5
            r4 = 3
            r5 = 2
            r6 = 1
            bi0 r7 = defpackage.bi0.o
            if (r1 == 0) goto L5a
            if (r1 == r6) goto L51
            if (r1 == r5) goto L49
            if (r1 == r4) goto L43
            r9 = 4
            if (r1 == r9) goto L43
            if (r1 == r3) goto L36
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r9)
            return r2
        L36:
            java.lang.Throwable r9 = r0.s
            java.lang.Object r10 = r0.r
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            defpackage.u42.R(r12)     // Catch: android.database.SQLException -> L41
            goto La5
        L41:
            r11 = move-exception
            goto La0
        L43:
            java.lang.Object r9 = r0.r
            defpackage.u42.R(r12)
            return r9
        L49:
            boolean r6 = r0.t
            defpackage.u42.R(r12)     // Catch: java.lang.Throwable -> L4f
            goto L7e
        L4f:
            r10 = move-exception
            goto L8a
        L51:
            java.lang.Object r10 = r0.r
            r11 = r10
            pg1 r11 = (defpackage.pg1) r11
            defpackage.u42.R(r12)
            goto L6c
        L5a:
            defpackage.u42.R(r12)
            if (r10 != 0) goto L61
            k15 r10 = defpackage.k15.o
        L61:
            r0.r = r11
            r0.w = r6
            java.lang.Object r10 = r9.e(r10, r0)
            if (r10 != r7) goto L6c
            goto L99
        L6c:
            nt3 r10 = new nt3     // Catch: java.lang.Throwable -> L4f
            r10.<init>(r9)     // Catch: java.lang.Throwable -> L4f
            r0.r = r2     // Catch: java.lang.Throwable -> L4f
            r0.t = r6     // Catch: java.lang.Throwable -> L4f
            r0.w = r5     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r12 = r11.f(r10, r0)     // Catch: java.lang.Throwable -> L4f
            if (r12 != r7) goto L7e
            goto L99
        L7e:
            r0.r = r12
            r0.w = r4
            java.lang.Object r9 = r9.f(r6, r0)
            if (r9 != r7) goto L89
            goto L99
        L89:
            return r12
        L8a:
            throw r10     // Catch: java.lang.Throwable -> L8b
        L8b:
            r11 = move-exception
            r0.r = r10     // Catch: android.database.SQLException -> L9c
            r0.s = r11     // Catch: android.database.SQLException -> L9c
            r0.w = r3     // Catch: android.database.SQLException -> L9c
            r12 = 0
            java.lang.Object r9 = r9.f(r12, r0)     // Catch: android.database.SQLException -> L9c
            if (r9 != r7) goto L9a
        L99:
            return r7
        L9a:
            r9 = r11
            goto La5
        L9c:
            r9 = move-exception
            r8 = r11
            r11 = r9
            r9 = r8
        La0:
            if (r10 == 0) goto La6
            defpackage.aw6.a(r10, r11)
        La5:
            throw r9
        La6:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tt3.g(k15, pg1, pe0):java.lang.Object");
    }
}
