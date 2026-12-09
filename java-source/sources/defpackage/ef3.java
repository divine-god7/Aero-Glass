package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ef3 extends rq4 implements pg1 {
    public byte s;
    public final /* synthetic */ ve4 t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ re v;
    public final /* synthetic */ w83 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef3(ve4 ve4Var, boolean z, re reVar, w83 w83Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = ve4Var;
        this.u = z;
        this.v = reVar;
        this.w = w83Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((ef3) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new ef3(this.t, this.u, this.v, this.w, ne0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        if (r12.v.e(r12, r13) == r4) goto L21;
     */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r13) {
        /*
            r12 = this;
            byte r0 = r12.s
            t45 r1 = defpackage.t45.a
            r2 = 1
            r3 = 2
            bi0 r4 = defpackage.bi0.o
            if (r0 == 0) goto L1d
            if (r0 == r2) goto L19
            if (r0 != r3) goto L12
            defpackage.u42.R(r13)
            return r1
        L12:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r12)
            r12 = 0
            return r12
        L19:
            defpackage.u42.R(r13)
            goto L49
        L1d:
            defpackage.u42.R(r13)
            jp r13 = defpackage.rf3.a
            w83 r13 = r12.w
            java.lang.Object r13 = r13.getValue()
            qb2 r13 = (defpackage.qb2) r13
            qb2 r0 = defpackage.qb2.o
            if (r13 != r0) goto L2f
            goto L69
        L2f:
            ve4 r13 = r12.t
            r13.a()
            boolean r13 = r12.u
            if (r13 != 0) goto L69
            java.lang.Float r13 = new java.lang.Float
            r0 = 0
            r13.<init>(r0)
            r12.s = r2
            re r0 = r12.v
            java.lang.Object r13 = r0.e(r12, r13)
            if (r13 != r4) goto L49
            goto L68
        L49:
            java.lang.Float r6 = new java.lang.Float
            r13 = 1065353216(0x3f800000, float:1.0)
            r6.<init>(r13)
            r13 = 0
            qk0 r0 = defpackage.d21.a
            r2 = 1600(0x640, float:2.242E-42)
            m35 r7 = defpackage.or4.m0(r2, r13, r0, r3)
            r12.s = r3
            re r5 = r12.v
            r8 = 0
            r9 = 0
            r11 = 12
            r10 = r12
            java.lang.Object r12 = defpackage.re.a(r5, r6, r7, r8, r9, r10, r11)
            if (r12 != r4) goto L69
        L68:
            return r4
        L69:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef3.t(java.lang.Object):java.lang.Object");
    }
}
