package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ka4 extends j24 implements pg1 {
    public final /* synthetic */ byte q = 0;
    public long r;
    public boolean s;
    public /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka4(long j, dz3 dz3Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.r = j;
        this.u = dz3Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.q;
        t45 t45Var = t45.a;
        wq4 wq4Var = (wq4) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((ka4) r(ne0Var, wq4Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.q;
        Object obj2 = this.u;
        switch (b) {
            case u42.s /* 0 */:
                ka4 ka4Var = new ka4(this.r, (dz3) obj2, ne0Var);
                ka4Var.t = obj;
                return ka4Var;
            default:
                ka4 ka4Var2 = new ka4((xs3) obj2, ne0Var);
                ka4Var2.t = obj;
                return ka4Var2;
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0042 -> B:7:0x0046). Please report as a decompilation issue!!! */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r10) {
        /*
            r9 = this;
            byte r0 = r9.q
            java.lang.Object r1 = r9.u
            r2 = 0
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            bi0 r4 = defpackage.bi0.o
            r5 = 1
            switch(r0) {
                case 0: goto L50;
                default: goto Ld;
            }
        Ld:
            boolean r0 = r9.s
            if (r0 == 0) goto L21
            if (r0 != r5) goto L1d
            long r0 = r9.r
            java.lang.Object r2 = r9.t
            wq4 r2 = (defpackage.wq4) r2
            defpackage.u42.R(r10)
            goto L46
        L1d:
            defpackage.kp.w(r3)
            goto L4f
        L21:
            defpackage.u42.R(r10)
            java.lang.Object r10 = r9.t
            wq4 r10 = (defpackage.wq4) r10
            xs3 r1 = (defpackage.xs3) r1
            long r0 = r1.b
            x75 r2 = r10.j()
            long r2 = r2.c()
            long r2 = r2 + r0
            r0 = r2
            r2 = r10
        L37:
            r9.t = r2
            r9.r = r0
            r9.s = r5
            r10 = 3
            java.lang.Object r10 = defpackage.gs4.b(r2, r9, r10)
            if (r10 != r4) goto L46
            r2 = r4
            goto L4f
        L46:
            xs3 r10 = (defpackage.xs3) r10
            long r6 = r10.b
            int r3 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r3 < 0) goto L37
            r2 = r10
        L4f:
            return r2
        L50:
            dz3 r1 = (defpackage.dz3) r1
            boolean r0 = r9.s
            if (r0 == 0) goto L64
            if (r0 != r5) goto L60
            java.lang.Object r9 = r9.t
            wq4 r9 = (defpackage.wq4) r9
            defpackage.u42.R(r10)
            goto L83
        L60:
            defpackage.kp.w(r3)
            goto Lb5
        L64:
            defpackage.u42.R(r10)
            java.lang.Object r10 = r9.t
            wq4 r10 = (defpackage.wq4) r10
            long r2 = r9.r
            pw2 r0 = new pw2
            r6 = 20
            r0.<init>(r1, r6)
            r9.t = r10
            r9.s = r5
            java.lang.Object r9 = defpackage.rz0.d(r10, r2, r0, r9)
            if (r9 != r4) goto L80
            r2 = r4
            goto Lb5
        L80:
            r8 = r10
            r10 = r9
            r9 = r8
        L83:
            xs3 r10 = (defpackage.xs3) r10
            if (r10 == 0) goto L9b
            long r0 = r1.o
            r2 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r0 = r0 & r2
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r10 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r10 == 0) goto L9b
            cy0 r2 = defpackage.cy0.p
            goto Lb5
        L9b:
            xq4 r9 = r9.s
            qs3 r9 = r9.H
            java.util.List r9 = r9.a
            java.lang.Object r9 = defpackage.v70.v0(r9)
            xs3 r9 = (defpackage.xs3) r9
            boolean r10 = defpackage.ky5.d(r9)
            if (r10 == 0) goto Lb3
            r9.a()
            cy0 r2 = defpackage.cy0.o
            goto Lb5
        Lb3:
            cy0 r2 = defpackage.cy0.r
        Lb5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ka4.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka4(xs3 xs3Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = xs3Var;
    }
}
