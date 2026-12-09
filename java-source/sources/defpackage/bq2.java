package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bq2 extends j24 implements pg1 {
    public byte q;
    public /* synthetic */ Object r;
    public final /* synthetic */ vu1 s;
    public final /* synthetic */ w83 t;
    public final /* synthetic */ float u;
    public final /* synthetic */ s52 v;
    public final /* synthetic */ w83 w;
    public final /* synthetic */ w83 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bq2(vu1 vu1Var, w83 w83Var, float f, s52 s52Var, w83 w83Var2, w83 w83Var3, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = vu1Var;
        this.t = w83Var;
        this.u = f;
        this.v = s52Var;
        this.w = w83Var2;
        this.x = w83Var3;
    }

    public static final void v(vu1 vu1Var, w83 w83Var, float f, s52 s52Var, w83 w83Var2, w83 w83Var3, float f2) {
        w83Var.setValue(Float.valueOf(f2));
        int y = b33.y((int) ((f2 / f) * s52Var.size()), 0, s52Var.size() - 1);
        Integer num = (Integer) w83Var2.getValue();
        if (num != null && y == num.intValue()) {
            return;
        }
        if (((Integer) w83Var2.getValue()) != null) {
            vu1Var.a(26);
        }
        w83Var2.setValue(Integer.valueOf(y));
        ((bg1) w83Var3.getValue()).k(Integer.valueOf(y));
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((bq2) r((ne0) obj2, (wq4) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        bq2 bq2Var = new bq2(this.s, this.t, this.u, this.v, this.w, this.x, ne0Var);
        bq2Var.r = obj;
        return bq2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0073, code lost:
    
        if (defpackage.rz0.l(r1, r7, r14, r21) == r6) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0075, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        if (r2 == r6) goto L15;
     */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            java.lang.Object r1 = r0.r
            wq4 r1 = (defpackage.wq4) r1
            byte r2 = r0.q
            r3 = 2
            r4 = 1
            r5 = 0
            bi0 r6 = defpackage.bi0.o
            if (r2 == 0) goto L23
            if (r2 == r4) goto L1d
            if (r2 != r3) goto L17
            defpackage.u42.R(r22)
            goto L76
        L17:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r0)
            return r5
        L1d:
            defpackage.u42.R(r22)
            r2 = r22
            goto L32
        L23:
            defpackage.u42.R(r22)
            r0.r = r1
            r0.q = r4
            r2 = 3
            java.lang.Object r2 = defpackage.gs4.b(r1, r0, r2)
            if (r2 != r6) goto L32
            goto L75
        L32:
            xs3 r2 = (defpackage.xs3) r2
            long r7 = r2.c
            r9 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r9
            int r4 = (int) r7
            float r13 = java.lang.Float.intBitsToFloat(r4)
            vu1 r7 = r0.s
            w83 r8 = r0.t
            float r9 = r0.u
            s52 r10 = r0.v
            w83 r11 = r0.w
            w83 r12 = r0.x
            v(r7, r8, r9, r10, r11, r12, r13)
            r20 = r12
            long r7 = r2.a
            aq2 r14 = new aq2
            vu1 r15 = r0.s
            w83 r2 = r0.t
            float r4 = r0.u
            s52 r9 = r0.v
            w83 r10 = r0.w
            r16 = r2
            r17 = r4
            r18 = r9
            r19 = r10
            r14.<init>()
            r0.r = r5
            r0.q = r3
            java.lang.Object r1 = defpackage.rz0.l(r1, r7, r14, r0)
            if (r1 != r6) goto L76
        L75:
            return r6
        L76:
            w83 r1 = r0.t
            r1.setValue(r5)
            w83 r0 = r0.w
            r0.setValue(r5)
            t45 r0 = defpackage.t45.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq2.t(java.lang.Object):java.lang.Object");
    }
}
