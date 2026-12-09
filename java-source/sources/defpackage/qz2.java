package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qz2 extends rq4 implements pg1 {
    public byte s;
    public final /* synthetic */ char t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ re v;
    public final /* synthetic */ w83 w;
    public final /* synthetic */ w83 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz2(char c, boolean z, re reVar, w83 w83Var, w83 w83Var2, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = c;
        this.u = z;
        this.v = reVar;
        this.w = w83Var;
        this.x = w83Var2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((qz2) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new qz2(this.t, this.u, this.v, this.w, this.x, ne0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0085, code lost:
    
        if (defpackage.re.a(r14.v, r8, r9, null, null, r14, 12) == r6) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0087, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0065, code lost:
    
        if (r14.v.e(r14, r15) == r6) goto L24;
     */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r15) {
        /*
            r14 = this;
            byte r0 = r14.s
            w83 r1 = r14.x
            t45 r2 = defpackage.t45.a
            r3 = 1
            r4 = 0
            r5 = 2
            bi0 r6 = defpackage.bi0.o
            if (r0 == 0) goto L20
            if (r0 == r3) goto L1c
            if (r0 != r5) goto L16
            defpackage.u42.R(r15)
            goto L88
        L16:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r14)
            return r4
        L1c:
            defpackage.u42.R(r15)
            goto L68
        L20:
            defpackage.u42.R(r15)
            lm4 r15 = defpackage.rz2.b
            w83 r15 = r14.w
            java.lang.Object r0 = r15.getValue()
            java.lang.Character r0 = (java.lang.Character) r0
            char r0 = r0.charValue()
            char r7 = r14.t
            if (r7 != r0) goto L36
            return r2
        L36:
            boolean r0 = r14.u
            if (r0 == 0) goto L3c
            r9 = r4
            goto L4b
        L3c:
            java.lang.Object r8 = r15.getValue()
            java.lang.Character r8 = (java.lang.Character) r8
            char r8 = r8.charValue()
            java.lang.Character r9 = new java.lang.Character
            r9.<init>(r8)
        L4b:
            r1.setValue(r9)
            java.lang.Character r7 = java.lang.Character.valueOf(r7)
            r15.setValue(r7)
            if (r0 != 0) goto L88
            java.lang.Float r15 = new java.lang.Float
            r0 = 0
            r15.<init>(r0)
            r14.s = r3
            re r0 = r14.v
            java.lang.Object r15 = r0.e(r14, r15)
            if (r15 != r6) goto L68
            goto L87
        L68:
            java.lang.Float r8 = new java.lang.Float
            r15 = 1065353216(0x3f800000, float:1.0)
            r8.<init>(r15)
            r15 = 0
            kp r0 = defpackage.d21.d
            r3 = 650(0x28a, float:9.11E-43)
            m35 r9 = defpackage.or4.m0(r3, r15, r0, r5)
            r14.s = r5
            re r7 = r14.v
            r10 = 0
            r11 = 0
            r13 = 12
            r12 = r14
            java.lang.Object r14 = defpackage.re.a(r7, r8, r9, r10, r11, r12, r13)
            if (r14 != r6) goto L88
        L87:
            return r6
        L88:
            lm4 r14 = defpackage.rz2.b
            r1.setValue(r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qz2.t(java.lang.Object):java.lang.Object");
    }
}
