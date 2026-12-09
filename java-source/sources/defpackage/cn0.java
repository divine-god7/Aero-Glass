package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class cn0 extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 4;
    public byte t;
    public Object u;
    public Object v;
    public Object w;
    public final /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cn0(sg4 sg4Var, ha1 ha1Var, kn4 kn4Var, Object obj, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = sg4Var;
        this.w = ha1Var;
        this.x = kn4Var;
        this.u = obj;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((cn0) r((ne0) obj2, (l15) obj)).t(t45Var);
            case 1:
                return ((cn0) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ((cn0) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return ((cn0) r((ne0) obj2, (ai0) obj)).t(t45Var);
            default:
                ((cn0) r((ne0) obj2, (ia1) obj)).t(t45Var);
                return bi0.o;
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.x;
        switch (b) {
            case u42.s /* 0 */:
                cn0 cn0Var = new cn0(ne0Var, (bg1) obj2, (c44) this.w);
                cn0Var.u = obj;
                return cn0Var;
            case 1:
                return new cn0((sg4) this.v, (ha1) this.w, (kn4) obj2, this.u, ne0Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new cn0((y02) obj2, ne0Var);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new cn0((m93) this.w, (pg1) obj2, ne0Var);
            default:
                cn0 cn0Var2 = new cn0((h35) this.v, (int[]) this.w, (String[]) obj2, ne0Var);
                cn0Var2.u = obj;
                return cn0Var2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0148, code lost:
    
        if (r2.b(r25) == r1) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x025d, code lost:
    
        if (r0 != r11) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x01e1, code lost:
    
        if (r6 == r11) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x01cc, code lost:
    
        if (r6 == r11) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02b6, code lost:
    
        if (r11.b(r12, r25) == r1) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0297, code lost:
    
        if (r11.b(r12, r25) == r1) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x02ad, code lost:
    
        if (defpackage.e44.B(r2, r3, r25) == r1) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x02d4, code lost:
    
        if (defpackage.x92.n(r2, r10, r25) == r1) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x037d, code lost:
    
        if (r0 == r10) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0372, code lost:
    
        if (r1 != r10) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0360, code lost:
    
        if (r8.b(r25) == r10) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b0, code lost:
    
        if (defpackage.kp0.Z((defpackage.rh0) r10, r11, r25) == r3) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x009e, code lost:
    
        if (r10 == r3) goto L41;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0203 A[Catch: all -> 0x0232, TRY_LEAVE, TryCatch #0 {all -> 0x0232, blocks: (B:133:0x01fb, B:135:0x0203), top: B:132:0x01fb }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d9 A[Catch: all -> 0x00eb, TryCatch #5 {all -> 0x00eb, blocks: (B:19:0x00d5, B:21:0x00d9, B:23:0x00e7, B:25:0x00ed, B:29:0x00f2, B:31:0x00f6), top: B:18:0x00d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0094  */
    /* JADX WARN: Type inference failed for: r3v19, types: [k93] */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 926
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn0.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cn0(y02 y02Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.x = y02Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cn0(m93 m93Var, pg1 pg1Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.w = m93Var;
        this.x = pg1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cn0(ne0 ne0Var, bg1 bg1Var, c44 c44Var) {
        super(2, ne0Var);
        this.w = c44Var;
        this.x = bg1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cn0(h35 h35Var, int[] iArr, String[] strArr, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = h35Var;
        this.w = iArr;
        this.x = strArr;
    }
}
