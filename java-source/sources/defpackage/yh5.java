package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class yh5 extends rq4 implements pg1 {
    public byte s;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ re v;
    public final /* synthetic */ w83 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh5(boolean z, boolean z2, re reVar, w83 w83Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = z;
        this.u = z2;
        this.v = reVar;
        this.w = w83Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((yh5) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new yh5(this.t, this.u, this.v, this.w, ne0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x005f, code lost:
    
        if (defpackage.re.a(r13.v, r7, r8, null, null, r13, 12) == r5) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0046, code lost:
    
        if (r13.v.e(r13, r14) == r5) goto L20;
     */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r14) {
        /*
            r13 = this;
            byte r0 = r13.s
            boolean r1 = r13.t
            w83 r2 = r13.w
            r3 = 2
            r4 = 1
            bi0 r5 = defpackage.bi0.o
            if (r0 == 0) goto L1f
            if (r0 == r4) goto L1b
            if (r0 != r3) goto L14
            defpackage.u42.R(r14)
            goto L62
        L14:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r13)
            r13 = 0
            return r13
        L1b:
            defpackage.u42.R(r14)
            goto L49
        L1f:
            defpackage.u42.R(r14)
            lm4 r14 = defpackage.li5.a
            java.lang.Object r14 = r2.getValue()
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto L62
            if (r1 != 0) goto L62
            boolean r14 = r13.u
            if (r14 != 0) goto L62
            java.lang.Float r14 = new java.lang.Float
            r0 = 1066359849(0x3f8f5c29, float:1.12)
            r14.<init>(r0)
            r13.s = r4
            re r0 = r13.v
            java.lang.Object r14 = r0.e(r13, r14)
            if (r14 != r5) goto L49
            goto L61
        L49:
            java.lang.Float r7 = new java.lang.Float
            r14 = 1065353216(0x3f800000, float:1.0)
            r7.<init>(r14)
            lm4 r8 = defpackage.li5.a
            r13.s = r3
            re r6 = r13.v
            r9 = 0
            r10 = 0
            r12 = 12
            r11 = r13
            java.lang.Object r13 = defpackage.re.a(r6, r7, r8, r9, r10, r11, r12)
            if (r13 != r5) goto L62
        L61:
            return r5
        L62:
            lm4 r13 = defpackage.li5.a
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r1)
            r2.setValue(r13)
            t45 r13 = defpackage.t45.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yh5.t(java.lang.Object):java.lang.Object");
    }
}
