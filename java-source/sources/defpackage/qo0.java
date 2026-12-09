package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class qo0 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public byte t;
    public /* synthetic */ Object u;
    public Object v;
    public final /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qo0(m22 m22Var, tl3 tl3Var, vj5 vj5Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 3;
        this.v = m22Var;
        this.u = tl3Var;
        this.w = vj5Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((qo0) r((ne0) obj2, (ia1) obj)).t(t45Var);
            case 1:
                return ((qo0) r((ne0) obj2, (yv3) obj)).t(t45Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ((qo0) r((ne0) obj2, (l15) obj)).t(t45Var);
            default:
                return ((qo0) r((ne0) obj2, (ai0) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.w;
        switch (b) {
            case u42.s /* 0 */:
                qo0 qo0Var = new qo0(obj2, ne0Var, (byte) 0);
                qo0Var.u = obj;
                return qo0Var;
            case 1:
                qo0 qo0Var2 = new qo0((rh0) this.v, (ha1) obj2, ne0Var);
                qo0Var2.u = obj;
                return qo0Var2;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                qo0 qo0Var3 = new qo0(obj2, ne0Var, (byte) 2);
                qo0Var3.u = obj;
                return qo0Var3;
            default:
                return new qo0((m22) this.v, (tl3) this.u, (vj5) obj2, ne0Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x00a3, code lost:
    
        if (r8 == r7) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x017a, code lost:
    
        if (r1.b(r3, r21) == r4) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:?, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x018a, code lost:
    
        if (defpackage.kp0.Z(r3, r5, r21) == r4) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x024b, code lost:
    
        if (r0 == r4) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x01e2, code lost:
    
        if (r5 == r4) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0062, code lost:
    
        if (r2 == r8) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0030, code lost:
    
        if (r7 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x00ff, code lost:
    
        if (r15 != false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003b, code lost:
    
        if (defpackage.w70.y(600, r21) == r8) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x024f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0062 -> B:8:0x0033). Please report as a decompilation issue!!! */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 644
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qo0.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qo0(rh0 rh0Var, ha1 ha1Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 1;
        this.v = rh0Var;
        this.w = ha1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qo0(Object obj, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.w = obj;
    }
}
