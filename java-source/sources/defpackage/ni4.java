package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ni4 extends rq4 implements pg1 {
    public bz3 s;
    public byte t;
    public final /* synthetic */ qi4 u;
    public final /* synthetic */ float v;
    public final /* synthetic */ bg1 w;
    public final /* synthetic */ a84 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni4(qi4 qi4Var, float f, bg1 bg1Var, a84 a84Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = qi4Var;
        this.v = f;
        this.w = bg1Var;
        this.x = a84Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((ni4) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new ni4(this.u, this.v, this.w, this.x, ne0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
    
        if (r1 == r12) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [mi4] */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r16) {
        /*
            r15 = this;
            qi4 r0 = r15.u
            ui4 r6 = r0.a
            byte r1 = r15.t
            r7 = 0
            r8 = 0
            r9 = 2
            r10 = 1
            bg1 r11 = r15.w
            bi0 r12 = defpackage.bi0.o
            if (r1 == 0) goto L27
            if (r1 == r10) goto L1e
            if (r1 != r9) goto L18
            defpackage.u42.R(r16)
            return r16
        L18:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r0)
            return r7
        L1e:
            bz3 r1 = r15.s
            defpackage.u42.R(r16)
            r14 = r1
            r1 = r16
            goto L87
        L27:
            defpackage.u42.R(r16)
            mp0 r1 = r0.b
            ca1 r1 = r1.a
            hg r2 = new hg
            r2.<init>(r8)
            r3 = 0
            r4 = r3
        L35:
            float r13 = r15.v
            if (r4 >= r10) goto L47
            if (r4 != 0) goto L3c
            goto L3d
        L3c:
            r13 = r8
        L3d:
            float r13 = r1.c(r8, r13)
            r2.e(r13, r4)
            int r4 = r4 + 1
            goto L35
        L47:
            float r1 = r2.a
            float r1 = r6.a(r13, r1)
            boolean r2 = java.lang.Float.isNaN(r1)
            if (r2 == 0) goto L58
            java.lang.String r2 = "calculateApproachOffset returned NaN. Please use a valid value."
            defpackage.k72.c(r2)
        L58:
            bz3 r14 = new bz3
            r14.<init>()
            float r1 = java.lang.Math.abs(r1)
            float r2 = java.lang.Math.signum(r13)
            float r2 = r2 * r1
            r14.o = r2
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r2)
            r11.k(r1)
            float r2 = r14.o
            mi4 r4 = new mi4
            r4.<init>()
            r15.s = r14
            r15.t = r10
            a84 r1 = r15.x
            float r3 = r15.v
            r5 = r15
            java.lang.Object r1 = r0.d(r1, r2, r3, r4, r5)
            if (r1 != r12) goto L87
            goto Lc1
        L87:
            gg r1 = (defpackage.gg) r1
            java.lang.Object r2 = r1.b()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            float r2 = r6.b(r2)
            boolean r3 = java.lang.Float.isNaN(r2)
            if (r3 == 0) goto La2
            java.lang.String r3 = "calculateSnapOffset returned NaN. Please use a valid value."
            defpackage.k72.c(r3)
        La2:
            r14.o = r2
            r3 = 30
            gg r3 = defpackage.o35.D(r1, r8, r8, r3)
            fg r4 = r0.c
            mi4 r0 = new mi4
            r0.<init>()
            r15.s = r7
            r15.t = r9
            r1 = r0
            a84 r0 = r15.x
            r5 = r1
            r1 = r2
            r6 = r15
            java.lang.Object r0 = defpackage.w70.h(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r12) goto Lc2
        Lc1:
            return r12
        Lc2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ni4.t(java.lang.Object):java.lang.Object");
    }
}
