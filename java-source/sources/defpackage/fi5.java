package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fi5 extends rq4 implements pg1 {
    public byte s;
    public final /* synthetic */ bz1 t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ tl3 v;
    public final /* synthetic */ a05 w;
    public final /* synthetic */ sg1 x;
    public final /* synthetic */ int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi5(bz1 bz1Var, boolean z, tl3 tl3Var, a05 a05Var, sg1 sg1Var, int i, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = bz1Var;
        this.u = z;
        this.v = tl3Var;
        this.w = a05Var;
        this.x = sg1Var;
        this.y = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((fi5) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new fi5(this.t, this.u, this.v, this.w, this.x, this.y, ne0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0062, code lost:
    
        if (r6.w.c(1.0f, 0.0f, r6) == r5) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0064, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0046, code lost:
    
        if (r6 == r5) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0054, code lost:
    
        if (r7 == r5) goto L33;
     */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r7) {
        /*
            r6 = this;
            byte r0 = r6.s
            r1 = 0
            r2 = 3
            r3 = 2
            r4 = 1
            bi0 r5 = defpackage.bi0.o
            if (r0 == 0) goto L1e
            if (r0 == r4) goto L1a
            if (r0 == r3) goto L10
            if (r0 != r2) goto L14
        L10:
            defpackage.u42.R(r7)
            goto L65
        L14:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r6)
            return r1
        L1a:
            defpackage.u42.R(r7)
            goto L57
        L1e:
            defpackage.u42.R(r7)
            bz1 r7 = r6.t
            if (r7 == 0) goto L27
            yy1 r1 = r7.a
        L27:
            if (r1 != 0) goto L2b
            r7 = -1
            goto L33
        L2b:
            int[] r7 = defpackage.ei5.a
            int r0 = r1.ordinal()
            r7 = r7[r0]
        L33:
            tl3 r0 = r6.v
            if (r7 == r4) goto L49
            if (r7 == r3) goto L3a
            goto L65
        L3a:
            sg1 r7 = r6.x
            if (r7 == 0) goto L65
            r6.s = r2
            int r7 = r6.y
            java.lang.Object r6 = defpackage.tl3.g(r0, r7, r6)
            if (r6 != r5) goto L65
            goto L64
        L49:
            boolean r7 = r6.u
            if (r7 == 0) goto L65
            r6.s = r4
            r7 = 0
            java.lang.Object r7 = defpackage.tl3.g(r0, r7, r6)
            if (r7 != r5) goto L57
            goto L64
        L57:
            r6.s = r3
            a05 r7 = r6.w
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = 0
            java.lang.Object r6 = r7.c(r0, r1, r6)
            if (r6 != r5) goto L65
        L64:
            return r5
        L65:
            t45 r6 = defpackage.t45.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi5.t(java.lang.Object):java.lang.Object");
    }
}
