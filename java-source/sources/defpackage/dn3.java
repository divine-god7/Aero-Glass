package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class dn3 implements l15, ux3 {
    public final pg1 a;
    public final b54 b;
    public final AtomicInteger c;
    public k15 d;

    public dn3(pg1 pg1Var, b54 b54Var) {
        b54Var.getClass();
        this.a = pg1Var;
        this.b = b54Var;
        this.c = new AtomicInteger(0);
    }

    @Override // defpackage.l15
    public final Object a(k15 k15Var, pg1 pg1Var, rq4 rq4Var) {
        return this.a.f(new j40(this, k15Var, pg1Var, null, (byte) 1), rq4Var);
    }

    @Override // defpackage.l15
    public final Boolean b(ne0 ne0Var) {
        return Boolean.valueOf(this.d != null || this.b.n());
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0046, code lost:
    
        if (r9 == r5) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // defpackage.lt3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.lang.String r7, defpackage.bg1 r8, defpackage.pe0 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.bn3
            if (r0 == 0) goto L13
            r0 = r9
            bn3 r0 = (defpackage.bn3) r0
            int r1 = r0.v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.v = r1
            goto L18
        L13:
            bn3 r0 = new bn3
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.t
            int r1 = r0.v
            r2 = 2
            r3 = 1
            r4 = 0
            bi0 r5 = defpackage.bi0.o
            if (r1 == 0) goto L39
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.u42.R(r9)
            return r9
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r6)
            return r4
        L31:
            bg1 r8 = r0.s
            java.lang.String r7 = r0.r
            defpackage.u42.R(r9)
            goto L49
        L39:
            defpackage.u42.R(r9)
            r0.r = r7
            r0.s = r8
            r0.v = r3
            java.lang.Boolean r9 = r6.b(r0)
            if (r9 != r5) goto L49
            goto L64
        L49:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L66
            cn3 r9 = new cn3
            r9.<init>(r6, r7, r8, r4)
            r0.r = r4
            r0.s = r4
            r0.v = r2
            pg1 r6 = r6.a
            java.lang.Object r6 = r6.f(r9, r0)
            if (r6 != r5) goto L65
        L64:
            return r5
        L65:
            return r6
        L66:
            b54 r6 = r6.b
            i54 r6 = r6.E(r7)
            java.lang.Object r7 = r8.k(r6)     // Catch: java.lang.Throwable -> L74
            defpackage.b33.u(r6, r4)
            return r7
        L74:
            r7 = move-exception
            throw r7     // Catch: java.lang.Throwable -> L76
        L76:
            r8 = move-exception
            defpackage.b33.u(r6, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn3.c(java.lang.String, bg1, pe0):java.lang.Object");
    }

    @Override // defpackage.ux3
    public final b54 d() {
        return this.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.k15 r8, defpackage.pg1 r9, defpackage.pe0 r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof defpackage.an3
            if (r0 == 0) goto L13
            r0 = r10
            an3 r0 = (defpackage.an3) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            an3 r0 = new an3
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.s
            int r1 = r0.u
            java.lang.String r2 = "ROLLBACK TRANSACTION"
            r3 = 0
            java.util.concurrent.atomic.AtomicInteger r4 = r7.c
            r5 = 1
            b54 r6 = r7.b
            if (r1 == 0) goto L36
            if (r1 != r5) goto L30
            boolean r5 = r0.r
            defpackage.u42.R(r10)     // Catch: java.lang.Throwable -> L2e
            goto L73
        L2e:
            r8 = move-exception
            goto L87
        L30:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r7)
            return r3
        L36:
            defpackage.u42.R(r10)
            int r10 = r8.ordinal()
            if (r10 == 0) goto L54
            if (r10 == r5) goto L4e
            r1 = 2
            if (r10 != r1) goto L4a
            java.lang.String r10 = "BEGIN EXCLUSIVE TRANSACTION"
            defpackage.or4.s(r6, r10)
            goto L59
        L4a:
            defpackage.kp.r()
            return r3
        L4e:
            java.lang.String r10 = "BEGIN IMMEDIATE TRANSACTION"
            defpackage.or4.s(r6, r10)
            goto L59
        L54:
            java.lang.String r10 = "BEGIN DEFERRED TRANSACTION"
            defpackage.or4.s(r6, r10)
        L59:
            int r10 = r4.incrementAndGet()
            if (r10 <= 0) goto L61
            r7.d = r8
        L61:
            zm3 r8 = new zm3     // Catch: java.lang.Throwable -> L2e
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L2e
            r0.r = r5     // Catch: java.lang.Throwable -> L2e
            r0.u = r5     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r10 = r9.f(r8, r0)     // Catch: java.lang.Throwable -> L2e
            bi0 r8 = defpackage.bi0.o
            if (r10 != r8) goto L73
            return r8
        L73:
            int r8 = r4.decrementAndGet()
            if (r8 != 0) goto L7b
            r7.d = r3
        L7b:
            if (r5 == 0) goto L83
            java.lang.String r7 = "END TRANSACTION"
            defpackage.or4.s(r6, r7)
            return r10
        L83:
            defpackage.or4.s(r6, r2)
            return r10
        L87:
            throw r8     // Catch: java.lang.Throwable -> L88
        L88:
            r9 = move-exception
            int r10 = r4.decrementAndGet()     // Catch: android.database.SQLException -> L92
            if (r10 != 0) goto L94
            r7.d = r3     // Catch: android.database.SQLException -> L92
            goto L94
        L92:
            r7 = move-exception
            goto L98
        L94:
            defpackage.or4.s(r6, r2)     // Catch: android.database.SQLException -> L92
            goto L9b
        L98:
            defpackage.aw6.a(r8, r7)
        L9b:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn3.e(k15, pg1, pe0):java.lang.Object");
    }
}
