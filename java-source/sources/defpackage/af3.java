package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class af3 extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 1;
    public byte t;
    public final /* synthetic */ re u;
    public final /* synthetic */ boolean v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af3(re reVar, boolean z, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = reVar;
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
        return ((af3) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new af3(this.v, this.u, ne0Var);
            default:
                return new af3(this.u, this.v, ne0Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x003c, code lost:
    
        if (r11.u.e(r11, r0) == r8) goto L23;
     */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r12) {
        /*
            r11 = this;
            byte r0 = r11.s
            t45 r7 = defpackage.t45.a
            boolean r1 = r11.v
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            bi0 r8 = defpackage.bi0.o
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 1
            r6 = 2
            r9 = 0
            switch(r0) {
                case 0: goto L6f;
                default: goto L12;
            }
        L12:
            byte r0 = r11.t
            r10 = 3
            if (r0 == 0) goto L2b
            if (r0 == r4) goto L27
            if (r0 == r6) goto L23
            if (r0 != r10) goto L1e
            goto L23
        L1e:
            defpackage.kp.w(r2)
            r7 = r9
            goto L6e
        L23:
            defpackage.u42.R(r12)
            goto L6e
        L27:
            defpackage.u42.R(r12)
            goto L3f
        L2b:
            defpackage.u42.R(r12)
            java.lang.Float r0 = new java.lang.Float
            r2 = 0
            r0.<init>(r2)
            r11.t = r4
            re r2 = r11.u
            java.lang.Object r0 = r2.e(r11, r0)
            if (r0 != r8) goto L3f
            goto L6d
        L3f:
            re r0 = r11.u
            if (r1 == 0) goto L51
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r3)
            r11.t = r6
            java.lang.Object r0 = r0.e(r11, r1)
            if (r0 != r8) goto L6e
            goto L6d
        L51:
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r3)
            qk0 r2 = defpackage.to.a
            r2 = 1135263744(0x43aac000, float:341.5)
            r4 = 4
            lm4 r2 = defpackage.or4.c0(r3, r2, r9, r4)
            r11.t = r10
            r3 = 0
            r4 = 0
            r6 = 12
            r5 = r11
            java.lang.Object r0 = defpackage.re.a(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r8) goto L6e
        L6d:
            r7 = r8
        L6e:
            return r7
        L6f:
            byte r0 = r11.t
            if (r0 == 0) goto L81
            if (r0 == r4) goto L7d
            if (r0 != r6) goto L78
            goto L7d
        L78:
            defpackage.kp.w(r2)
            r7 = r9
            goto Lb2
        L7d:
            defpackage.u42.R(r12)
            goto Lb2
        L81:
            defpackage.u42.R(r12)
            re r0 = r11.u
            if (r1 == 0) goto L96
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r3)
            r11.t = r4
            java.lang.Object r0 = r0.e(r11, r1)
            if (r0 != r8) goto Lb2
            goto Lb1
        L96:
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r3)
            int r2 = defpackage.rf3.j0
            r3 = 0
            qk0 r4 = defpackage.d21.a
            m35 r2 = defpackage.or4.m0(r2, r3, r4, r6)
            r11.t = r6
            r3 = 0
            r4 = 0
            r6 = 12
            r5 = r11
            java.lang.Object r0 = defpackage.re.a(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r8) goto Lb2
        Lb1:
            r7 = r8
        Lb2:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af3.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af3(boolean z, re reVar, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = z;
        this.u = reVar;
    }
}
