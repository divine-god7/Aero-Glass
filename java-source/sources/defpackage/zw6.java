package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class zw6 {
    public static final va1 a(ha1 ha1Var, ng2 ng2Var) {
        return new va1(ha1Var, ng2Var, (byte) 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.io.Serializable b(defpackage.ha1 r4, defpackage.ia1 r5, defpackage.pe0 r6) {
        /*
            boolean r0 = r6 instanceof defpackage.wa1
            if (r0 == 0) goto L13
            r0 = r6
            wa1 r0 = (defpackage.wa1) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            wa1 r0 = new wa1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.s
            int r1 = r0.t
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L30
            if (r1 != r2) goto L2a
            ez3 r4 = r0.r
            defpackage.u42.R(r6)     // Catch: java.lang.Throwable -> L28
            return r3
        L28:
            r5 = move-exception
            goto L4d
        L2a:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            return r3
        L30:
            defpackage.u42.R(r6)
            ez3 r6 = new ez3
            r6.<init>()
            m10 r1 = new m10     // Catch: java.lang.Throwable -> L4b
            r1.<init>(r5, r6)     // Catch: java.lang.Throwable -> L4b
            r0.r = r6     // Catch: java.lang.Throwable -> L4b
            r0.t = r2     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r4 = r4.b(r1, r0)     // Catch: java.lang.Throwable -> L4b
            bi0 r5 = defpackage.bi0.o
            if (r4 != r5) goto L4a
            return r5
        L4a:
            return r3
        L4b:
            r5 = move-exception
            r4 = r6
        L4d:
            java.lang.Object r4 = r4.o
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            if (r4 == 0) goto L59
            boolean r6 = r4.equals(r5)
            if (r6 != 0) goto L7c
        L59:
            rh0 r6 = r0.p
            r6.getClass()
            c53 r0 = defpackage.c53.x
            ph0 r6 = r6.q(r0)
            yb2 r6 = (defpackage.yb2) r6
            if (r6 == 0) goto L7d
            boolean r0 = r6.isCancelled()
            if (r0 != 0) goto L6f
            goto L7d
        L6f:
            java.util.concurrent.CancellationException r6 = r6.s()
            if (r6 == 0) goto L7d
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L7c
            goto L7d
        L7c:
            throw r5
        L7d:
            if (r4 != 0) goto L80
            return r5
        L80:
            boolean r6 = r5 instanceof java.util.concurrent.CancellationException
            if (r6 == 0) goto L88
            defpackage.aw6.a(r4, r5)
            throw r4
        L88:
            defpackage.aw6.a(r5, r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zw6.b(ha1, ia1, pe0):java.io.Serializable");
    }
}
