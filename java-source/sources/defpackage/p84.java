package defpackage;

import android.view.KeyEvent;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class p84 extends gr0 implements jd2, wa4, bt3, x62, lc0, b01 {
    public li3 E;
    public j1 F;
    public boolean G;
    public u73 H;
    public i10 I;
    public xz0 J;
    public boolean K;
    public boolean L;
    public py0 M;
    public long N;
    public gi1 O;
    public gi1 P;
    public sy0 Q;
    public ry0 R;
    public qy0 S;
    public mu6 T;
    public k44 U;
    public c15 V;
    public w62 W;
    public final da3 X;
    public y Y;
    public i1 Z;
    public boolean a0;
    public boolean b0;
    public h63 c0;
    public g15 d0;
    public final sp0 e0;
    public final x84 f0;
    public final se1 g0;
    public final zc1 h0;
    public final zd0 i0;

    public p84(s00 s00Var, u91 u91Var, u73 u73Var, li3 li3Var, mj3 mj3Var, q84 q84Var, boolean z, boolean z2) {
        j1 j1Var = d7.a;
        this.E = li3Var;
        this.F = j1Var;
        this.G = z;
        this.H = u73Var;
        this.N = 0L;
        this.X = new da3();
        sp0 sp0Var = new sp0(new mp0(new n13((tu0) k84.c)));
        this.e0 = sp0Var;
        x84 x84Var = new x84(q84Var, mj3Var, u91Var == null ? sp0Var : u91Var, li3Var, z2, this.X, this, new m84(this, (byte) 0));
        this.f0 = x84Var;
        se1 se1Var = new se1();
        se1Var.p = x84Var;
        se1Var.o = z;
        this.g0 = se1Var;
        zc1 zc1Var = new zc1(2, null, 10);
        e1(zc1Var);
        this.h0 = zc1Var;
        zd0 zd0Var = new zd0(li3Var, x84Var, z2, s00Var, new m84(this, (byte) 1));
        e1(zd0Var);
        this.i0 = zd0Var;
        e1(new ha3(se1Var, this.X));
        p00 p00Var = new p00();
        p00Var.C = zd0Var;
        e1(p00Var);
    }

    public static void k1(p84 p84Var, xs3 xs3Var, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        ry0 ry0Var = p84Var.R;
        if (ry0Var == null) {
            ry0Var = new ry0();
            p84Var.R = ry0Var;
        }
        ry0Var.d(xs3Var);
        ry0Var.e(j);
        c15 c15Var = p84Var.V;
        li3 li3Var = p84Var.E;
        if (c15Var == null) {
            p84Var.V = new c15(li3Var);
        } else {
            c15Var.e(li3Var);
            c15 c15Var2 = p84Var.V;
            if (c15Var2 != null) {
                c15Var2.c(j2);
            }
        }
        ry0Var.f(false);
        p84Var.T = ry0Var;
    }

    @Override // defpackage.x62
    public final void I() {
        w62 w62Var = this.W;
        if (w62Var != null) {
            w62Var.f();
        }
    }

    @Override // defpackage.bi1
    public final String K0() {
        if (!this.G) {
            return "idle";
        }
        mu6 mu6Var = this.T;
        return mu6Var instanceof py0 ? ((py0) mu6Var).c() ? "waiting" : "idle" : ((mu6Var instanceof ry0) || (mu6Var instanceof qy0)) ? "waiting" : mu6Var instanceof sy0 ? "recognized" : "idle";
    }

    @Override // defpackage.x62
    public final void N(a9 a9Var, rs3 rs3Var) {
        if (this.G) {
            w62 w62Var = this.W;
            if (w62Var == null) {
                w62Var = new w62(this);
                this.W = w62Var;
            }
            if (this.P == null) {
                gi1 a = ty6.a(w62Var);
                e1(a);
                this.P = a;
            }
            w62 w62Var2 = this.W;
            if (w62Var2 != null) {
                w62Var2.d(a9Var, rs3Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x029b  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r21v0, types: [bi1, f53, fr0, gr0, lc0, p84] */
    @Override // defpackage.bt3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void S(defpackage.qs3 r22, defpackage.rs3 r23, long r24) {
        /*
            Method dump skipped, instructions count: 1167
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p84.S(qs3, rs3, long):void");
    }

    @Override // defpackage.f53
    public final boolean T0() {
        return false;
    }

    @Override // defpackage.f53
    public final void W0() {
        h63 h63Var = this.c0;
        if (h63Var != null) {
            h63Var.b(x92.X(this).M);
        }
        g15 g15Var = this.d0;
        if (g15Var != null) {
            g15Var.b(x92.X(this).M);
        }
        if (this.B) {
            tu0 tu0Var = x92.X(this).M;
            sp0 sp0Var = this.e0;
            sp0Var.getClass();
            sp0Var.a = new mp0(new n13(tu0Var));
        }
    }

    @Override // defpackage.f53
    public final void X0() {
        this.K = false;
        h1();
        gi1 gi1Var = this.P;
        if (gi1Var != null) {
            f1(gi1Var);
        }
        gi1 gi1Var2 = this.O;
        if (gi1Var2 != null) {
            f1(gi1Var2);
        }
        this.P = null;
        this.O = null;
    }

    @Override // defpackage.fr0
    public final void a() {
        x0();
        h63 h63Var = this.c0;
        if (h63Var != null) {
            h63Var.b(x92.X(this).M);
        }
        g15 g15Var = this.d0;
        if (g15Var != null) {
            g15Var.b(x92.X(this).M);
        }
        x0();
        if (this.B) {
            tu0 tu0Var = x92.X(this).M;
            sp0 sp0Var = this.e0;
            sp0Var.getClass();
            sp0Var.a = new mp0(new n13(tu0Var));
        }
    }

    public final void h1() {
        xz0 xz0Var = this.J;
        if (xz0Var != null) {
            u73 u73Var = this.H;
            if (u73Var != null) {
                u73Var.b(new wz0(xz0Var));
            }
            this.J = null;
        }
    }

    public final void i1() {
        this.N = 0L;
        py0 py0Var = this.M;
        if (py0Var == null) {
            py0Var = new py0();
            this.M = py0Var;
        }
        py0Var.d(oy0.q);
        py0Var.e(false);
        py0Var.f(false);
        this.T = py0Var;
    }

    @Override // defpackage.jd2
    public final boolean j0(KeyEvent keyEvent) {
        long floatToRawIntBits;
        if (this.G) {
            long a = u17.a(keyEvent);
            int i = ed2.O;
            if ((ed2.a(a, q17.l()) || ed2.a(u17.a(keyEvent), q17.m())) && t17.a(u17.b(keyEvent), 2) && !u17.c(keyEvent)) {
                boolean z = this.f0.d == li3.o;
                zd0 zd0Var = this.i0;
                if (z) {
                    int f1 = (int) (zd0Var.f1() & 4294967295L);
                    floatToRawIntBits = (Float.floatToRawIntBits(0.0f) << 32) | (4294967295L & Float.floatToRawIntBits(ed2.a(u17.a(keyEvent), q17.m()) ? f1 : -f1));
                } else {
                    int f12 = (int) (zd0Var.f1() >> 32);
                    floatToRawIntBits = (Float.floatToRawIntBits(0.0f) & 4294967295L) | (Float.floatToRawIntBits(ed2.a(u17.a(keyEvent), q17.m()) ? f12 : -f12) << 32);
                }
                kp0.M(S0(), null, new o84(this, floatToRawIntBits, null, (byte) 0), 3);
                return true;
            }
        }
        return false;
    }

    public final void j1(xs3 xs3Var, long j, c15 c15Var) {
        qy0 qy0Var = this.S;
        if (qy0Var == null) {
            qy0Var = new qy0();
            this.S = qy0Var;
        }
        qy0Var.c(xs3Var);
        qy0Var.d(j);
        c15.d(c15Var);
        this.T = qy0Var;
    }

    @Override // defpackage.b01
    public final li3 k() {
        return this.E;
    }

    @Override // defpackage.jd2
    public final boolean l(KeyEvent keyEvent) {
        return false;
    }

    public final void l1(xy0 xy0Var) {
        if ((xy0Var instanceof vy0) && !this.K) {
            this.K = true;
            t1();
        }
        p1().c(xy0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m1(defpackage.pe0 r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof defpackage.tz0
            if (r0 == 0) goto L13
            r0 = r6
            tz0 r0 = (defpackage.tz0) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            tz0 r0 = new tz0
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.r
            int r1 = r0.t
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2c
            if (r1 != r3) goto L26
            defpackage.u42.R(r6)
            goto L47
        L26:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r5)
            return r2
        L2c:
            defpackage.u42.R(r6)
            xz0 r6 = r5.J
            if (r6 == 0) goto L49
            u73 r1 = r5.H
            if (r1 == 0) goto L47
            wz0 r4 = new wz0
            r4.<init>(r6)
            r0.t = r3
            java.lang.Object r6 = r1.a(r4, r0)
            bi0 r0 = defpackage.bi0.o
            if (r6 != r0) goto L47
            return r0
        L47:
            r5.J = r2
        L49:
            wy0 r6 = new wy0
            r0 = 0
            r6.<init>(r0)
            boolean r0 = r5.B
            if (r0 != 0) goto L55
            goto L66
        L55:
            da3 r0 = r5.X
            ai0 r0 = r0.c()
            gy1 r1 = new gy1
            r3 = 27
            r1.<init>(r6, r5, r2, r3)
            r5 = 3
            defpackage.kp0.M(r0, r2, r1, r5)
        L66:
            t45 r5 = defpackage.t45.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p84.m1(pe0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0053, code lost:
    
        if (r1.a(r5, r0) == r4) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n1(defpackage.vy0 r7, defpackage.pe0 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.uz0
            if (r0 == 0) goto L13
            r0 = r8
            uz0 r0 = (defpackage.uz0) r0
            int r1 = r0.v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.v = r1
            goto L18
        L13:
            uz0 r0 = new uz0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.t
            int r1 = r0.v
            r2 = 2
            r3 = 1
            bi0 r4 = defpackage.bi0.o
            if (r1 == 0) goto L3b
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2e
            xz0 r7 = r0.s
            vy0 r0 = r0.r
            defpackage.u42.R(r8)
            goto L6e
        L2e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r6)
            r6 = 0
            return r6
        L35:
            vy0 r7 = r0.r
            defpackage.u42.R(r8)
            goto L56
        L3b:
            defpackage.u42.R(r8)
            xz0 r8 = r6.J
            if (r8 == 0) goto L56
            u73 r1 = r6.H
            if (r1 == 0) goto L56
            wz0 r5 = new wz0
            r5.<init>(r8)
            r0.r = r7
            r0.v = r3
            java.lang.Object r8 = r1.a(r5, r0)
            if (r8 != r4) goto L56
            goto L6b
        L56:
            xz0 r8 = new xz0
            r8.<init>()
            u73 r1 = r6.H
            if (r1 == 0) goto L70
            r0.r = r7
            r0.s = r8
            r0.v = r2
            java.lang.Object r0 = r1.a(r8, r0)
            if (r0 != r4) goto L6c
        L6b:
            return r4
        L6c:
            r0 = r7
            r7 = r8
        L6e:
            r8 = r7
            r7 = r0
        L70:
            r6.J = r8
            r7.getClass()
            t45 r6 = defpackage.t45.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p84.n1(vy0, pe0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o1(defpackage.wy0 r6, defpackage.pe0 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof defpackage.vz0
            if (r0 == 0) goto L13
            r0 = r7
            vz0 r0 = (defpackage.vz0) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            vz0 r0 = new vz0
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.s
            int r1 = r0.u
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2e
            if (r1 != r3) goto L28
            wy0 r6 = r0.r
            defpackage.u42.R(r7)
            goto L4b
        L28:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r5)
            return r2
        L2e:
            defpackage.u42.R(r7)
            xz0 r7 = r5.J
            if (r7 == 0) goto L4d
            u73 r1 = r5.H
            if (r1 == 0) goto L4b
            yz0 r4 = new yz0
            r4.<init>(r7)
            r0.r = r6
            r0.u = r3
            java.lang.Object r7 = r1.a(r4, r0)
            bi0 r0 = defpackage.bi0.o
            if (r7 != r0) goto L4b
            return r0
        L4b:
            r5.J = r2
        L4d:
            boolean r7 = r5.B
            if (r7 != 0) goto L52
            goto L63
        L52:
            da3 r7 = r5.X
            ai0 r7 = r7.c()
            gy1 r0 = new gy1
            r1 = 27
            r0.<init>(r6, r5, r2, r1)
            r5 = 3
            defpackage.kp0.M(r7, r2, r0, r5)
        L63:
            t45 r5 = defpackage.t45.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p84.o1(wy0, pe0):java.lang.Object");
    }

    public final v40 p1() {
        i10 i10Var = this.I;
        if (i10Var != null) {
            return i10Var;
        }
        kp.q("Events channel not initialized.");
        return null;
    }

    public final k44 q1() {
        k44 k44Var = this.U;
        if (k44Var != null) {
            return k44Var;
        }
        kp.q("Velocity Tracker not initialized.");
        return null;
    }

    public final void r1(long j, xs3 xs3Var) {
        this.N = qc3.f(this.N, j);
        gm6.a(q1(), xs3Var);
        p1().c(new uy0(j));
    }

    public final void s1(xs3 xs3Var, xs3 xs3Var2, long j) {
        if (this.U == null) {
            this.U = new k44((byte) 24);
        }
        gm6.a(q1(), xs3Var);
        long e = qc3.e(xs3Var2.e(), j);
        if (((Boolean) this.F.k(gt3.a(xs3Var.j()))).booleanValue()) {
            if (!this.K) {
                if (this.I == null) {
                    this.I = e44.g(Integer.MAX_VALUE, 6, null);
                }
                t1();
            }
            p1().c(new vy0(0, e));
        }
    }

    public final void t1() {
        byte b = 1;
        this.K = true;
        ne0 ne0Var = null;
        if (this.I == null) {
            this.I = e44.g(Integer.MAX_VALUE, 6, null);
        }
        kp0.M(S0(), null, new en0(this, ne0Var, b), 3);
    }

    public final void u1(s00 s00Var, u91 u91Var, u73 u73Var, li3 li3Var, mj3 mj3Var, q84 q84Var, boolean z, boolean z2) {
        boolean z3;
        if (this.G != z) {
            this.g0.o = z;
            this.Y = null;
            this.Z = null;
            b33.M(this);
        }
        if (u91Var == null) {
            u91Var = this.e0;
        }
        x84 x84Var = this.f0;
        boolean z4 = true;
        if (x92.j(x84Var.a, q84Var)) {
            z3 = false;
        } else {
            x84Var.a = q84Var;
            z3 = true;
        }
        x84Var.b = mj3Var;
        li3 li3Var2 = x84Var.d;
        if (li3Var2 != li3Var) {
            x84Var.d = li3Var;
            li3Var2 = li3Var;
            z3 = true;
        }
        if (x84Var.e != z2) {
            x84Var.e = z2;
            z3 = true;
        }
        x84Var.c = u91Var;
        x84Var.f = this.X;
        zd0 zd0Var = this.i0;
        zd0Var.C = li3Var;
        zd0Var.E = z2;
        zd0Var.F = s00Var;
        j1 j1Var = d7.a;
        li3 li3Var3 = li3.o;
        if (li3Var2 != li3Var3) {
            li3Var3 = li3.p;
        }
        this.F = j1Var;
        if (this.G != z) {
            this.G = z;
            if (!z) {
                gi1 gi1Var = this.P;
                if (gi1Var != null) {
                    f1(gi1Var);
                }
                gi1 gi1Var2 = this.O;
                if (gi1Var2 != null) {
                    f1(gi1Var2);
                }
                this.P = null;
                this.O = null;
                h1();
                this.W = null;
            }
            z3 = true;
        }
        if (!x92.j(this.H, u73Var)) {
            h1();
            this.H = u73Var;
        }
        if (this.E != li3Var3) {
            this.E = li3Var3;
        } else {
            z4 = z3;
        }
        if (z4) {
            if (this.L) {
                i1();
                if (this.K) {
                    p1().c(ty0.a);
                }
                this.U = null;
            }
            w62 w62Var = this.W;
            if (w62Var != null) {
                w62Var.f();
            }
        }
    }

    @Override // defpackage.wa4
    public final void w0(hb4 hb4Var) {
        if (this.G && (this.Y == null || this.Z == null)) {
            this.Y = new y(this, (byte) 1);
            this.Z = new i1(this, null);
        }
        y yVar = this.Y;
        if (yVar != null) {
            ad2[] ad2VarArr = eb4.a;
            hb4Var.b(sa4.d, new r1(null, yVar));
        }
        i1 i1Var = this.Z;
        if (i1Var != null) {
            ad2[] ad2VarArr2 = eb4.a;
            hb4Var.b(sa4.e, i1Var);
        }
    }

    @Override // defpackage.bt3
    public final void x0() {
        if (this.L) {
            i1();
            if (this.K) {
                p1().c(ty0.a);
            }
            this.U = null;
        }
        this.L = false;
    }
}
