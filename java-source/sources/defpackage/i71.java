package defpackage;

import java.io.FileInputStream;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class i71 extends rq4 implements bg1 {
    public FileInputStream s;
    public byte t;
    public final /* synthetic */ j71 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i71(j71 j71Var, ne0 ne0Var) {
        super(1, ne0Var);
        this.u = j71Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        return new i71(this.u, (ne0) obj).t(t45.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0039, code lost:
    
        if (r8 == r5) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r8) {
        /*
            r7 = this;
            byte r0 = r7.t
            r1 = 2
            r2 = 1
            j71 r3 = r7.u
            r4 = 0
            bi0 r5 = defpackage.bi0.o
            if (r0 == 0) goto L25
            if (r0 == r2) goto L1d
            if (r0 != r1) goto L17
            java.io.FileInputStream r7 = r7.s
            defpackage.u42.R(r8)     // Catch: java.lang.Throwable -> L15
            goto L65
        L15:
            r8 = move-exception
            goto L6f
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r7)
            return r4
        L1d:
            java.io.FileInputStream r0 = r7.s
            defpackage.u42.R(r8)     // Catch: java.lang.Throwable -> L23
            goto L3c
        L23:
            r8 = move-exception
            goto L40
        L25:
            defpackage.u42.R(r8)
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.io.FileNotFoundException -> L46
            java.io.File r8 = r3.a     // Catch: java.io.FileNotFoundException -> L46
            r0.<init>(r8)     // Catch: java.io.FileNotFoundException -> L46
            cc4 r8 = r3.b     // Catch: java.lang.Throwable -> L23
            r7.s = r0     // Catch: java.lang.Throwable -> L23
            r7.t = r2     // Catch: java.lang.Throwable -> L23
            java.lang.Object r8 = r8.s(r0)     // Catch: java.lang.Throwable -> L23
            if (r8 != r5) goto L3c
            goto L61
        L3c:
            defpackage.kp0.w(r0, r4)     // Catch: java.io.FileNotFoundException -> L46
            return r8
        L40:
            throw r8     // Catch: java.lang.Throwable -> L41
        L41:
            r2 = move-exception
            defpackage.kp0.w(r0, r8)     // Catch: java.io.FileNotFoundException -> L46
            throw r2     // Catch: java.io.FileNotFoundException -> L46
        L46:
            java.io.File r8 = r3.a
            cc4 r0 = r3.b
            boolean r8 = r8.exists()
            if (r8 == 0) goto L86
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L69
            java.io.File r2 = r3.a     // Catch: java.lang.Exception -> L69
            r8.<init>(r2)     // Catch: java.lang.Exception -> L69
            r7.s = r8     // Catch: java.lang.Throwable -> L6b
            r7.t = r1     // Catch: java.lang.Throwable -> L6b
            java.lang.Object r7 = r0.s(r8)     // Catch: java.lang.Throwable -> L6b
            if (r7 != r5) goto L62
        L61:
            return r5
        L62:
            r6 = r8
            r8 = r7
            r7 = r6
        L65:
            defpackage.kp0.w(r7, r4)     // Catch: java.lang.Exception -> L69
            goto L8a
        L69:
            r7 = move-exception
            goto L75
        L6b:
            r7 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        L6f:
            throw r8     // Catch: java.lang.Throwable -> L70
        L70:
            r0 = move-exception
            defpackage.kp0.w(r7, r8)     // Catch: java.lang.Exception -> L69
            throw r0     // Catch: java.lang.Exception -> L69
        L75:
            boolean r8 = r7 instanceof java.io.FileNotFoundException
            if (r8 == 0) goto L85
            java.io.File r8 = r3.a
            java.lang.String r8 = r8.getParent()
            java.io.FileNotFoundException r7 = (java.io.FileNotFoundException) r7
            java.lang.Exception r7 = defpackage.zt6.a(r8, r7)
        L85:
            throw r7
        L86:
            java.lang.Object r8 = r0.f()
        L8a:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i71.t(java.lang.Object):java.lang.Object");
    }
}
