package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mb1 extends rq4 implements qg1 {
    public ia1 s;
    public byte t;
    public /* synthetic */ ia1 u;
    public /* synthetic */ Object[] v;
    public final /* synthetic */ sg1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb1(ne0 ne0Var, sg1 sg1Var) {
        super(3, ne0Var);
        this.w = sg1Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        mb1 mb1Var = new mb1((ne0) obj3, this.w);
        mb1Var.u = (ia1) obj;
        mb1Var.v = (Object[]) obj2;
        return mb1Var.t(t45.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004d, code lost:
    
        if (r0.m(r14, r12) == r6) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
    
        if (r14 == r6) goto L15;
     */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r14) {
        /*
            r13 = this;
            ia1 r0 = r13.u
            java.lang.Object[] r1 = r13.v
            byte r2 = r13.t
            r3 = 2
            r4 = 1
            r5 = 0
            bi0 r6 = defpackage.bi0.o
            if (r2 == 0) goto L22
            if (r2 == r4) goto L1b
            if (r2 != r3) goto L15
            defpackage.u42.R(r14)
            goto L50
        L15:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r13)
            return r5
        L1b:
            ia1 r0 = r13.s
            defpackage.u42.R(r14)
            r12 = r13
            goto L41
        L22:
            defpackage.u42.R(r14)
            r14 = 0
            r8 = r1[r14]
            r9 = r1[r4]
            r10 = r1[r3]
            r14 = 3
            r11 = r1[r14]
            r13.u = r5
            r13.v = r5
            r13.s = r0
            r13.t = r4
            sg1 r7 = r13.w
            r12 = r13
            java.lang.Object r14 = r7.l(r8, r9, r10, r11, r12)
            if (r14 != r6) goto L41
            goto L4f
        L41:
            r12.u = r5
            r12.v = r5
            r12.s = r5
            r12.t = r3
            java.lang.Object r13 = r0.m(r14, r12)
            if (r13 != r6) goto L50
        L4f:
            return r6
        L50:
            t45 r13 = defpackage.t45.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mb1.t(java.lang.Object):java.lang.Object");
    }
}
