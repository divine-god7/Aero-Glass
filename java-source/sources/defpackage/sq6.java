package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class sq6 {
    public static final ia1 a(ia1 ia1Var, rh0 rh0Var) {
        return !(ia1Var instanceof qb4) ? ia1Var instanceof ob3 ? ia1Var : new qf(ia1Var, rh0Var) : ia1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(defpackage.rh0 r5, java.lang.Object r6, java.lang.Object r7, defpackage.pg1 r8, defpackage.ne0 r9) {
        /*
            boolean r0 = r9 instanceof defpackage.y40
            if (r0 == 0) goto L13
            r0 = r9
            y40 r0 = (defpackage.y40) r0
            int r1 = r0.v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.v = r1
            goto L18
        L13:
            y40 r0 = new y40
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.u
            int r1 = r0.v
            r2 = 1
            if (r1 == 0) goto L38
            if (r1 != r2) goto L31
            java.lang.Object r5 = r0.t
            rh0 r6 = r0.s
            defpackage.u42.R(r9)     // Catch: java.lang.Throwable -> L2b
            r7 = r5
            r5 = r6
            goto L64
        L2b:
            r7 = move-exception
            r4 = r7
            r7 = r5
            r5 = r6
            r6 = r4
            goto L68
        L31:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r5)
            r5 = 0
            return r5
        L38:
            defpackage.u42.R(r9)
            java.lang.Object r7 = defpackage.u42.W(r5, r7)
            r0.r = r6     // Catch: java.lang.Throwable -> L54
            r0.s = r5     // Catch: java.lang.Throwable -> L54
            r0.t = r7     // Catch: java.lang.Throwable -> L54
            r0.v = r2     // Catch: java.lang.Throwable -> L54
            mm4 r9 = new mm4     // Catch: java.lang.Throwable -> L54
            r9.<init>(r0, r5)     // Catch: java.lang.Throwable -> L54
            if (r8 != 0) goto L56
            java.lang.Object r6 = defpackage.n63.T(r8, r6, r9)     // Catch: java.lang.Throwable -> L54
        L52:
            r9 = r6
            goto L5f
        L54:
            r6 = move-exception
            goto L68
        L56:
            r0 = 2
            defpackage.o35.l(r0, r8)     // Catch: java.lang.Throwable -> L54
            java.lang.Object r6 = r8.f(r6, r9)     // Catch: java.lang.Throwable -> L54
            goto L52
        L5f:
            bi0 r6 = defpackage.bi0.o
            if (r9 != r6) goto L64
            return r6
        L64:
            defpackage.u42.L(r5, r7)
            return r9
        L68:
            defpackage.u42.L(r5, r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sq6.b(rh0, java.lang.Object, java.lang.Object, pg1, ne0):java.lang.Object");
    }

    public static boolean d(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
