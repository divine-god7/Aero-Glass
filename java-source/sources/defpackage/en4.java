package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class en4 extends rq4 implements qg1 {
    public byte s;
    public /* synthetic */ ia1 t;
    public /* synthetic */ int u;
    public final /* synthetic */ fn4 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en4(fn4 fn4Var, ne0 ne0Var) {
        super(3, ne0Var);
        this.v = fn4Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        int intValue = ((Number) obj2).intValue();
        en4 en4Var = new en4(this.v, (ne0) obj3);
        en4Var.t = (ia1) obj;
        en4Var.u = intValue;
        return en4Var.t(t45.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0088, code lost:
    
        if (r4.m(defpackage.qg4.q, r16) != r13) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0079, code lost:
    
        if (defpackage.w70.y(r2, r16) == r13) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006c, code lost:
    
        if (r4.m(defpackage.qg4.p, r16) == r13) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0048, code lost:
    
        if (r4.m(defpackage.qg4.o, r16) == r13) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0057, code lost:
    
        if (defpackage.w70.y(r14, r16) == r13) goto L34;
     */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r17) {
        /*
            r16 = this;
            r0 = r16
            fn4 r1 = r0.v
            long r2 = r1.p
            ia1 r4 = r0.t
            int r5 = r0.u
            byte r6 = r0.s
            r7 = 0
            r8 = 5
            r9 = 4
            r10 = 3
            r11 = 2
            r12 = 1
            bi0 r13 = defpackage.bi0.o
            if (r6 == 0) goto L37
            if (r6 == r12) goto L33
            if (r6 == r11) goto L2f
            if (r6 == r10) goto L2b
            if (r6 == r9) goto L27
            if (r6 != r8) goto L21
            goto L33
        L21:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r0)
            return r7
        L27:
            defpackage.u42.R(r17)
            goto L7c
        L2b:
            defpackage.u42.R(r17)
            goto L6f
        L2f:
            defpackage.u42.R(r17)
            goto L5a
        L33:
            defpackage.u42.R(r17)
            goto L8b
        L37:
            defpackage.u42.R(r17)
            if (r5 <= 0) goto L4b
            r0.t = r7
            r0.u = r5
            r0.s = r12
            qg4 r1 = defpackage.qg4.o
            java.lang.Object r0 = r4.m(r1, r0)
            if (r0 != r13) goto L8b
            goto L8a
        L4b:
            long r14 = r1.o
            r0.t = r4
            r0.u = r5
            r0.s = r11
            java.lang.Object r1 = defpackage.w70.y(r14, r0)
            if (r1 != r13) goto L5a
            goto L8a
        L5a:
            r11 = 0
            int r1 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r1 <= 0) goto L7c
            r0.t = r4
            r0.u = r5
            r0.s = r10
            qg4 r1 = defpackage.qg4.p
            java.lang.Object r1 = r4.m(r1, r0)
            if (r1 != r13) goto L6f
            goto L8a
        L6f:
            r0.t = r4
            r0.u = r5
            r0.s = r9
            java.lang.Object r1 = defpackage.w70.y(r2, r0)
            if (r1 != r13) goto L7c
            goto L8a
        L7c:
            r0.t = r7
            r0.u = r5
            r0.s = r8
            qg4 r1 = defpackage.qg4.q
            java.lang.Object r0 = r4.m(r1, r0)
            if (r0 != r13) goto L8b
        L8a:
            return r13
        L8b:
            t45 r0 = defpackage.t45.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.en4.t(java.lang.Object):java.lang.Object");
    }
}
