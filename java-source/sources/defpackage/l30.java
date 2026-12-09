package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class l30 extends x40 {
    public final pg1 s;

    public l30(pg1 pg1Var, rh0 rh0Var, int i, b10 b10Var) {
        super(pg1Var, rh0Var, i, b10Var);
        this.s = pg1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // defpackage.x40, defpackage.w40
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.zv3 r5, defpackage.ne0 r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.k30
            if (r0 == 0) goto L13
            r0 = r6
            k30 r0 = (defpackage.k30) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L1a
        L13:
            k30 r0 = new k30
            pe0 r6 = (defpackage.pe0) r6
            r0.<init>(r4, r6)
        L1a:
            java.lang.Object r6 = r0.s
            int r1 = r0.u
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L2a
            zv3 r5 = r0.r
            defpackage.u42.R(r6)
            goto L40
        L2a:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            return r2
        L30:
            defpackage.u42.R(r6)
            r0.r = r5
            r0.u = r3
            java.lang.Object r4 = super.d(r5, r0)
            bi0 r6 = defpackage.bi0.o
            if (r4 != r6) goto L40
            return r6
        L40:
            i10 r4 = r5.s
            boolean r4 = r4.y()
            if (r4 == 0) goto L4b
            t45 r4 = defpackage.t45.a
            return r4
        L4b:
            java.lang.String r4 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            defpackage.kp.w(r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l30.d(zv3, ne0):java.lang.Object");
    }

    @Override // defpackage.x40, defpackage.w40
    public final w40 e(rh0 rh0Var, int i, b10 b10Var) {
        return new l30(this.s, rh0Var, i, b10Var);
    }
}
