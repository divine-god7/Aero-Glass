package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nu4 extends rq4 implements bg1 {
    public byte s;
    public final /* synthetic */ tu4 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nu4(tu4 tu4Var, ne0 ne0Var) {
        super(1, ne0Var);
        this.t = tu4Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        return new nu4(this.t, (ne0) obj).t(t45.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
    
        if (r13 == r6) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0069, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0028, code lost:
    
        if (r5.t(r13) == r6) goto L28;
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
            r1 = 0
            t45 r2 = defpackage.t45.a
            r3 = 2
            r4 = 1
            tu4 r5 = r13.t
            bi0 r6 = defpackage.bi0.o
            if (r0 == 0) goto L1f
            if (r0 == r4) goto L1b
            if (r0 != r3) goto L15
            defpackage.u42.R(r14)
            goto L6a
        L15:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r13)
            return r1
        L1b:
            defpackage.u42.R(r14)
            goto L2b
        L1f:
            defpackage.u42.R(r14)
            r13.s = r4
            java.lang.Object r14 = r5.t(r13)
            if (r14 != r6) goto L2b
            goto L69
        L2b:
            dm3 r14 = r5.f()
            if (r14 == 0) goto L6a
            java.lang.Object r0 = r14.o
            r12 = r0
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r14 = r14.p
            aw4 r14 = (defpackage.aw4) r14
            long r8 = r14.a
            rr3 r11 = r5.i
            if (r11 == 0) goto L6a
            r13.s = r3
            int r14 = r12.length()
            if (r14 != 0) goto L49
            goto L4f
        L49:
            boolean r14 = defpackage.aw4.c(r8)
            if (r14 == 0) goto L51
        L4f:
            r13 = r2
            goto L63
        L51:
            fg2 r7 = new fg2
            r10 = 0
            r7.<init>(r8, r10, r11, r12)
            rh0 r14 = r11.a
            en0 r0 = new en0
            r3 = 5
            r0.<init>(r11, r7, r1, r3)
            java.lang.Object r13 = defpackage.kp0.Z(r14, r0, r13)
        L63:
            if (r13 != r6) goto L66
            goto L67
        L66:
            r13 = r2
        L67:
            if (r13 != r6) goto L6a
        L69:
            return r6
        L6a:
            r5.A = r4
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nu4.t(java.lang.Object):java.lang.Object");
    }
}
