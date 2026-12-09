package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class d50 implements ia1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ ez3 p;
    public final /* synthetic */ ia1 q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public d50(ez3 ez3Var, ai0 ai0Var, e50 e50Var, ia1 ia1Var) {
        this.p = ez3Var;
        this.r = ai0Var;
        this.s = e50Var;
        this.q = ia1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
    
        if (r2.m(r13, r1) == r7) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0093, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0091, code lost:
    
        if (r2.m(r13, r1) == r7) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(int[] r14, defpackage.ne0 r15) {
        /*
            r13 = this;
            java.lang.Object r0 = r13.r
            java.lang.String[] r0 = (java.lang.String[]) r0
            boolean r1 = r15 instanceof defpackage.b35
            if (r1 == 0) goto L17
            r1 = r15
            b35 r1 = (defpackage.b35) r1
            int r2 = r1.u
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.u = r2
            goto L1c
        L17:
            b35 r1 = new b35
            r1.<init>(r13, r15)
        L1c:
            java.lang.Object r15 = r1.s
            int r2 = r1.u
            r3 = 0
            ez3 r4 = r13.p
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L38
            if (r2 == r6) goto L32
            if (r2 != r5) goto L2c
            goto L32
        L2c:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r13)
            return r3
        L32:
            int[] r14 = r1.r
            defpackage.u42.R(r15)
            goto L94
        L38:
            defpackage.u42.R(r15)
            java.lang.Object r15 = r4.o
            ia1 r2 = r13.q
            bi0 r7 = defpackage.bi0.o
            if (r15 != 0) goto L52
            java.util.Set r13 = defpackage.aq.E0(r0)
            r1.r = r14
            r1.u = r6
            java.lang.Object r13 = r2.m(r13, r1)
            if (r13 != r7) goto L94
            goto L93
        L52:
            java.lang.Object r13 = r13.s
            int[] r13 = (int[]) r13
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            int r6 = r0.length
            r8 = 0
            r9 = r8
        L5e:
            if (r8 >= r6) goto L7f
            r10 = r0[r8]
            int r11 = r9 + 1
            java.lang.Object r12 = r4.o
            if (r12 == 0) goto L79
            int[] r12 = (int[]) r12
            r9 = r13[r9]
            r12 = r12[r9]
            r9 = r14[r9]
            if (r12 == r9) goto L75
            r15.add(r10)
        L75:
            int r8 = r8 + 1
            r9 = r11
            goto L5e
        L79:
            java.lang.String r13 = "Required value was null."
            defpackage.kp.w(r13)
            return r3
        L7f:
            boolean r13 = r15.isEmpty()
            if (r13 != 0) goto L94
            java.util.Set r13 = defpackage.v70.Q0(r15)
            r1.r = r14
            r1.u = r5
            java.lang.Object r13 = r2.m(r13, r1)
            if (r13 != r7) goto L94
        L93:
            return r7
        L94:
            r4.o = r14
            t45 r13 = defpackage.t45.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d50.a(int[], ne0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    @Override // defpackage.ia1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(java.lang.Object r7, defpackage.ne0 r8) {
        /*
            r6 = this;
            byte r0 = r6.o
            switch(r0) {
                case 0: goto Lc;
                default: goto L5;
            }
        L5:
            int[] r7 = (int[]) r7
            java.lang.Object r6 = r6.a(r7, r8)
            return r6
        Lc:
            boolean r0 = r8 instanceof defpackage.c50
            if (r0 == 0) goto L1f
            r0 = r8
            c50 r0 = (defpackage.c50) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L1f
            int r1 = r1 - r2
            r0.u = r1
            goto L24
        L1f:
            c50 r0 = new c50
            r0.<init>(r6, r8)
        L24:
            java.lang.Object r8 = r0.s
            int r1 = r0.u
            r2 = 0
            ez3 r3 = r6.p
            r4 = 1
            if (r1 == 0) goto L3c
            if (r1 != r4) goto L36
            java.lang.Object r7 = r0.r
            defpackage.u42.R(r8)
            goto L5d
        L36:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r6)
            goto L74
        L3c:
            defpackage.u42.R(r8)
            java.lang.Object r8 = r3.o
            yb2 r8 = (defpackage.yb2) r8
            if (r8 == 0) goto L5d
            d60 r1 = new d60
            java.lang.String r5 = "Child of the scoped flow was cancelled"
            r1.<init>(r5)
            r8.e(r1)
            r0.r = r7
            r0.u = r4
            java.lang.Object r8 = r8.D(r0)
            bi0 r0 = defpackage.bi0.o
            if (r8 != r0) goto L5d
            r2 = r0
            goto L74
        L5d:
            java.lang.Object r8 = r6.r
            ai0 r8 = (defpackage.ai0) r8
            b50 r0 = new b50
            java.lang.Object r1 = r6.s
            e50 r1 = (defpackage.e50) r1
            ia1 r6 = r6.q
            r0.<init>(r1, r6, r7, r2)
            zm4 r6 = defpackage.kp0.M(r8, r2, r0, r4)
            r3.o = r6
            t45 r2 = defpackage.t45.a
        L74:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d50.m(java.lang.Object, ne0):java.lang.Object");
    }

    public d50(ez3 ez3Var, ia1 ia1Var, String[] strArr, int[] iArr) {
        this.p = ez3Var;
        this.q = ia1Var;
        this.r = strArr;
        this.s = iArr;
    }
}
