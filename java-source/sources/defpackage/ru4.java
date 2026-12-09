package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ru4 implements cu4 {
    public aw4 b;
    public final /* synthetic */ tu4 d;
    public boolean a = true;
    public g24 c = t57.x;

    public ru4(tu4 tu4Var) {
        this.d = tu4Var;
    }

    @Override // defpackage.cu4
    public final void a() {
        f();
    }

    @Override // defpackage.cu4
    public final void d(long j, g24 g24Var) {
        long j2;
        rv4 d;
        rv4 d2;
        tu4 tu4Var = this.d;
        if (tu4Var.i() && ((lu1) tu4Var.q.getValue()) == null) {
            tu4Var.q(lu1.q);
            tu4Var.s = -1;
            this.a = true;
            this.c = g24Var;
            tu4Var.m();
            vp2 vp2Var = tu4Var.d;
            if (vp2Var == null || (d2 = vp2Var.d()) == null || !d2.c(j)) {
                j2 = j;
                vp2 vp2Var2 = tu4Var.d;
                if (vp2Var2 != null && (d = vp2Var2.d()) != null) {
                    int b = d.b(true, j2);
                    tu4Var.b.b(b);
                    bv4 b2 = tu4.b(tu4Var.l().a, im4.a(b, b));
                    tu4Var.e(false);
                    vu1 vu1Var = tu4Var.j;
                    if (vu1Var != null) {
                        vu1Var.a(0);
                    }
                    tu4Var.c.k(b2);
                    tu4Var.v = new aw4(b2.b);
                }
                this.a = false;
            } else {
                if (tu4Var.l().a.p.length() == 0) {
                    return;
                }
                tu4Var.e(false);
                long v = tu4Var.v(bv4.a(tu4Var.l(), null, aw4.b, 5), j, true, false, this.c, true, new wu1(0));
                j2 = j;
                tu4Var.o = new aw4(v);
                this.b = new aw4(v);
            }
            tu4Var.r(nu1.o);
            tu4Var.n = j2;
            tu4Var.p(new qc3(j2));
            tu4Var.p = 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00e2  */
    @Override // defpackage.cu4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(long r10) {
        /*
            r9 = this;
            tu4 r0 = r9.d
            boolean r1 = r0.i()
            if (r1 == 0) goto Le7
            bv4 r1 = r0.l()
            rg r1 = r1.a
            java.lang.String r1 = r1.p
            int r1 = r1.length()
            if (r1 != 0) goto L18
            goto Le7
        L18:
            long r1 = r0.p
            long r10 = defpackage.qc3.f(r1, r10)
            r0.p = r10
            vp2 r10 = r0.d
            r11 = 0
            if (r10 == 0) goto Le4
            rv4 r10 = r10.d()
            if (r10 == 0) goto Le4
            long r1 = r0.n
            long r3 = r0.p
            long r1 = defpackage.qc3.f(r1, r3)
            qc3 r3 = new qc3
            r3.<init>(r1)
            r0.p(r3)
            aw4 r1 = r0.o
            r2 = 9
            if (r1 != 0) goto L92
            qc3 r1 = r0.g()
            r1.getClass()
            long r3 = r1.a
            boolean r1 = r10.c(r3)
            if (r1 != 0) goto L92
            kx3 r1 = r0.b
            long r3 = r0.n
            r5 = 1
            int r3 = r10.b(r5, r3)
            r1.b(r3)
            kx3 r1 = r0.b
            qc3 r4 = r0.g()
            r4.getClass()
            long r6 = r4.a
            int r10 = r10.b(r5, r6)
            r1.b(r10)
            if (r3 != r10) goto L74
            g24 r10 = defpackage.t57.x
        L72:
            r6 = r10
            goto L77
        L74:
            g24 r10 = defpackage.t57.y
            goto L72
        L77:
            bv4 r1 = r0.l()
            qc3 r10 = r0.g()
            r10.getClass()
            long r3 = r10.a
            wu1 r8 = new wu1
            r8.<init>(r2)
            r2 = r3
            r4 = 0
            r5 = 0
            r7 = 1
            long r1 = r0.v(r1, r2, r4, r5, r6, r7, r8)
            goto Ld3
        L92:
            aw4 r1 = r0.o
            if (r1 == 0) goto L9d
            long r3 = r1.a
            r1 = 32
            long r3 = r3 >> r1
            int r1 = (int) r3
            goto La3
        L9d:
            long r3 = r0.n
            int r1 = r10.b(r11, r3)
        La3:
            qc3 r3 = r0.g()
            r3.getClass()
            long r3 = r3.a
            int r10 = r10.b(r11, r3)
            aw4 r3 = r0.o
            if (r3 != 0) goto Lb7
            if (r1 != r10) goto Lb7
            goto Le7
        Lb7:
            bv4 r1 = r0.l()
            qc3 r10 = r0.g()
            r10.getClass()
            long r3 = r10.a
            g24 r6 = r9.c
            wu1 r8 = new wu1
            r8.<init>(r2)
            r2 = r3
            r4 = 0
            r5 = 0
            r7 = 1
            long r1 = r0.v(r1, r2, r4, r5, r6, r7, r8)
        Ld3:
            aw4 r10 = new aw4
            r10.<init>(r1)
            r9.b = r10
            aw4 r10 = r0.o
            boolean r10 = defpackage.aw4.a(r1, r10)
            if (r10 != 0) goto Le4
            r9.a = r11
        Le4:
            r0.u(r11)
        Le7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru4.e(long):void");
    }

    public final void f() {
        tu4 tu4Var = this.d;
        tu4Var.q(null);
        tu4Var.p(null);
        this.c = t57.x;
        tu4Var.u(true);
        aw4 aw4Var = this.b;
        boolean c = aw4.c(aw4Var != null ? aw4Var.a : tu4Var.l().b);
        tu4Var.r(c ? nu1.q : nu1.p);
        vp2 vp2Var = tu4Var.d;
        if (vp2Var != null) {
            vp2Var.m.setValue(Boolean.valueOf(!c && hi6.b(tu4Var, true)));
        }
        vp2 vp2Var2 = tu4Var.d;
        if (vp2Var2 != null) {
            vp2Var2.n.setValue(Boolean.valueOf(!c && hi6.b(tu4Var, false)));
        }
        vp2 vp2Var3 = tu4Var.d;
        if (vp2Var3 != null) {
            vp2Var3.o.setValue(Boolean.valueOf(c && hi6.b(tu4Var, true)));
        }
        if (this.a) {
            tu4Var.n(tu4Var.o);
        }
        tu4Var.o = null;
    }

    @Override // defpackage.cu4
    public final void onCancel() {
        f();
    }

    @Override // defpackage.cu4
    public final void b() {
    }

    @Override // defpackage.cu4
    public final void c() {
    }
}
