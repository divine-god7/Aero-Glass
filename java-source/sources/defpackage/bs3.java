package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bs3 {
    public final c23 a;
    public final xv1 b;
    public final th0 c;

    public bs3(c23 c23Var, xv1 xv1Var) {
        lq0 lq0Var = vw0.a;
        bq0 bq0Var = bq0.q;
        bq0Var.getClass();
        this.a = c23Var;
        this.b = xv1Var;
        this.c = bq0Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(1:(1:(4:12|13|14|15)(2:17|18))(3:19|20|21))(1:24))(1:33)|25|(2:27|28)(2:29|(2:31|23)(2:32|21))))|38|6|7|(0)(0)|25|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0087, code lost:
    
        if (defpackage.g26.d(r10, r9, (defpackage.z24) r11, r0) != r7) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0057, code lost:
    
        if (r11 == r7) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0065 A[Catch: RemoteException | RuntimeException | y24 -> 0x008b, RemoteException | RuntimeException | y24 -> 0x008b, RemoteException | RuntimeException | y24 -> 0x008b, CancellationException -> 0x0090, TRY_ENTER, TryCatch #0 {CancellationException -> 0x0090, blocks: (B:12:0x002b, B:20:0x0039, B:21:0x0079, B:29:0x0065), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(android.app.Activity r10, defpackage.pe0 r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof defpackage.as3
            if (r0 == 0) goto L13
            r0 = r11
            as3 r0 = (defpackage.as3) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w = r1
            goto L18
        L13:
            as3 r0 = new as3
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.u
            int r1 = r0.w
            r2 = 3
            r3 = 2
            r4 = 0
            r5 = 1
            r6 = 0
            bi0 r7 = defpackage.bi0.o
            if (r1 == 0) goto L43
            if (r1 == r5) goto L3d
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2f
            defpackage.u42.R(r11)     // Catch: java.lang.Throwable -> L8b java.util.concurrent.CancellationException -> L90
            goto L8a
        L2f:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r9)
            return r6
        L35:
            android.app.Activity r9 = r0.t
            c23 r10 = r0.s
            defpackage.u42.R(r11)     // Catch: java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.util.concurrent.CancellationException -> L90
            goto L79
        L3d:
            android.app.Activity r10 = r0.r
            defpackage.u42.R(r11)
            goto L5a
        L43:
            defpackage.u42.R(r11)
            j8 r11 = new j8
            r1 = 11
            r11.<init>(r9, r6, r1)
            r0.r = r10
            r0.w = r5
            th0 r1 = r9.c
            java.lang.Object r11 = defpackage.kp0.Z(r1, r11, r0)
            if (r11 != r7) goto L5a
            goto L89
        L5a:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 != 0) goto L65
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            return r9
        L65:
            c23 r9 = r9.a     // Catch: java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.util.concurrent.CancellationException -> L90
            r0.r = r6     // Catch: java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.util.concurrent.CancellationException -> L90
            r0.s = r9     // Catch: java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.util.concurrent.CancellationException -> L90
            r0.t = r10     // Catch: java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.util.concurrent.CancellationException -> L90
            r0.w = r3     // Catch: java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.util.concurrent.CancellationException -> L90
            java.lang.Object r11 = defpackage.g26.e(r9, r0)     // Catch: java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.util.concurrent.CancellationException -> L90
            if (r11 != r7) goto L76
            goto L89
        L76:
            r8 = r10
            r10 = r9
            r9 = r8
        L79:
            z24 r11 = (defpackage.z24) r11     // Catch: java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.util.concurrent.CancellationException -> L90
            r0.r = r6     // Catch: java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.util.concurrent.CancellationException -> L90
            r0.s = r6     // Catch: java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.util.concurrent.CancellationException -> L90
            r0.t = r6     // Catch: java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.util.concurrent.CancellationException -> L90
            r0.w = r2     // Catch: java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.util.concurrent.CancellationException -> L90
            java.lang.Object r9 = defpackage.g26.d(r10, r9, r11, r0)     // Catch: java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.lang.Throwable -> L8b java.util.concurrent.CancellationException -> L90
            if (r9 != r7) goto L8a
        L89:
            return r7
        L8a:
            r4 = r5
        L8b:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r4)
            return r9
        L90:
            r9 = move-exception
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bs3.a(android.app.Activity, pe0):java.lang.Object");
    }
}
