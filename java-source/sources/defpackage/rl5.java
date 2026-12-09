package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rl5 implements eo0 {
    public final gu3 a;

    public rl5(gu3 gu3Var) {
        this.a = gu3Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:(2:3|(6:5|6|7|(1:(1:(3:11|12|13)(2:15|16))(1:17))(3:21|22|(2:24|25))|18|19))|7|(0)(0)|18|19) */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0046, code lost:
    
        r5 = r5.a.b();
        r0.t = 2;
        r7 = defpackage.e44.A(r5, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0052, code lost:
    
        if (r7 != r4) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // defpackage.eo0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.pg1 r6, defpackage.pe0 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof defpackage.ql5
            if (r0 == 0) goto L13
            r0 = r7
            ql5 r0 = (defpackage.ql5) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            ql5 r0 = new ql5
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.r
            int r1 = r0.t
            gu3 r5 = r5.a
            r2 = 2
            r3 = 1
            bi0 r4 = defpackage.bi0.o
            if (r1 == 0) goto L37
            if (r1 == r3) goto L33
            if (r1 != r2) goto L2c
            defpackage.u42.R(r7)     // Catch: java.io.IOException -> L58
            goto L55
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r5)
            r5 = 0
            return r5
        L33:
            defpackage.u42.R(r7)     // Catch: java.io.IOException -> L46
            goto L43
        L37:
            defpackage.u42.R(r7)
            r0.t = r3     // Catch: java.io.IOException -> L46
            java.lang.Object r7 = r5.a(r6, r0)     // Catch: java.io.IOException -> L46
            if (r7 != r4) goto L43
            goto L54
        L43:
            m83 r7 = (defpackage.m83) r7     // Catch: java.io.IOException -> L46
            return r7
        L46:
            eo0 r5 = r5.a     // Catch: java.io.IOException -> L58
            ha1 r5 = r5.b()     // Catch: java.io.IOException -> L58
            r0.t = r2     // Catch: java.io.IOException -> L58
            java.lang.Object r7 = defpackage.e44.A(r5, r0)     // Catch: java.io.IOException -> L58
            if (r7 != r4) goto L55
        L54:
            return r4
        L55:
            m83 r7 = (defpackage.m83) r7     // Catch: java.io.IOException -> L58
            goto L5d
        L58:
            m83 r7 = new m83
            r7.<init>(r3)
        L5d:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl5.a(pg1, pe0):java.lang.Object");
    }

    @Override // defpackage.eo0
    public final ha1 b() {
        return this.a.a.b();
    }
}
