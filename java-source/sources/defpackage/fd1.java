package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class fd1 extends gr0 implements wa4, ss1, lc0, nc3, l25 {
    public static final o63 K = new o63((byte) 16);
    public u73 E;
    public final bg1 F;
    public fc1 G;
    public zn2 H;
    public cb3 I;
    public final zc1 J;

    public fd1(u73 u73Var, int i, o oVar) {
        this.E = u73Var;
        this.F = oVar;
        zc1 zc1Var = new zc1(i, new ed1(2, this, fd1.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0, (byte) 0), 10);
        e1(zc1Var);
        this.J = zc1Var;
    }

    @Override // defpackage.f53
    public final boolean T0() {
        return false;
    }

    @Override // defpackage.nc3
    public final void U() {
        ez3 ez3Var = new ez3();
        d7.E(this, new v5(ez3Var, this, (byte) 28));
        zn2 zn2Var = (zn2) ez3Var.o;
        if (this.J.j1().a()) {
            zn2 zn2Var2 = this.H;
            if (zn2Var2 != null) {
                zn2Var2.b();
            }
            if (zn2Var != null) {
                zn2Var.a();
            } else {
                zn2Var = null;
            }
            this.H = zn2Var;
        }
    }

    @Override // defpackage.f53
    public final void Y0() {
        zn2 zn2Var = this.H;
        if (zn2Var != null) {
            zn2Var.b();
        }
        this.H = null;
    }

    public final void h1(u73 u73Var, f92 f92Var) {
        if (!this.B) {
            u73Var.b(f92Var);
            return;
        }
        yb2 yb2Var = (yb2) ((me0) S0()).o.q(c53.x);
        kp0.M(S0(), null, new p((Object) u73Var, (Object) f92Var, (Object) (yb2Var != null ? yb2Var.w(new m(u73Var, f92Var, (byte) 25)) : null), (ne0) null, (byte) 8), 3);
    }

    public final void i1() {
        wa3 wa3Var;
        if (this.B) {
            if (!this.o.B) {
                h72.b("visitAncestors called on an unattached node");
            }
            f53 f53Var = this.o.s;
            gl2 X = x92.X(this);
            while (X != null) {
                if ((X.T.f.r & 262144) != 0) {
                    while (f53Var != null) {
                        if ((f53Var.q & 262144) != 0) {
                            f53 f53Var2 = f53Var;
                            z83 z83Var = null;
                            while (f53Var2 != null) {
                                if (f53Var2 instanceof l25) {
                                    if (gd1.C == ((l25) f53Var2).r()) {
                                        return;
                                    }
                                }
                                if ((f53Var2.q & 262144) != 0 && (f53Var2 instanceof gr0)) {
                                    int i = 0;
                                    for (f53 f53Var3 = ((gr0) f53Var2).D; f53Var3 != null; f53Var3 = f53Var3.t) {
                                        if ((f53Var3.q & 262144) != 0) {
                                            i++;
                                            if (i == 1) {
                                                f53Var2 = f53Var3;
                                            } else {
                                                if (z83Var == null) {
                                                    z83Var = new z83(new f53[16]);
                                                }
                                                if (f53Var2 != null) {
                                                    z83Var.b(f53Var2);
                                                    f53Var2 = null;
                                                }
                                                z83Var.b(f53Var3);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                f53Var2 = x92.O(z83Var);
                            }
                        }
                        f53Var = f53Var.s;
                    }
                }
                X = X.u();
                f53Var = (X == null || (wa3Var = X.T) == null) ? null : wa3Var.e;
            }
        }
    }

    public final void j1(u73 u73Var) {
        fc1 fc1Var;
        if (x92.j(this.E, u73Var)) {
            return;
        }
        u73 u73Var2 = this.E;
        if (u73Var2 != null && (fc1Var = this.G) != null) {
            u73Var2.b(new gc1(fc1Var));
        }
        this.G = null;
        this.E = u73Var;
    }

    @Override // defpackage.l25
    public final Object r() {
        return K;
    }

    @Override // defpackage.wa4
    public final void w0(hb4 hb4Var) {
        boolean a = this.J.j1().a();
        ad2[] ad2VarArr = eb4.a;
        gb4 gb4Var = db4.l;
        ad2 ad2Var = eb4.a[4];
        Boolean valueOf = Boolean.valueOf(a);
        gb4Var.getClass();
        hb4Var.b(gb4Var, valueOf);
        hb4Var.b(sa4.w, new r1(null, new i6(0, this, fd1.class, "requestFocus", "requestFocus()Z", 0, (byte) 1)));
    }

    @Override // defpackage.ss1
    public final void x(cb3 cb3Var) {
        this.I = cb3Var;
        if (this.J.j1().a()) {
            if (!cb3Var.k1().B) {
                i1();
                return;
            }
            cb3 cb3Var2 = this.I;
            if (cb3Var2 == null || !cb3Var2.k1().B) {
                return;
            }
            i1();
        }
    }
}
