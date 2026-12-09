package defpackage;

import java.io.File;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class p03 {
    public final File a;
    public final la b;
    public volatile boolean c;

    public p03(File file, la laVar) {
        this.a = file;
        this.b = laVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.File] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.qc r7, defpackage.pe0 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.o03
            if (r0 == 0) goto L13
            r0 = r8
            o03 r0 = (defpackage.o03) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            o03 r0 = new o03
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.r
            bi0 r1 = defpackage.bi0.o
            int r2 = r0.t
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L31
            if (r2 != r4) goto L2a
            defpackage.u42.R(r8)     // Catch: java.lang.Throwable -> L28
            goto L81
        L28:
            r7 = move-exception
            goto L89
        L2a:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r6)
            r6 = 0
            return r6
        L31:
            defpackage.u42.R(r8)
            java.io.File r8 = r6.a     // Catch: java.io.IOException -> L76
            boolean r8 = r8.exists()     // Catch: java.io.IOException -> L76
            if (r8 == 0) goto L6b
            java.io.File r8 = r6.a     // Catch: java.lang.Throwable -> L54
            java.lang.String r8 = defpackage.a81.R(r8)     // Catch: java.lang.Throwable -> L54
            java.lang.CharSequence r8 = defpackage.ko4.S(r8)     // Catch: java.lang.Throwable -> L54
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L54
            int r8 = java.lang.Integer.parseInt(r8)     // Catch: java.lang.Throwable -> L54
            java.lang.Integer r2 = new java.lang.Integer     // Catch: java.lang.Throwable -> L54
            r2.<init>(r8)     // Catch: java.lang.Throwable -> L54
            goto L5a
        L54:
            r8 = move-exception
            k24 r2 = new k24     // Catch: java.io.IOException -> L76
            r2.<init>(r8)     // Catch: java.io.IOException -> L76
        L5a:
            java.lang.Integer r8 = new java.lang.Integer     // Catch: java.io.IOException -> L76
            r8.<init>(r3)     // Catch: java.io.IOException -> L76
            boolean r5 = r2 instanceof defpackage.k24     // Catch: java.io.IOException -> L76
            if (r5 == 0) goto L64
            r2 = r8
        L64:
            java.lang.Number r2 = (java.lang.Number) r2     // Catch: java.io.IOException -> L76
            int r8 = r2.intValue()     // Catch: java.io.IOException -> L76
            goto L6c
        L6b:
            r8 = r3
        L6c:
            java.io.File r2 = r6.a     // Catch: java.io.IOException -> L76
            int r8 = r8 + r4
            java.lang.String r8 = java.lang.String.valueOf(r8)     // Catch: java.io.IOException -> L76
            defpackage.a81.U(r2, r8)     // Catch: java.io.IOException -> L76
        L76:
            r6.c = r4
            r0.t = r4     // Catch: java.lang.Throwable -> L28
            java.lang.Object r8 = r7.k(r0)     // Catch: java.lang.Throwable -> L28
            if (r8 != r1) goto L81
            return r1
        L81:
            r6.c = r3
            java.io.File r6 = r6.a
            r6.delete()
            return r8
        L89:
            r6.c = r3
            java.io.File r6 = r6.a
            r6.delete()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p03.a(qc, pe0):java.lang.Object");
    }

    public final boolean b() {
        Object k24Var;
        if (this.c || !this.a.exists()) {
            return false;
        }
        int ordinal = ((n03) this.b.a()).ordinal();
        if (ordinal == 0) {
            return true;
        }
        if (ordinal == 1) {
            this.a.delete();
            return false;
        }
        if (ordinal != 2) {
            g24.c();
            return false;
        }
        try {
            k24Var = Integer.valueOf(Integer.parseInt(ko4.S(a81.R(this.a)).toString()));
        } catch (Throwable th) {
            k24Var = new k24(th);
        }
        if (k24Var instanceof k24) {
            k24Var = 2;
        }
        return ((Number) k24Var).intValue() >= 2;
    }
}
