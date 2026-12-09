package defpackage;

import android.graphics.Rect;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class wk6 {
    public static y1 a() {
        y1 y1Var = y1.e;
        if (y1Var != null) {
            return y1Var;
        }
        y1 y1Var2 = new y1();
        new Rect();
        y1.e = y1Var2;
        return y1Var2;
    }

    public static final Object b(qy4 qy4Var, pg1 pg1Var) {
        or4.F(qy4Var, new jx0(w70.D(qy4Var.s.g()).u(qy4Var.t, qy4Var, qy4Var.r)));
        return wn4.k(qy4Var, false, qy4Var, pg1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(long r6, defpackage.pg1 r8, defpackage.pe0 r9) {
        /*
            boolean r0 = r9 instanceof defpackage.ry4
            if (r0 == 0) goto L13
            r0 = r9
            ry4 r0 = (defpackage.ry4) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            ry4 r0 = new ry4
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.s
            int r1 = r0.t
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L2a
            ez3 r6 = r0.r
            defpackage.u42.R(r9)     // Catch: defpackage.py4 -> L28
            return r9
        L28:
            r7 = move-exception
            goto L56
        L2a:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r6)
            return r2
        L30:
            defpackage.u42.R(r9)
            r4 = 0
            int r9 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r9 > 0) goto L3a
            goto L5c
        L3a:
            ez3 r9 = new ez3
            r9.<init>()
            r0.r = r9     // Catch: defpackage.py4 -> L54
            r0.t = r3     // Catch: defpackage.py4 -> L54
            qy4 r1 = new qy4     // Catch: defpackage.py4 -> L54
            r1.<init>(r6, r0)     // Catch: defpackage.py4 -> L54
            r9.o = r1     // Catch: defpackage.py4 -> L54
            java.lang.Object r6 = b(r1, r8)     // Catch: defpackage.py4 -> L54
            bi0 r7 = defpackage.bi0.o
            if (r6 != r7) goto L53
            return r7
        L53:
            return r6
        L54:
            r7 = move-exception
            r6 = r9
        L56:
            yb2 r8 = r7.o
            java.lang.Object r6 = r6.o
            if (r8 != r6) goto L5d
        L5c:
            return r2
        L5d:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wk6.c(long, pg1, pe0):java.lang.Object");
    }
}
