package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yv2 extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 1;
    public byte t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv2(boolean z, ym4 ym4Var, boolean z2, w83 w83Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = z;
        this.w = ym4Var;
        this.v = z2;
        this.x = w83Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((yv2) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.x;
        Object obj3 = this.w;
        switch (b) {
            case u42.s /* 0 */:
                return new yv2(this.u, this.v, (re) obj3, (re) obj2, ne0Var);
            default:
                return new yv2(this.u, (ym4) obj3, this.v, (w83) obj2, ne0Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00aa, code lost:
    
        if (r0 == r8) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c7, code lost:
    
        if (r0 == r8) goto L38;
     */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv2.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yv2(boolean z, boolean z2, re reVar, re reVar2, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = z;
        this.v = z2;
        this.w = reVar;
        this.x = reVar2;
    }
}
