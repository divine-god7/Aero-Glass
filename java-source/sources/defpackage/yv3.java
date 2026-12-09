package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class yv3 implements w83, ai0 {
    public final /* synthetic */ w83 o;
    public final rh0 p;

    public yv3(w83 w83Var, rh0 rh0Var) {
        this.o = w83Var;
        this.p = rh0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(defpackage.zf1 r5, defpackage.pe0 r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.xv3
            if (r0 == 0) goto L13
            r0 = r6
            xv3 r0 = (defpackage.xv3) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            xv3 r0 = new xv3
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r4 = r0.s
            int r6 = r0.u
            r1 = 1
            if (r6 == 0) goto L2f
            if (r6 == r1) goto L27
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            return
        L27:
            zf1 r5 = r0.r
            defpackage.u42.R(r4)     // Catch: java.lang.Throwable -> L2d
            goto L4b
        L2d:
            r4 = move-exception
            goto L51
        L2f:
            defpackage.u42.R(r4)
            r0.r = r5     // Catch: java.lang.Throwable -> L2d
            r0.u = r1     // Catch: java.lang.Throwable -> L2d
            x30 r4 = new x30     // Catch: java.lang.Throwable -> L2d
            ne0 r6 = defpackage.n63.E(r0)     // Catch: java.lang.Throwable -> L2d
            r4.<init>(r1, r6)     // Catch: java.lang.Throwable -> L2d
            r4.u()     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r4 = r4.t()     // Catch: java.lang.Throwable -> L2d
            bi0 r6 = defpackage.bi0.o
            if (r4 != r6) goto L4b
            return
        L4b:
            qd2 r4 = new qd2     // Catch: java.lang.Throwable -> L2d
            r4.<init>()     // Catch: java.lang.Throwable -> L2d
            throw r4     // Catch: java.lang.Throwable -> L2d
        L51:
            r5.a()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv3.b(zf1, pe0):void");
    }

    @Override // defpackage.hn4
    public final Object getValue() {
        return this.o.getValue();
    }

    @Override // defpackage.ai0
    public final rh0 j() {
        return this.p;
    }

    @Override // defpackage.w83
    public final void setValue(Object obj) {
        this.o.setValue(obj);
    }
}
