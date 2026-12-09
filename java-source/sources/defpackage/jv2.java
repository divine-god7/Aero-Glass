package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jv2 extends rq4 implements pg1 {
    public byte s;
    public final /* synthetic */ bv2 t;
    public final /* synthetic */ float u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jv2(bv2 bv2Var, float f, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = bv2Var;
        this.u = f;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((jv2) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new jv2(this.t, this.u, ne0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004e, code lost:
    
        if (r6.e(r5, r2) == r4) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0026, code lost:
    
        if (r3.c(r5) == r4) goto L15;
     */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r6) {
        /*
            r5 = this;
            byte r0 = r5.s
            r1 = 2
            r2 = 1
            bv2 r3 = r5.t
            bi0 r4 = defpackage.bi0.o
            if (r0 == 0) goto L1d
            if (r0 == r2) goto L19
            if (r0 != r1) goto L12
            defpackage.u42.R(r6)
            goto L51
        L12:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r5)
            r5 = 0
            return r5
        L19:
            defpackage.u42.R(r6)
            goto L29
        L1d:
            defpackage.u42.R(r6)
            r5.s = r2
            java.lang.Object r6 = r3.c(r5)
            if (r6 != r4) goto L29
            goto L50
        L29:
            re r6 = r3.a
            java.lang.Object r0 = r6.d()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r2 = r5.u
            float r0 = r0 + r2
            pm3 r2 = r3.c
            float r2 = r2.h()
            r3 = 0
            float r0 = defpackage.b33.x(r0, r3, r2)
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r0)
            r5.s = r1
            java.lang.Object r5 = r6.e(r5, r2)
            if (r5 != r4) goto L51
        L50:
            return r4
        L51:
            t45 r5 = defpackage.t45.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv2.t(java.lang.Object):java.lang.Object");
    }
}
