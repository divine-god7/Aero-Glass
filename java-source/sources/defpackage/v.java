package defpackage;

import android.view.KeyEvent;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class v extends gr0 implements bt3, jd2, wa4, lc0, nc3, x62, bi1 {
    public u73 E;
    public boolean F;
    public String G;
    public t34 H;
    public boolean I;
    public zf1 J;
    public final fd1 K;
    public n62 L;
    public gi1 M;
    public String N = "idle";
    public fr0 O;
    public dv3 P;
    public s22 Q;
    public final y73 R;
    public long S;
    public dv3 T;
    public u73 U;
    public boolean V;
    public zm4 W;

    public v(u73 u73Var, boolean z, boolean z2, String str, t34 t34Var, zf1 zf1Var) {
        this.E = u73Var;
        this.F = z;
        this.G = str;
        this.H = t34Var;
        this.I = z2;
        this.J = zf1Var;
        this.K = new fd1(u73Var, 0, new o(1, this, v.class, "onFocusChange", "onFocusChange(Z)V", 0, (byte) 0));
        int i = d03.a;
        this.R = new y73(6);
        this.S = 0L;
        u73 u73Var2 = this.E;
        this.U = u73Var2;
        this.V = u73Var2 == null;
    }

    @Override // defpackage.wa4
    public final boolean A0() {
        return true;
    }

    @Override // defpackage.bi1
    public final String K0() {
        return this.N;
    }

    public void S(qs3 qs3Var, rs3 rs3Var, long j) {
        long j2 = (((j << 32) >> 33) & 4294967295L) | ((j >> 33) << 32);
        this.S = (Float.floatToRawIntBits((int) (j2 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j2 >> 32)) << 32);
        o1();
        if (this.I) {
            if (this.M == null) {
                gi1 a = ty6.a(this);
                e1(a);
                this.M = a;
            }
            if (rs3Var == rs3.p) {
                int i = qs3Var.f;
                ne0 ne0Var = null;
                if (i == 4) {
                    kp0.M(S0(), null, new u(this, ne0Var, (byte) 0), 3);
                } else if (i == 5) {
                    kp0.M(S0(), null, new u(this, ne0Var, (byte) 1), 3);
                }
            }
        }
    }

    @Override // defpackage.f53
    public final boolean T0() {
        return false;
    }

    @Override // defpackage.nc3
    public final void U() {
        if (this.F) {
            d7.E(this, new l(this, (byte) 0));
        }
    }

    @Override // defpackage.f53
    public final void W0() {
        U();
        if (!this.V) {
            o1();
        }
        if (this.I) {
            e1(this.K);
        }
    }

    @Override // defpackage.f53
    public final void X0() {
        i1();
        if (this.U == null) {
            this.E = null;
        }
        fr0 fr0Var = this.O;
        if (fr0Var != null) {
            f1(fr0Var);
        }
        this.O = null;
        gi1 gi1Var = this.M;
        if (gi1Var != null) {
            f1(gi1Var);
        }
        this.M = null;
    }

    public final void i1() {
        u73 u73Var = this.E;
        y73 y73Var = this.R;
        if (u73Var != null) {
            dv3 dv3Var = this.P;
            if (dv3Var != null) {
                u73Var.b(new cv3(dv3Var));
            }
            dv3 dv3Var2 = this.T;
            if (dv3Var2 != null) {
                u73Var.b(new cv3(dv3Var2));
            }
            s22 s22Var = this.Q;
            if (s22Var != null) {
                u73Var.b(new t22(s22Var));
            }
            Object[] objArr = y73Var.c;
            long[] jArr = y73Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                u73Var.b(new cv3((dv3) objArr[(i << 3) + i3]));
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        }
                    }
                    if (i == length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        this.P = null;
        this.T = null;
        this.Q = null;
        y73Var.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007f A[RETURN] */
    @Override // defpackage.jd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean j0(android.view.KeyEvent r12) {
        /*
            r11 = this;
            r11.o1()
            long r0 = defpackage.u17.a(r12)
            boolean r2 = r11.I
            r3 = 3
            r4 = 0
            y73 r5 = r11.R
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L4e
            int r2 = defpackage.u17.b(r12)
            r8 = 2
            boolean r2 = defpackage.t17.a(r2, r8)
            if (r2 == 0) goto L4e
            boolean r2 = defpackage.e44.I(r12)
            if (r2 == 0) goto L4e
            boolean r2 = r5.b(r0)
            if (r2 != 0) goto L44
            dv3 r2 = new dv3
            long r9 = r11.S
            r2.<init>(r7, r9)
            r5.g(r0, r2)
            u73 r0 = r11.E
            if (r0 == 0) goto L42
            ai0 r0 = r11.S0()
            t r1 = new t
            r1.<init>(r11, r2, r4, r8)
            defpackage.kp0.M(r0, r4, r1, r3)
        L42:
            r0 = r6
            goto L45
        L44:
            r0 = r7
        L45:
            boolean r11 = r11.q1(r12)
            if (r11 != 0) goto L7f
            if (r0 == 0) goto L80
            goto L7f
        L4e:
            boolean r2 = r11.I
            if (r2 == 0) goto L80
            int r2 = defpackage.u17.b(r12)
            boolean r2 = defpackage.t17.a(r2, r6)
            if (r2 == 0) goto L80
            boolean r2 = defpackage.e44.I(r12)
            if (r2 == 0) goto L80
            java.lang.Object r0 = r5.f(r0)
            dv3 r0 = (defpackage.dv3) r0
            if (r0 == 0) goto L7d
            u73 r1 = r11.E
            if (r1 == 0) goto L7a
            ai0 r1 = r11.S0()
            t r2 = new t
            r2.<init>(r11, r0, r4, r3)
            defpackage.kp0.M(r1, r4, r2, r3)
        L7a:
            r11.r1(r12)
        L7d:
            if (r0 == 0) goto L80
        L7f:
            return r6
        L80:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v.j0(android.view.KeyEvent):boolean");
    }

    public final long j1(long j) {
        long t0 = x92.X(this).M.t0(((x75) x92.s(this, qc0.t)).h());
        float max = Math.max(0.0f, Float.intBitsToFloat((int) (t0 >> 32)) - ((int) (j >> 32))) / 2.0f;
        float max2 = Math.max(0.0f, Float.intBitsToFloat((int) (t0 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f;
        return (Float.floatToRawIntBits(max2) & 4294967295L) | (Float.floatToRawIntBits(max) << 32);
    }

    public final void k1(boolean z) {
        u73 u73Var = this.E;
        if (u73Var != null) {
            zm4 zm4Var = this.W;
            ne0 ne0Var = null;
            if (zm4Var == null || !zm4Var.b()) {
                dv3 dv3Var = z ? this.T : this.P;
                if (dv3Var != null) {
                    cv3 cv3Var = new cv3(dv3Var);
                    yb2 yb2Var = (yb2) ((me0) S0()).o.q(c53.x);
                    kp0.M(S0(), null, new p((Object) u73Var, (Object) cv3Var, (Object) (yb2Var != null ? yb2Var.w(new m(u73Var, cv3Var, (byte) 0)) : null), ne0Var, (byte) 0), 3);
                }
            } else {
                zm4 zm4Var2 = this.W;
                if (zm4Var2 != null) {
                    zm4Var2.e(null);
                }
            }
            if (z) {
                this.T = null;
            } else {
                this.P = null;
            }
        }
    }

    @Override // defpackage.jd2
    public final boolean l(KeyEvent keyEvent) {
        return false;
    }

    public final void l1(boolean z, long j) {
        u73 u73Var = this.E;
        if (u73Var != null) {
            zm4 zm4Var = this.W;
            if (zm4Var == null || !zm4Var.b()) {
                dv3 dv3Var = z ? this.T : this.P;
                if (dv3Var != null) {
                    kp0.M(S0(), null, new r(dv3Var, u73Var, null), 3);
                }
            } else {
                zm4Var.e(null);
                kp0.M(S0(), null, new q(zm4Var, j, u73Var, null), 3);
            }
            if (z) {
                this.T = null;
            } else {
                this.P = null;
            }
        }
    }

    public final void m1(p62 p62Var) {
        u73 u73Var = this.E;
        if (u73Var != null) {
            dv3 dv3Var = new dv3(0, p62Var.b());
            ez3 ez3Var = new ez3();
            byte b = 1;
            ty6.b(this, new t5(ez3Var, b));
            ne0 ne0Var = null;
            if (ez3Var.o != null || w60.a(this)) {
                this.W = kp0.M(S0(), null, new s(u73Var, dv3Var, this, ne0Var, (byte) 0), 3);
            } else {
                this.T = dv3Var;
                kp0.M(S0(), null, new r(u73Var, dv3Var, ne0Var, b), 3);
            }
        }
    }

    public final void n1(xs3 xs3Var) {
        u73 u73Var = this.E;
        if (u73Var != null) {
            dv3 dv3Var = new dv3(0, xs3Var.e());
            ez3 ez3Var = new ez3();
            ty6.b(this, new t5(ez3Var, (byte) 1));
            ne0 ne0Var = null;
            if (ez3Var.o != null || w60.a(this)) {
                this.W = kp0.M(S0(), null, new s(u73Var, dv3Var, this, ne0Var, (byte) 1), 3);
            } else {
                this.P = dv3Var;
                kp0.M(S0(), null, new r(u73Var, dv3Var, ne0Var, (byte) 2), 3);
            }
        }
    }

    public final void o1() {
        if (this.O != null) {
            return;
        }
        n62 n62Var = this.F ? this.L : null;
        if (n62Var != null) {
            u73 u73Var = this.E;
            if (u73Var == null) {
                u73Var = new u73();
                this.E = u73Var;
            }
            this.K.j1(u73Var);
            u73 u73Var2 = this.E;
            u73Var2.getClass();
            fr0 a = n62Var.a(u73Var2);
            e1(a);
            this.O = a;
        }
    }

    public boolean q1(KeyEvent keyEvent) {
        return false;
    }

    public void r1(KeyEvent keyEvent) {
        s1();
    }

    public final void s1() {
        fk4 fk4Var = (fk4) x92.s(this, qc0.v);
        if (fk4Var != null) {
            fk4Var.a();
        }
        this.J.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t1(defpackage.u73 r5, boolean r6, boolean r7, java.lang.String r8, defpackage.t34 r9, defpackage.zf1 r10) {
        /*
            r4 = this;
            u73 r0 = r4.U
            boolean r0 = defpackage.x92.j(r0, r5)
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L13
            r4.i1()
            r4.U = r5
            r4.E = r5
            r5 = r1
            goto L14
        L13:
            r5 = r2
        L14:
            boolean r0 = r4.F
            if (r0 == r6) goto L20
            r4.F = r6
            if (r6 == 0) goto L1f
            r4.U()
        L1f:
            r5 = r1
        L20:
            boolean r6 = r4.I
            r0 = 0
            fd1 r3 = r4.K
            if (r6 == r7) goto L47
            if (r7 == 0) goto L2d
            r4.e1(r3)
            goto L33
        L2d:
            r4.f1(r3)
            r4.i1()
        L33:
            defpackage.b33.M(r4)
            if (r7 != 0) goto L45
            gi1 r6 = r4.M
            if (r6 == 0) goto L3f
            r4.f1(r6)
        L3f:
            r4.M = r0
            java.lang.String r6 = "idle"
            r4.N = r6
        L45:
            r4.I = r7
        L47:
            java.lang.String r6 = r4.G
            boolean r6 = defpackage.x92.j(r6, r8)
            if (r6 != 0) goto L54
            r4.G = r8
            defpackage.b33.M(r4)
        L54:
            t34 r6 = r4.H
            boolean r6 = defpackage.x92.j(r6, r9)
            if (r6 != 0) goto L61
            r4.H = r9
            defpackage.b33.M(r4)
        L61:
            r4.J = r10
            boolean r6 = r4.V
            u73 r7 = r4.U
            if (r7 != 0) goto L6b
            r8 = r1
            goto L6c
        L6b:
            r8 = r2
        L6c:
            if (r6 == r8) goto L7b
            if (r7 != 0) goto L71
            r2 = r1
        L71:
            r4.V = r2
            if (r2 != 0) goto L7a
            fr0 r6 = r4.O
            if (r6 != 0) goto L7a
            goto L7d
        L7a:
            r6 = r2
        L7b:
            r1 = r5
            r2 = r6
        L7d:
            if (r1 == 0) goto L8f
            fr0 r5 = r4.O
            if (r5 != 0) goto L85
            if (r2 != 0) goto L8f
        L85:
            if (r5 == 0) goto L8a
            r4.f1(r5)
        L8a:
            r4.O = r0
            r4.o1()
        L8f:
            u73 r4 = r4.E
            r3.j1(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v.t1(u73, boolean, boolean, java.lang.String, t34, zf1):void");
    }

    @Override // defpackage.wa4
    public final void w0(hb4 hb4Var) {
        t34 t34Var = this.H;
        if (t34Var != null) {
            eb4.j(hb4Var, t34Var.a);
        }
        eb4.c(hb4Var, this.G, new l(this, (byte) 1));
        if (this.I) {
            this.K.w0(hb4Var);
        } else {
            hb4Var.b(db4.j, t45.a);
        }
        h1(hb4Var);
    }

    public void p1() {
    }

    public void h1(hb4 hb4Var) {
    }
}
