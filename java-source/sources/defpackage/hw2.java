package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hw2 extends rq4 implements pg1 {
    public final /* synthetic */ float A;
    public final /* synthetic */ pm3 B;
    public byte s;
    public /* synthetic */ Object t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ re v;
    public final /* synthetic */ re w;
    public final /* synthetic */ hn4 x;
    public final /* synthetic */ re y;
    public final /* synthetic */ float z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw2(boolean z, re reVar, re reVar2, hn4 hn4Var, re reVar3, float f, float f2, pm3 pm3Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = z;
        this.v = reVar;
        this.w = reVar2;
        this.x = hn4Var;
        this.y = reVar3;
        this.z = f;
        this.A = f2;
        this.B = pm3Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((hw2) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        hw2 hw2Var = new hw2(this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, ne0Var);
        hw2Var.t = obj;
        return hw2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0070, code lost:
    
        if (r18.w.e(r18, r0) == r11) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0055, code lost:
    
        if (defpackage.re.a(r18.v, r1, r2, null, null, r18, 12) == r11) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a4, code lost:
    
        if (defpackage.e44.B(r0, r1, r18) == r11) goto L30;
     */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r19) {
        /*
            r18 = this;
            r5 = r18
            java.lang.Object r0 = r5.t
            ai0 r0 = (defpackage.ai0) r0
            byte r1 = r5.s
            hn4 r7 = r5.x
            r2 = 4
            r3 = 3
            r8 = 2
            r4 = 1
            r9 = 0
            r10 = 0
            bi0 r11 = defpackage.bi0.o
            if (r1 == 0) goto L33
            if (r1 == r4) goto L2f
            if (r1 == r8) goto L2b
            if (r1 == r3) goto L26
            if (r1 != r2) goto L20
            defpackage.u42.R(r19)
            return r19
        L20:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r0)
            return r10
        L26:
            defpackage.u42.R(r19)
            goto La7
        L2b:
            defpackage.u42.R(r19)
            goto L73
        L2f:
            defpackage.u42.R(r19)
            goto L58
        L33:
            defpackage.u42.R(r19)
            boolean r1 = r5.u
            if (r1 == 0) goto L76
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r9)
            r0 = 0
            r2 = 6
            r3 = 200(0xc8, float:2.8E-43)
            m35 r2 = defpackage.or4.m0(r3, r0, r10, r2)
            r5.t = r10
            r5.s = r4
            re r0 = r5.v
            r3 = 0
            r4 = 0
            r6 = 12
            java.lang.Object r0 = defpackage.re.a(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r11) goto L58
            goto Lca
        L58:
            java.lang.Object r0 = r7.getValue()
            zf1 r0 = (defpackage.zf1) r0
            r0.a()
            java.lang.Float r0 = new java.lang.Float
            r0.<init>(r9)
            r5.t = r10
            r5.s = r8
            re r1 = r5.w
            java.lang.Object r0 = r1.e(r5, r0)
            if (r0 != r11) goto L73
            goto Lca
        L73:
            t45 r0 = defpackage.t45.a
            return r0
        L76:
            gw2 r12 = new gw2
            pm3 r1 = r5.B
            r17 = 0
            re r13 = r5.y
            float r14 = r5.z
            float r15 = r5.A
            r16 = r1
            r12.<init>(r13, r14, r15, r16, r17)
            defpackage.kp0.M(r0, r10, r12, r3)
            bl r0 = new bl
            re r1 = r5.y
            r0.<init>(r1, r3)
            po0 r0 = defpackage.o35.W(r0)
            rh2 r1 = new rh2
            pm3 r4 = r5.B
            r1.<init>(r4, r10)
            r5.t = r10
            r5.s = r3
            java.lang.Object r0 = defpackage.e44.B(r0, r1, r5)
            if (r0 != r11) goto La7
            goto Lca
        La7:
            java.lang.Object r0 = r7.getValue()
            zf1 r0 = (defpackage.zf1) r0
            r0.a()
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r9)
            lm4 r0 = defpackage.to.d()
            r5.t = r10
            r5.s = r2
            r2 = r0
            re r0 = r5.w
            r3 = 0
            r4 = 0
            r6 = 12
            java.lang.Object r0 = defpackage.re.a(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r11) goto Lcb
        Lca:
            return r11
        Lcb:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw2.t(java.lang.Object):java.lang.Object");
    }
}
