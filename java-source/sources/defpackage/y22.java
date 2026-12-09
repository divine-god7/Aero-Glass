package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class y22 extends f53 implements bt3 {
    public u73 C;
    public s22 D;

    @Override // defpackage.bt3
    public final void S(qs3 qs3Var, rs3 rs3Var, long j) {
        if (rs3Var == rs3.p) {
            int i = qs3Var.f;
            ne0 ne0Var = null;
            if (i == 4) {
                kp0.M(S0(), null, new x22(this, ne0Var, (byte) 0), 3);
            } else if (i == 5) {
                kp0.M(S0(), null, new x22(this, ne0Var, (byte) 1), 3);
            }
        }
    }

    @Override // defpackage.f53
    public final void X0() {
        g1();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e1(defpackage.pe0 r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof defpackage.v22
            if (r0 == 0) goto L13
            r0 = r5
            v22 r0 = (defpackage.v22) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            v22 r0 = new v22
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.s
            int r1 = r0.u
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            s22 r0 = r0.r
            defpackage.u42.R(r5)
            goto L4a
        L27:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            r4 = 0
            return r4
        L2e:
            defpackage.u42.R(r5)
            s22 r5 = r4.D
            if (r5 != 0) goto L4c
            s22 r5 = new s22
            r5.<init>()
            u73 r1 = r4.C
            r0.r = r5
            r0.u = r2
            java.lang.Object r0 = r1.a(r5, r0)
            bi0 r1 = defpackage.bi0.o
            if (r0 != r1) goto L49
            return r1
        L49:
            r0 = r5
        L4a:
            r4.D = r0
        L4c:
            t45 r4 = defpackage.t45.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y22.e1(pe0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f1(defpackage.pe0 r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof defpackage.w22
            if (r0 == 0) goto L13
            r0 = r5
            w22 r0 = (defpackage.w22) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            w22 r0 = new w22
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.r
            int r1 = r0.t
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2c
            if (r1 != r3) goto L26
            defpackage.u42.R(r5)
            goto L45
        L26:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            return r2
        L2c:
            defpackage.u42.R(r5)
            s22 r5 = r4.D
            if (r5 == 0) goto L47
            t22 r1 = new t22
            r1.<init>(r5)
            u73 r5 = r4.C
            r0.t = r3
            java.lang.Object r5 = r5.a(r1, r0)
            bi0 r0 = defpackage.bi0.o
            if (r5 != r0) goto L45
            return r0
        L45:
            r4.D = r2
        L47:
            t45 r4 = defpackage.t45.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y22.f1(pe0):java.lang.Object");
    }

    public final void g1() {
        s22 s22Var = this.D;
        if (s22Var != null) {
            this.C.b(new t22(s22Var));
            this.D = null;
        }
    }

    @Override // defpackage.bt3
    public final void x0() {
        g1();
    }
}
