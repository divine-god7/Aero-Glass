package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class jy6 {
    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005d -> B:10:0x0060). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(defpackage.wq4 r7, defpackage.rs3 r8, defpackage.ax r9) {
        /*
            boolean r0 = r9 instanceof defpackage.ue1
            if (r0 == 0) goto L13
            r0 = r9
            ue1 r0 = (defpackage.ue1) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            ue1 r0 = new ue1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.t
            int r1 = r0.u
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L34
            if (r1 != r3) goto L2d
            rs3 r7 = r0.s
            wq4 r8 = r0.r
            defpackage.u42.R(r9)
            r6 = r8
            r8 = r7
            r7 = r6
            goto L60
        L2d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r7)
            r7 = 0
            return r7
        L34:
            defpackage.u42.R(r9)
            xq4 r9 = r7.s
            qs3 r9 = r9.H
            java.util.List r9 = r9.a
            r1 = r9
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r4 = r2
        L45:
            if (r4 >= r1) goto L7f
            java.lang.Object r5 = r9.get(r4)
            xs3 r5 = (defpackage.xs3) r5
            boolean r5 = r5.d
            if (r5 == 0) goto L7c
        L51:
            r0.r = r7
            r0.s = r8
            r0.u = r3
            java.lang.Object r9 = r7.a(r8, r0)
            bi0 r1 = defpackage.bi0.o
            if (r9 != r1) goto L60
            return r1
        L60:
            qs3 r9 = (defpackage.qs3) r9
            java.util.List r9 = r9.a
            r1 = r9
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r4 = r2
        L6c:
            if (r4 >= r1) goto L7f
            java.lang.Object r5 = r9.get(r4)
            xs3 r5 = (defpackage.xs3) r5
            boolean r5 = r5.d
            if (r5 == 0) goto L79
            goto L51
        L79:
            int r4 = r4 + 1
            goto L6c
        L7c:
            int r4 = r4 + 1
            goto L45
        L7f:
            t45 r7 = defpackage.t45.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jy6.a(wq4, rs3, ax):java.lang.Object");
    }

    public static final Object b(ct3 ct3Var, pg1 pg1Var, ne0 ne0Var) {
        Object e1 = ((xq4) ct3Var).e1(new az0(ne0Var.g(), pg1Var, null, (byte) 1), ne0Var);
        return e1 == bi0.o ? e1 : t45.a;
    }
}
