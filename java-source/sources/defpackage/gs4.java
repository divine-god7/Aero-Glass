package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class gs4 {
    public static final vr4 a = new vr4(3, null);

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0049 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0047 -> B:10:0x004a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(defpackage.wq4 r5, boolean r6, defpackage.rs3 r7, defpackage.ne0 r8) {
        /*
            boolean r0 = r8 instanceof defpackage.wr4
            if (r0 == 0) goto L13
            r0 = r8
            wr4 r0 = (defpackage.wr4) r0
            int r1 = r0.v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.v = r1
            goto L18
        L13:
            wr4 r0 = new wr4
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.u
            int r1 = r0.v
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2f
            boolean r5 = r0.t
            rs3 r6 = r0.s
            wq4 r7 = r0.r
            defpackage.u42.R(r8)
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
            goto L4a
        L2f:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r5)
            r5 = 0
            return r5
        L36:
            defpackage.u42.R(r8)
        L39:
            r0.r = r5
            r0.s = r7
            r0.t = r6
            r0.v = r2
            java.lang.Object r8 = r5.a(r7, r0)
            bi0 r1 = defpackage.bi0.o
            if (r8 != r1) goto L4a
            return r1
        L4a:
            qs3 r8 = (defpackage.qs3) r8
            boolean r1 = e(r8, r6)
            if (r1 == 0) goto L39
            java.util.List r5 = r8.a
            r6 = 0
            java.lang.Object r5 = r5.get(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gs4.a(wq4, boolean, rs3, ne0):java.lang.Object");
    }

    public static /* synthetic */ Object b(wq4 wq4Var, ne0 ne0Var, int i) {
        return a(wq4Var, (i & 1) != 0, rs3.p, ne0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004d A[LOOP:0: B:11:0x004b->B:12:0x004d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x003b -> B:10:0x003e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(defpackage.wq4 r7, defpackage.pe0 r8) {
        /*
            boolean r0 = r8 instanceof defpackage.xr4
            if (r0 == 0) goto L13
            r0 = r8
            xr4 r0 = (defpackage.xr4) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            xr4 r0 = new xr4
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.s
            int r1 = r0.t
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            wq4 r7 = r0.r
            defpackage.u42.R(r8)
            goto L3e
        L27:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r7)
            r7 = 0
            return r7
        L2e:
            defpackage.u42.R(r8)
        L31:
            r0.r = r7
            r0.t = r2
            java.lang.Object r8 = defpackage.wq4.c(r7, r0)
            bi0 r1 = defpackage.bi0.o
            if (r8 != r1) goto L3e
            return r1
        L3e:
            qs3 r8 = (defpackage.qs3) r8
            java.util.List r1 = r8.a
            r3 = r1
            java.util.Collection r3 = (java.util.Collection) r3
            int r3 = r3.size()
            r4 = 0
            r5 = r4
        L4b:
            if (r5 >= r3) goto L59
            java.lang.Object r6 = r1.get(r5)
            xs3 r6 = (defpackage.xs3) r6
            r6.a()
            int r5 = r5 + 1
            goto L4b
        L59:
            java.util.List r8 = r8.a
            r1 = r8
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
        L62:
            if (r4 >= r1) goto L72
            java.lang.Object r3 = r8.get(r4)
            xs3 r3 = (defpackage.xs3) r3
            boolean r3 = r3.d
            if (r3 == 0) goto L6f
            goto L31
        L6f:
            int r4 = r4 + 1
            goto L62
        L72:
            t45 r7 = defpackage.t45.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gs4.c(wq4, pe0):java.lang.Object");
    }

    public static Object d(ct3 ct3Var, eg3 eg3Var, bg1 bg1Var, zy2 zy2Var, bg1 bg1Var2, ne0 ne0Var, int i) {
        eg3 eg3Var2 = (i & 1) != 0 ? null : eg3Var;
        bg1 bg1Var3 = (i & 2) != 0 ? null : bg1Var;
        qg1 qg1Var = zy2Var;
        if ((i & 4) != 0) {
            qg1Var = a;
        }
        Object o = n63.o(new bs4(ct3Var, eg3Var2, bg1Var3, qg1Var, (i & 8) != 0 ? null : bg1Var2, null), ne0Var);
        return o == bi0.o ? o : t45.a;
    }

    public static boolean e(qs3 qs3Var, boolean z) {
        List list = qs3Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            xs3 xs3Var = (xs3) list.get(i);
            if (!(z ? ky5.a(xs3Var) : ky5.b(xs3Var))) {
                return false;
            }
        }
        return true;
    }

    public static zm4 f(ai0 ai0Var, yb2 yb2Var, pg1 pg1Var) {
        return kp0.M(ai0Var, null, new nd((Object) yb2Var, (Object) pg1Var, (ne0) null, (byte) 5), 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x015b  */
    /* JADX WARN: Type inference failed for: r14v1, types: [ne0] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v14, types: [bg1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v5, types: [bg1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.lang.Object, ne0, rh0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object g(defpackage.wq4 r20, defpackage.ai0 r21, defpackage.bv3 r22, defpackage.bg1 r23, defpackage.bg1 r24, defpackage.qg1 r25, defpackage.bg1 r26, defpackage.ax r27) {
        /*
            Method dump skipped, instructions count: 1030
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gs4.g(wq4, ai0, bv3, bg1, bg1, qg1, bg1, ax):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object h(defpackage.wq4 r7, defpackage.rs3 r8, defpackage.pe0 r9) {
        /*
            boolean r0 = r9 instanceof defpackage.es4
            if (r0 == 0) goto L13
            r0 = r9
            es4 r0 = (defpackage.es4) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            es4 r0 = new es4
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.s
            int r1 = r0.t
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2e
            if (r1 != r3) goto L28
            ez3 r7 = r0.r
            defpackage.u42.R(r9)     // Catch: defpackage.ss3 -> L59
            goto L56
        L28:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r7)
            return r2
        L2e:
            defpackage.u42.R(r9)
            ez3 r9 = new ez3
            r9.<init>()
            e03 r1 = defpackage.e03.a
            r9.o = r1
            x75 r1 = r7.j()     // Catch: defpackage.ss3 -> L59
            long r4 = r1.d()     // Catch: defpackage.ss3 -> L59
            az0 r1 = new az0     // Catch: defpackage.ss3 -> L59
            r6 = 3
            r1.<init>(r8, r9, r2, r6)     // Catch: defpackage.ss3 -> L59
            r0.r = r9     // Catch: defpackage.ss3 -> L59
            r0.t = r3     // Catch: defpackage.ss3 -> L59
            java.lang.Object r7 = r7.k(r4, r1, r0)     // Catch: defpackage.ss3 -> L59
            bi0 r8 = defpackage.bi0.o
            if (r7 != r8) goto L55
            return r8
        L55:
            r7 = r9
        L56:
            java.lang.Object r7 = r7.o
            return r7
        L59:
            g03 r7 = defpackage.g03.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gs4.h(wq4, rs3, pe0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00d0, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b3, code lost:
    
        if (r0 == r7) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00b3 -> B:11:0x0031). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object i(defpackage.wq4 r17, defpackage.rs3 r18, defpackage.ax r19) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gs4.i(wq4, rs3, ax):java.lang.Object");
    }
}
