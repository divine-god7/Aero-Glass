package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dy1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 2;
    public long t;
    public byte u;
    public final /* synthetic */ Object v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy1(gk2 gk2Var, long j, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = gk2Var;
        this.t = j;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                return ((dy1) r(ne0Var, ai0Var)).t(t45Var);
            case 1:
                ((dy1) r(ne0Var, ai0Var)).t(t45Var);
                return bi0.o;
            default:
                return ((dy1) r(ne0Var, ai0Var)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.v;
        switch (b) {
            case u42.s /* 0 */:
                return new dy1((gk2) obj2, this.t, ne0Var);
            case 1:
                return new dy1((w83) obj2, ne0Var);
            default:
                return new dy1(this.t, (wq4) obj2, ne0Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
    
        if (defpackage.w70.y(8, r11) == r4) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0031, code lost:
    
        if (defpackage.w70.y(r7 - 8, r11) == r4) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007a, code lost:
    
        if (r12 == r4) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f0, code lost:
    
        if ((r7 - r11) < 7776000000L) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c5, code lost:
    
        if (r12 == r4) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00ba, code lost:
    
        if (r1.c(r7, r11) == r4) goto L49;
     */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dy1.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy1(long j, wq4 wq4Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = j;
        this.v = wq4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy1(w83 w83Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = w83Var;
    }
}
