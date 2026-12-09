package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class tl3 implements q84 {
    public final w83 A;
    public final w83 B;
    public final tm3 C;
    public final tm3 D;
    public final tm3 E;
    public final tm3 F;
    public boolean a;
    public il3 b;
    public final tm3 c;
    public final kl3 d;
    public int e;
    public int f;
    public long g;
    public long h;
    public float i;
    public float j;
    public final pq0 k;
    public final boolean l;
    public final tm3 m;
    public tu0 n;
    public int o;
    public final u73 p;
    public final qm3 q;
    public final qm3 r;
    public final ov0 s;
    public final eo2 t;
    public final xk3 u;
    public final j00 v;
    public final aw w;
    public final tm3 x;
    public final ql3 y;
    public final bo2 z;

    public tl3(float f, int i) {
        double d = f;
        if (-0.5d > d || d > 0.5d) {
            k72.a("currentPageOffsetFraction " + f + " is not within the range -0.5 to 0.5");
        }
        this.c = ux5.x(new qc3(0L));
        this.d = new kl3(f, i, this);
        this.e = i;
        this.g = Long.MAX_VALUE;
        final byte b = 0;
        this.k = new pq0(new bg1(this) { // from class: nl3
            public final /* synthetic */ tl3 p;

            {
                this.p = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00ab  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00e2  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x00b6  */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v7 */
            /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Float] */
            /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Number] */
            /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.Long] */
            @Override // defpackage.bg1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object k(java.lang.Object r15) {
                /*
                    Method dump skipped, instructions count: 246
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.nl3.k(java.lang.Object):java.lang.Object");
            }
        });
        final byte b2 = 1;
        this.l = true;
        this.m = new tm3(wl3.b, c53.y);
        this.n = wl3.a;
        this.p = new u73();
        this.q = new qm3(-1);
        this.r = new qm3(i);
        o63 o63Var = o63.y;
        vn2 vn2Var = new vn2(this, (byte) 2);
        sk skVar = mj4.a;
        this.s = new ov0(vn2Var, o63Var);
        new mq(0);
        ej4.h().g();
        gc3.a.getClass();
        eo2 eo2Var = new eo2(new bg1(this) { // from class: nl3
            public final /* synthetic */ tl3 p;

            {
                this.p = this;
            }

            @Override // defpackage.bg1
            public final Object k(Object obj) {
                /*
                    Method dump skipped, instructions count: 246
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.nl3.k(java.lang.Object):java.lang.Object");
            }
        });
        this.t = eo2Var;
        this.u = new xk3(new m04((Object) this, (byte) 16), eo2Var, new vn2(this, (byte) 3));
        this.v = new j00((byte) 1);
        this.w = new aw();
        this.x = ux5.x(null);
        this.y = new ql3(this);
        pd0.b(0, 0, 0, 0, 15);
        this.z = new bo2();
        this.A = ux5.k();
        this.B = ux5.k();
        Boolean bool = Boolean.FALSE;
        this.C = ux5.x(bool);
        this.D = ux5.x(bool);
        this.E = ux5.x(bool);
        this.F = ux5.x(bool);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0078, code lost:
    
        if (r9.d(r7, r8, r0) != r5) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007a, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        if (r6.i(r0) == r5) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object r(defpackage.tl3 r6, defpackage.b93 r7, defpackage.pg1 r8, defpackage.pe0 r9) {
        /*
            boolean r0 = r9 instanceof defpackage.rl3
            if (r0 == 0) goto L13
            r0 = r9
            rl3 r0 = (defpackage.rl3) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w = r1
            goto L18
        L13:
            rl3 r0 = new rl3
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.u
            int r1 = r0.w
            r2 = 0
            r3 = 2
            r4 = 1
            bi0 r5 = defpackage.bi0.o
            if (r1 == 0) goto L40
            if (r1 == r4) goto L33
            if (r1 != r3) goto L2d
            tl3 r6 = r0.r
            defpackage.u42.R(r9)
            goto L7b
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r6)
            return r2
        L33:
            rq4 r6 = r0.t
            r8 = r6
            pg1 r8 = (defpackage.pg1) r8
            b93 r7 = r0.s
            tl3 r6 = r0.r
            defpackage.u42.R(r9)
            goto L55
        L40:
            defpackage.u42.R(r9)
            r0.r = r6
            r0.s = r7
            r9 = r8
            rq4 r9 = (defpackage.rq4) r9
            r0.t = r9
            r0.w = r4
            java.lang.Object r9 = r6.i(r0)
            if (r9 != r5) goto L55
            goto L7a
        L55:
            pq0 r9 = r6.k
            boolean r9 = r9.b()
            if (r9 != 0) goto L6a
            kl3 r9 = r6.d
            qm3 r9 = r9.b
            int r9 = r9.h()
            qm3 r1 = r6.r
            r1.i(r9)
        L6a:
            pq0 r9 = r6.k
            r0.r = r6
            r0.s = r2
            r0.t = r2
            r0.w = r3
            java.lang.Object r7 = r9.d(r7, r8, r0)
            if (r7 != r5) goto L7b
        L7a:
            return r5
        L7b:
            r7 = -1
            qm3 r6 = r6.q
            r6.i(r7)
            t45 r6 = defpackage.t45.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tl3.r(tl3, b93, pg1, pe0):java.lang.Object");
    }

    public static Object s(tl3 tl3Var, int i, rq4 rq4Var) {
        tl3Var.getClass();
        Object d = tl3Var.d(b93.o, new sl3(tl3Var, i, null), rq4Var);
        return d == bi0.o ? d : t45.a;
    }

    @Override // defpackage.q84
    public final boolean a() {
        return ((Boolean) this.D.getValue()).booleanValue();
    }

    @Override // defpackage.q84
    public final boolean b() {
        return this.k.b();
    }

    @Override // defpackage.q84
    public final boolean c() {
        return ((Boolean) this.C.getValue()).booleanValue();
    }

    @Override // defpackage.q84
    public final Object d(b93 b93Var, pg1 pg1Var, pe0 pe0Var) {
        return r(this, b93Var, pg1Var, pe0Var);
    }

    @Override // defpackage.q84
    public final float e(float f) {
        return this.k.e(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(int r12, defpackage.lm4 r13, defpackage.ne0 r14) {
        /*
            r11 = this;
            boolean r3 = r14 instanceof defpackage.ol3
            if (r3 == 0) goto L14
            r3 = r14
            ol3 r3 = (defpackage.ol3) r3
            int r4 = r3.v
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L14
            int r4 = r4 - r5
            r3.v = r4
        L12:
            r6 = r3
            goto L1a
        L14:
            ol3 r3 = new ol3
            r3.<init>(r11, r14)
            goto L12
        L1a:
            java.lang.Object r2 = r6.t
            int r3 = r6.v
            r7 = 0
            r4 = 0
            t45 r8 = defpackage.t45.a
            r9 = 2
            r5 = 1
            bi0 r10 = defpackage.bi0.o
            if (r3 == 0) goto L40
            if (r3 == r5) goto L36
            if (r3 != r9) goto L30
            defpackage.u42.R(r2)
            return r8
        L30:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r0)
            return r7
        L36:
            int r0 = r6.r
            lm4 r3 = r6.s
            defpackage.u42.R(r2)
            r2 = r4
            r4 = r3
            goto L6f
        L40:
            defpackage.u42.R(r2)
            kl3 r2 = r11.d
            qm3 r3 = r2.b
            int r3 = r3.h()
            if (r12 != r3) goto L58
            pm3 r2 = r2.c
            float r2 = r2.h()
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L58
            goto L8e
        L58:
            int r2 = r11.l()
            if (r2 != 0) goto L5f
            goto L8e
        L5f:
            r6.s = r13
            r6.r = r12
            r6.v = r5
            java.lang.Object r3 = r11.i(r6)
            if (r3 != r10) goto L6c
            goto L8d
        L6c:
            r0 = r12
            r2 = r4
            r4 = r13
        L6f:
            int r0 = r11.j(r0)
            int r3 = r11.n()
            float r3 = (float) r3
            float r3 = r3 * r2
            r2 = r0
            pl3 r0 = new pl3
            r5 = 0
            r1 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r6.s = r7
            r6.v = r9
            b93 r2 = defpackage.b93.o
            java.lang.Object r0 = r11.d(r2, r0, r6)
            if (r0 != r10) goto L8e
        L8d:
            return r10
        L8e:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tl3.f(int, lm4, ne0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0339, code lost:
    
        if (q() == false) goto L136;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0230 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02ac  */
    /* JADX WARN: Type inference failed for: r5v20, types: [int] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(defpackage.il3 r21, boolean r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 897
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tl3.h(il3, boolean, boolean):void");
    }

    public final Object i(pe0 pe0Var) {
        Object j;
        return (this.m.getValue() == wl3.b && (j = this.w.j(pe0Var)) == bi0.o) ? j : t45.a;
    }

    public final int j(int i) {
        if (l() > 0) {
            return b33.y(i, 0, l() - 1);
        }
        return 0;
    }

    public final il3 k() {
        return (il3) this.m.getValue();
    }

    public abstract int l();

    public final int m() {
        return ((il3) this.m.getValue()).b;
    }

    public final int n() {
        return ((il3) this.m.getValue()).c + m();
    }

    public final int o() {
        return ((Number) this.s.getValue()).intValue();
    }

    public final long p() {
        return ((qc3) this.c.getValue()).a;
    }

    public final boolean q() {
        return ((int) Float.intBitsToFloat((int) (p() >> 32))) == 0 && ((int) Float.intBitsToFloat((int) (p() & 4294967295L))) == 0;
    }

    public final void t(int i, float f, boolean z) {
        kl3 kl3Var = this.d;
        qm3 qm3Var = kl3Var.b;
        pm3 pm3Var = kl3Var.c;
        if (qm3Var.h() != i || pm3Var.h() != f) {
            this.u.g();
        }
        kl3Var.b.i(i);
        kl3Var.f.b(i);
        pm3Var.i(f);
        kl3Var.e = null;
        if (!z) {
            this.B.setValue(t45.a);
            return;
        }
        gl2 gl2Var = (gl2) this.x.getValue();
        if (gl2Var != null) {
            gl2Var.k();
        }
    }
}
