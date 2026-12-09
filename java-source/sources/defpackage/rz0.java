package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class rz0 {
    public static final float a = 0.125f / 18.0f;

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b5, code lost:
    
        if (defpackage.ky5.j(r6) != false) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0057 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0058 -> B:10:0x005b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(defpackage.wq4 r12, long r13, defpackage.pe0 r15) {
        /*
            Method dump skipped, instructions count: 195
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz0.a(wq4, long, pe0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0171 -> B:11:0x0177). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(defpackage.wq4 r19, long r20, int r22, defpackage.kz0 r23, defpackage.ax r24) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz0.b(wq4, long, int, kz0, ax):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x009f A[Catch: ss3 -> 0x00a8, TRY_LEAVE, TryCatch #0 {ss3 -> 0x00a8, blocks: (B:11:0x0028, B:12:0x009b, B:14:0x009f, B:34:0x007f), top: B:7:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /* JADX WARN: Type inference failed for: r9v3, types: [ez3] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(defpackage.wq4 r8, long r9, defpackage.pe0 r11) {
        /*
            boolean r0 = r11 instanceof defpackage.fz0
            if (r0 == 0) goto L13
            r0 = r11
            fz0 r0 = (defpackage.fz0) r0
            int r1 = r0.v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.v = r1
            goto L18
        L13:
            fz0 r0 = new fz0
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.u
            int r1 = r0.v
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2d
            az3 r8 = r0.t
            ez3 r9 = r0.s
            xs3 r10 = r0.r
            defpackage.u42.R(r11)     // Catch: defpackage.ss3 -> La8
            goto L9b
        L2d:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r8)
            return r3
        L33:
            defpackage.u42.R(r11)
            xq4 r11 = r8.s
            qs3 r11 = r11.H
            boolean r11 = n(r11, r9)
            if (r11 == 0) goto L41
            goto La7
        L41:
            xq4 r11 = r8.s
            qs3 r11 = r11.H
            java.util.List r11 = r11.a
            r1 = r11
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r4 = 0
        L4f:
            if (r4 >= r1) goto L64
            java.lang.Object r5 = r11.get(r4)
            r6 = r5
            xs3 r6 = (defpackage.xs3) r6
            long r6 = r6.a
            boolean r6 = defpackage.e44.z(r6, r9)
            if (r6 == 0) goto L61
            goto L65
        L61:
            int r4 = r4 + 1
            goto L4f
        L64:
            r5 = r3
        L65:
            r10 = r5
            xs3 r10 = (defpackage.xs3) r10
            if (r10 != 0) goto L6b
            goto La7
        L6b:
            ez3 r9 = new ez3
            r9.<init>()
            ez3 r11 = new ez3
            r11.<init>()
            r11.o = r10
            x75 r1 = r8.j()
            long r4 = r1.d()
            az3 r1 = new az3     // Catch: defpackage.ss3 -> La8
            r1.<init>()     // Catch: defpackage.ss3 -> La8
            gz0 r6 = new gz0     // Catch: defpackage.ss3 -> La8
            r6.<init>(r1, r11, r9, r3)     // Catch: defpackage.ss3 -> La8
            r0.r = r10     // Catch: defpackage.ss3 -> La8
            r0.s = r9     // Catch: defpackage.ss3 -> La8
            r0.t = r1     // Catch: defpackage.ss3 -> La8
            r0.v = r2     // Catch: defpackage.ss3 -> La8
            java.lang.Object r8 = r8.k(r4, r6, r0)     // Catch: defpackage.ss3 -> La8
            bi0 r11 = defpackage.bi0.o
            if (r8 != r11) goto L9a
            return r11
        L9a:
            r8 = r1
        L9b:
            boolean r8 = r8.o     // Catch: defpackage.ss3 -> La8
            if (r8 == 0) goto La7
            java.lang.Object r8 = r9.o     // Catch: defpackage.ss3 -> La8
            xs3 r8 = (defpackage.xs3) r8     // Catch: defpackage.ss3 -> La8
            if (r8 != 0) goto La6
            return r10
        La6:
            return r8
        La7:
            return r3
        La8:
            java.lang.Object r8 = r9.o
            xs3 r8 = (defpackage.xs3) r8
            if (r8 != 0) goto Laf
            goto Lb0
        Laf:
            r10 = r8
        Lb0:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz0.c(wq4, long, pe0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0164 -> B:11:0x016a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(defpackage.wq4 r19, long r20, defpackage.pw2 r22, defpackage.ax r23) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz0.d(wq4, long, pw2, ax):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0174 -> B:11:0x017a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(defpackage.wq4 r19, long r20, int r22, defpackage.kz0 r23, defpackage.ax r24) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz0.e(wq4, long, int, kz0, ax):java.lang.Object");
    }

    public static final Object f(ct3 ct3Var, bg1 bg1Var, zf1 zf1Var, zf1 zf1Var2, pg1 pg1Var, ne0 ne0Var) {
        Object b = jy6.b(ct3Var, new jz0(new oc0((byte) 9), new fr1(bg1Var, (byte) 4), pg1Var, zf1Var2, new al(zf1Var, (byte) 12), null), ne0Var);
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        if (b != bi0Var) {
            b = t45Var;
        }
        return b == bi0Var ? b : t45Var;
    }

    public static final Object h(ct3 ct3Var, bg1 bg1Var, zf1 zf1Var, zf1 zf1Var2, pg1 pg1Var, ne0 ne0Var) {
        Object b = jy6.b(ct3Var, new mz0(bg1Var, pg1Var, zf1Var, zf1Var2, null, (byte) 0), ne0Var);
        return b == bi0.o ? b : t45.a;
    }

    public static /* synthetic */ Object i(ct3 ct3Var, bg1 bg1Var, zf1 zf1Var, je jeVar, pg1 pg1Var, ne0 ne0Var, int i) {
        if ((i & 1) != 0) {
            bg1Var = new cu0((byte) 22);
        }
        bg1 bg1Var2 = bg1Var;
        zf1 zf1Var2 = jeVar;
        if ((i & 4) != 0) {
            zf1Var2 = new uv0((byte) 8);
        }
        return h(ct3Var, bg1Var2, zf1Var, zf1Var2, pg1Var, ne0Var);
    }

    public static final Object j(ct3 ct3Var, bg1 bg1Var, zf1 zf1Var, zf1 zf1Var2, pg1 pg1Var, ne0 ne0Var) {
        Object b = jy6.b(ct3Var, new mz0(bg1Var, pg1Var, zf1Var, zf1Var2, null, (byte) 1), ne0Var);
        return b == bi0.o ? b : t45.a;
    }

    public static /* synthetic */ Object k(ct3 ct3Var, bg1 bg1Var, c cVar, pg1 pg1Var, ne0 ne0Var, int i) {
        zf1 zf1Var = cVar;
        if ((i & 2) != 0) {
            zf1Var = new uv0((byte) 11);
        }
        return j(ct3Var, bg1Var, zf1Var, new uv0((byte) 12), pg1Var, ne0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0041 -> B:10:0x0044). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object l(defpackage.wq4 r4, long r5, defpackage.bg1 r7, defpackage.ax r8) {
        /*
            boolean r0 = r8 instanceof defpackage.nz0
            if (r0 == 0) goto L13
            r0 = r8
            nz0 r0 = (defpackage.nz0) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            nz0 r0 = new nz0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.t
            int r1 = r0.u
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2b
            bg1 r4 = r0.s
            wq4 r5 = r0.r
            defpackage.u42.R(r8)
            r7 = r4
            r4 = r5
            goto L44
        L2b:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            r4 = 0
            return r4
        L32:
            defpackage.u42.R(r8)
        L35:
            r0.r = r4
            r0.s = r7
            r0.u = r2
            java.lang.Object r8 = a(r4, r5, r0)
            bi0 r5 = defpackage.bi0.o
            if (r8 != r5) goto L44
            return r5
        L44:
            xs3 r8 = (defpackage.xs3) r8
            if (r8 != 0) goto L4b
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L4b:
            boolean r5 = defpackage.ky5.d(r8)
            if (r5 == 0) goto L54
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L54:
            r7.k(r8)
            long r5 = r8.a
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz0.l(wq4, long, bg1, ax):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f3, code lost:
    
        if (r0 == 0.0f) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0075 -> B:10:0x007a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m(defpackage.wq4 r17, long r18, defpackage.lz0 r20, defpackage.ax r21) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz0.m(wq4, long, lz0, ax):java.lang.Object");
    }

    public static final boolean n(qs3 qs3Var, long j) {
        Object obj;
        List list = qs3Var.a;
        int size = list.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (e44.z(((xs3) obj).a, j)) {
                break;
            }
            i++;
        }
        xs3 xs3Var = (xs3) obj;
        if (xs3Var != null && xs3Var.d) {
            z = true;
        }
        return true ^ z;
    }

    public static final float o(x75 x75Var, int i) {
        return i == 2 ? x75Var.e() * a : x75Var.e();
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x0527 -> B:60:0x0602). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x058c -> B:60:0x0602). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:127:0x05e7 -> B:57:0x05f3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:131:0x061b -> B:61:0x0604). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:150:0x024f -> B:143:0x0251). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:162:0x02e9 -> B:143:0x0251). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:181:0x0346 -> B:144:0x03ae). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:185:0x039b -> B:140:0x03a2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0683 -> B:12:0x068c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x0448 -> B:68:0x03f0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x0489 -> B:60:0x0602). Please report as a decompilation issue!!! */
    public static final java.lang.Object p(defpackage.wq4 r28, defpackage.xs3 r29, defpackage.oc0 r30, defpackage.fr1 r31, defpackage.pg1 r32, defpackage.zf1 r33, defpackage.al r34, defpackage.ax r35) {
        /*
            Method dump skipped, instructions count: 1880
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz0.p(wq4, xs3, oc0, fr1, pg1, zf1, al, ax):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00fc, code lost:
    
        if (r0 == 0.0f) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0076 -> B:10:0x007b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object q(defpackage.wq4 r17, long r18, defpackage.lz0 r20, defpackage.ax r21) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz0.q(wq4, long, lz0, ax):java.lang.Object");
    }
}
