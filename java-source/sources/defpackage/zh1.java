package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zh1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public byte t;
    public final /* synthetic */ float u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zh1(Object obj, float f, boolean z, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.w = obj;
        this.u = f;
        this.v = z;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((zh1) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.w;
        switch (b) {
            case u42.s /* 0 */:
                return new zh1((ai1) obj2, this.u, this.v, ne0Var, (byte) 0);
            default:
                return new zh1((ym4) obj2, this.u, this.v, ne0Var, (byte) 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
    
        if (r0.e(r12, r4) == r8) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0085, code lost:
    
        if (r4.e(r12, r10) == r8) goto L38;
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
            t45 r7 = defpackage.t45.a
            boolean r1 = r12.v
            r2 = 0
            float r3 = r12.u
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            bi0 r8 = defpackage.bi0.o
            r6 = 1
            r9 = 2
            java.lang.Object r10 = r12.w
            r11 = 0
            switch(r0) {
                case 0: goto L5c;
                default: goto L15;
            }
        L15:
            ym4 r10 = (defpackage.ym4) r10
            byte r0 = r12.t
            if (r0 == 0) goto L2c
            if (r0 == r6) goto L28
            if (r0 != r9) goto L23
            defpackage.u42.R(r13)
            goto L5b
        L23:
            defpackage.kp.w(r4)
            r7 = r11
            goto L5b
        L28:
            defpackage.u42.R(r13)
            goto L3f
        L2c:
            defpackage.u42.R(r13)
            re r0 = r10.e
            java.lang.Float r4 = new java.lang.Float
            r4.<init>(r3)
            r12.t = r6
            java.lang.Object r0 = r0.e(r12, r4)
            if (r0 != r8) goto L3f
            goto L5a
        L3f:
            re r0 = r10.e
            java.lang.Float r3 = new java.lang.Float
            r3.<init>(r2)
            r2 = 400(0x190, float:5.6E-43)
            m35 r2 = defpackage.rf3.y(r2, r1)
            r12.t = r9
            r1 = r3
            r3 = 0
            r4 = 0
            r6 = 12
            r5 = r12
            java.lang.Object r0 = defpackage.re.a(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r8) goto L5b
        L5a:
            r7 = r8
        L5b:
            return r7
        L5c:
            ai1 r10 = (defpackage.ai1) r10
            ym4 r0 = r10.a
            byte r10 = r12.t
            if (r10 == 0) goto L75
            if (r10 == r6) goto L71
            if (r10 != r9) goto L6c
            defpackage.u42.R(r13)
            goto Lba
        L6c:
            defpackage.kp.w(r4)
            r7 = r11
            goto Lba
        L71:
            defpackage.u42.R(r13)
            goto L88
        L75:
            defpackage.u42.R(r13)
            re r4 = r0.i
            java.lang.Float r10 = new java.lang.Float
            r10.<init>(r3)
            r12.t = r6
            java.lang.Object r3 = r4.e(r12, r10)
            if (r3 != r8) goto L88
            goto Lb9
        L88:
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            pm3 r4 = r0.j
            r4.i(r3)
            re r3 = r0.i
            if (r1 == 0) goto L95
            r2 = 1065353216(0x3f800000, float:1.0)
        L95:
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r2)
            boolean r0 = r0.a
            if (r0 == 0) goto La8
            r0 = 0
            r2 = 6
            r4 = 250(0xfa, float:3.5E-43)
            m35 r0 = defpackage.or4.m0(r4, r0, r11, r2)
        La6:
            r2 = r0
            goto Lab
        La8:
            lm4 r0 = defpackage.ai1.f
            goto La6
        Lab:
            r12.t = r9
            r0 = r3
            r3 = 0
            r4 = 0
            r6 = 12
            r5 = r12
            java.lang.Object r0 = defpackage.re.a(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r8) goto Lba
        Lb9:
            r7 = r8
        Lba:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zh1.t(java.lang.Object):java.lang.Object");
    }
}
