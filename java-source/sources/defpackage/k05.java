package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class k05 extends rq4 implements pg1 {
    public final /* synthetic */ float A;
    public final /* synthetic */ i05 B;
    public final /* synthetic */ w83 C;
    public long s;
    public byte t;
    public /* synthetic */ boolean u;
    public final /* synthetic */ yy0 v;
    public final /* synthetic */ d84 w;
    public final /* synthetic */ float x;
    public final /* synthetic */ dm3 y;
    public final /* synthetic */ float z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k05(float f, float f2, float f3, ne0 ne0Var, yy0 yy0Var, w83 w83Var, dm3 dm3Var, d84 d84Var, i05 i05Var) {
        super(2, ne0Var);
        this.v = yy0Var;
        this.w = d84Var;
        this.x = f;
        this.y = dm3Var;
        this.z = f2;
        this.A = f3;
        this.B = i05Var;
        this.C = w83Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((k05) r((ne0) obj2, bool)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        i05 i05Var = this.B;
        k05 k05Var = new k05(this.x, this.z, this.A, ne0Var, this.v, this.C, this.y, this.w, i05Var);
        k05Var.u = ((Boolean) obj).booleanValue();
        return k05Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0099, code lost:
    
        if (defpackage.n63.x(r1).a(r12, r13) == r5) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0072, code lost:
    
        if (defpackage.w36.a(r12.w, r13, r12) == r5) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x009b, code lost:
    
        return r5;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0099 -> B:11:0x001f). Please report as a decompilation issue!!! */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r13) {
        /*
            r12 = this;
            boolean r0 = r12.u
            byte r1 = r12.t
            r2 = 0
            r3 = 2
            r4 = 1
            bi0 r5 = defpackage.bi0.o
            if (r1 == 0) goto L1c
            if (r1 == r4) goto L16
            if (r1 != r3) goto L10
            goto L1c
        L10:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r12)
            return r2
        L16:
            long r6 = r12.s
            defpackage.u42.R(r13)
            goto L75
        L1c:
            defpackage.u42.R(r13)
        L1f:
            if (r0 == 0) goto L9c
            yy0 r13 = r12.v
            long r6 = r13.a()
            qc3 r13 = new qc3
            r13.<init>(r6)
            r8 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r6 = r6 & r8
            r8 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r1 == 0) goto L3c
            goto L3d
        L3c:
            r13 = r2
        L3d:
            if (r13 == 0) goto L9c
            long r6 = r13.a
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r10 = r6 & r8
            int r13 = (int) r10
            float r13 = java.lang.Float.intBitsToFloat(r13)
            w83 r1 = r12.C
            long r10 = defpackage.s05.d(r1)
            long r8 = r8 & r10
            int r1 = (int) r8
            float r1 = java.lang.Float.intBitsToFloat(r1)
            float r13 = r13 - r1
            float r1 = r12.z
            float r8 = r12.A
            float r9 = r12.x
            dm3 r10 = r12.y
            float r13 = defpackage.s05.f(r13, r9, r10, r1, r8)
            r12.u = r0
            r12.s = r6
            r12.t = r4
            d84 r1 = r12.w
            java.lang.Object r13 = defpackage.w36.a(r1, r13, r12)
            if (r13 != r5) goto L75
            goto L9b
        L75:
            qc3 r13 = new qc3
            r13.<init>(r6)
            i05 r1 = r12.B
            r1.k(r13)
            gv4 r13 = new gv4
            r1 = 14
            r13.<init>(r1)
            r12.u = r0
            r12.s = r6
            r12.t = r3
            rh0 r1 = r12.p
            r1.getClass()
            md r1 = defpackage.n63.x(r1)
            java.lang.Object r13 = r1.a(r12, r13)
            if (r13 != r5) goto L1f
        L9b:
            return r5
        L9c:
            t45 r12 = defpackage.t45.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k05.t(java.lang.Object):java.lang.Object");
    }
}
