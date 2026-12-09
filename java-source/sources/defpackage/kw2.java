package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kw2 extends j24 implements pg1 {
    public final /* synthetic */ byte q;
    public boolean r;
    public /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kw2(Object obj, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.q = b;
        this.t = obj;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.q;
        t45 t45Var = t45.a;
        wq4 wq4Var = (wq4) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                return ((kw2) r(ne0Var, wq4Var)).t(t45Var);
            default:
                ((kw2) r(ne0Var, wq4Var)).t(t45Var);
                return bi0.o;
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.q;
        Object obj2 = this.t;
        switch (b) {
            case u42.s /* 0 */:
                kw2 kw2Var = new kw2((lz2) obj2, ne0Var, (byte) 0);
                kw2Var.s = obj;
                return kw2Var;
            default:
                kw2 kw2Var2 = new kw2((yg0) obj2, ne0Var, (byte) 1);
                kw2Var2.s = obj;
                return kw2Var2;
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0032 -> B:7:0x0035). Please report as a decompilation issue!!! */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r10) {
        /*
            r9 = this;
            byte r0 = r9.q
            java.lang.Object r1 = r9.t
            rs3 r2 = defpackage.rs3.o
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            bi0 r4 = defpackage.bi0.o
            r5 = 1
            r6 = 0
            switch(r0) {
                case 0: goto L47;
                default: goto Lf;
            }
        Lf:
            boolean r0 = r9.r
            if (r0 == 0) goto L22
            if (r0 != r5) goto L1d
            java.lang.Object r0 = r9.s
            wq4 r0 = (defpackage.wq4) r0
            defpackage.u42.R(r10)
            goto L35
        L1d:
            defpackage.kp.w(r3)
            r4 = r6
            goto L34
        L22:
            defpackage.u42.R(r10)
            java.lang.Object r10 = r9.s
            wq4 r10 = (defpackage.wq4) r10
            r0 = r10
        L2a:
            r9.s = r0
            r9.r = r5
            java.lang.Object r10 = r0.a(r2, r9)
            if (r10 != r4) goto L35
        L34:
            return r4
        L35:
            qs3 r10 = (defpackage.qs3) r10
            r3 = r1
            yg0 r3 = (defpackage.yg0) r3
            boolean r10 = defpackage.la4.a(r10)
            r10 = r10 ^ r5
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r3.k(r10)
            goto L2a
        L47:
            lz2 r1 = (defpackage.lz2) r1
            java.lang.Object r0 = r9.s
            wq4 r0 = (defpackage.wq4) r0
            boolean r7 = r9.r
            r8 = 0
            if (r7 == 0) goto L5d
            if (r7 != r5) goto L58
            defpackage.u42.R(r10)
            goto L6b
        L58:
            defpackage.kp.w(r3)
            r4 = r6
            goto La3
        L5d:
            defpackage.u42.R(r10)
            r9.s = r6
            r9.r = r5
            java.lang.Object r10 = defpackage.gs4.a(r0, r8, r2, r9)
            if (r10 != r4) goto L6b
            goto La3
        L6b:
            xs3 r10 = (defpackage.xs3) r10
            java.lang.String r9 = r1.a()
            t45 r4 = defpackage.t45.a
            if (r9 != 0) goto L76
            goto La3
        L76:
            ok2 r0 = r1.c
            java.util.HashMap r2 = r1.b
            java.lang.Object r9 = r2.get(r9)
            ok2 r9 = (defpackage.ok2) r9
            if (r0 == 0) goto L9d
            if (r9 == 0) goto L9d
            boolean r2 = r0.e0()
            if (r2 == 0) goto L9d
            boolean r2 = r9.e0()
            if (r2 == 0) goto L9d
            vy3 r9 = r0.N(r9, r8)
            long r2 = r10.c
            boolean r9 = r9.a(r2)
            if (r9 == 0) goto L9d
            goto La3
        L9d:
            r10.a()
            r1.b(r6)
        La3:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw2.t(java.lang.Object):java.lang.Object");
    }
}
