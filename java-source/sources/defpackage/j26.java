package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class j26 {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final char[] b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x003b -> B:10:0x003e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(defpackage.wq4 r6, defpackage.ax r7) {
        /*
            boolean r0 = r7 instanceof defpackage.i34
            if (r0 == 0) goto L13
            r0 = r7
            i34 r0 = (defpackage.i34) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            i34 r0 = new i34
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.s
            int r1 = r0.t
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            wq4 r6 = r0.r
            defpackage.u42.R(r7)
            goto L3e
        L27:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r6)
            r6 = 0
            return r6
        L2e:
            defpackage.u42.R(r7)
        L31:
            r0.r = r6
            r0.t = r2
            java.lang.Object r7 = defpackage.wq4.c(r6, r0)
            bi0 r1 = defpackage.bi0.o
            if (r7 != r1) goto L3e
            return r1
        L3e:
            qs3 r7 = (defpackage.qs3) r7
            int r1 = r7.d
            java.util.List r7 = r7.a
            r1 = r1 & 66
            if (r1 == 0) goto L31
            r1 = r7
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r3 = 0
            r4 = r3
        L51:
            if (r4 >= r1) goto L63
            java.lang.Object r5 = r7.get(r4)
            xs3 r5 = (defpackage.xs3) r5
            boolean r5 = defpackage.ky5.a(r5)
            if (r5 != 0) goto L60
            goto L31
        L60:
            int r4 = r4 + 1
            goto L51
        L63:
            java.lang.Object r6 = r7.get(r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j26.a(wq4, ax):java.lang.Object");
    }
}
