package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class qj4 extends rq4 implements pg1 {
    public n13 s;
    public v40 t;
    public Object u;
    public byte v;
    public /* synthetic */ Object w;
    public final /* synthetic */ zf1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj4(zf1 zf1Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.x = zf1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        ((qj4) r((ne0) obj2, (ia1) obj)).t(t45.a);
        return bi0.o;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        qj4 qj4Var = new qj4(this.x, ne0Var);
        qj4Var.w = obj;
        return qj4Var;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0081 A[Catch: all -> 0x0020, TRY_LEAVE, TryCatch #0 {all -> 0x0020, blocks: (B:11:0x0033, B:12:0x0077, B:14:0x0066, B:18:0x0081, B:23:0x001c), top: B:2:0x000a }] */
    /* JADX WARN: Type inference failed for: r11v2, types: [bn2] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2, types: [v40] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v7, types: [v40] */
    /* JADX WARN: Type inference failed for: r4v8, types: [v40] */
    /* JADX WARN: Type inference failed for: r7v1, types: [n13] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, n13] */
    /* JADX WARN: Type inference failed for: r7v4, types: [n13] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x007f -> B:14:0x0066). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0092 -> B:14:0x0066). Please report as a decompilation issue!!! */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r11) {
        /*
            r10 = this;
            byte r0 = r10.v
            zf1 r1 = r10.x
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            bi0 r6 = defpackage.bi0.o
            if (r0 == 0) goto L37
            if (r0 == r4) goto L12
            if (r0 == r3) goto L29
            if (r0 != r2) goto L23
        L12:
            java.lang.Object r0 = r10.u
            v40 r4 = r10.t
            n13 r7 = r10.s
            java.lang.Object r8 = r10.w
            ia1 r8 = (defpackage.ia1) r8
            defpackage.u42.R(r11)     // Catch: java.lang.Throwable -> L20
            goto L66
        L20:
            r10 = move-exception
            goto L96
        L23:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r10)
            return r5
        L29:
            java.lang.Object r0 = r10.u
            v40 r4 = r10.t
            n13 r7 = r10.s
            java.lang.Object r8 = r10.w
            ia1 r8 = (defpackage.ia1) r8
            defpackage.u42.R(r11)     // Catch: java.lang.Throwable -> L20
            goto L77
        L37:
            defpackage.u42.R(r11)
            java.lang.Object r11 = r10.w
            r8 = r11
            ia1 r8 = (defpackage.ia1) r8
            n13 r7 = new n13
            r7.<init>()
            oh4 r11 = new oh4
            r11.<init>()
            r7.o = r11
            r11 = 6
            i10 r11 = defpackage.e44.g(r4, r11, r5)
            java.lang.Object r0 = r7.n(r11, r1)     // Catch: java.lang.Throwable -> L94
            r10.w = r8     // Catch: java.lang.Throwable -> L94
            r10.s = r7     // Catch: java.lang.Throwable -> L94
            r10.t = r11     // Catch: java.lang.Throwable -> L94
            r10.u = r0     // Catch: java.lang.Throwable -> L94
            r10.v = r4     // Catch: java.lang.Throwable -> L94
            java.lang.Object r4 = r8.m(r0, r10)     // Catch: java.lang.Throwable -> L94
            if (r4 != r6) goto L65
            goto L91
        L65:
            r4 = r11
        L66:
            r10.w = r8     // Catch: java.lang.Throwable -> L20
            r10.s = r7     // Catch: java.lang.Throwable -> L20
            r10.t = r4     // Catch: java.lang.Throwable -> L20
            r10.u = r0     // Catch: java.lang.Throwable -> L20
            r10.v = r3     // Catch: java.lang.Throwable -> L20
            java.lang.Object r11 = r4.m(r10)     // Catch: java.lang.Throwable -> L20
            if (r11 != r6) goto L77
            goto L91
        L77:
            java.lang.Object r11 = r7.n(r4, r1)     // Catch: java.lang.Throwable -> L20
            boolean r9 = defpackage.x92.j(r11, r0)     // Catch: java.lang.Throwable -> L20
            if (r9 != 0) goto L66
            r10.w = r8     // Catch: java.lang.Throwable -> L20
            r10.s = r7     // Catch: java.lang.Throwable -> L20
            r10.t = r4     // Catch: java.lang.Throwable -> L20
            r10.u = r11     // Catch: java.lang.Throwable -> L20
            r10.v = r2     // Catch: java.lang.Throwable -> L20
            java.lang.Object r0 = r8.m(r11, r10)     // Catch: java.lang.Throwable -> L20
            if (r0 != r6) goto L92
        L91:
            return r6
        L92:
            r0 = r11
            goto L66
        L94:
            r10 = move-exception
            r4 = r11
        L96:
            java.lang.Object r11 = r7.o
            bn2 r11 = (defpackage.bn2) r11
            if (r11 == 0) goto L9f
            r11.n(r4)
        L9f:
            java.lang.Object r11 = r7.o
            bn2 r11 = (defpackage.bn2) r11
            if (r11 == 0) goto La6
            goto Lab
        La6:
            java.lang.String r0 = "Called dispose on a manager that has been disposed of"
            defpackage.cu3.b(r0)
        Lab:
            r11.d()
            r7.o = r5
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj4.t(java.lang.Object):java.lang.Object");
    }
}
