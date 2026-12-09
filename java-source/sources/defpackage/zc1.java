package defpackage;

import android.os.Trace;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class zc1 extends f53 implements lc0, nc3, i53, a55, fr0 {
    public final boolean C;
    public final pg1 D;
    public boolean E;
    public boolean F;
    public final int G;
    public v54 H;

    public zc1(int i, pg1 pg1Var, int i2) {
        i = (i2 & 1) != 0 ? 1 : i;
        boolean z = (i2 & 2) == 0;
        pg1Var = (i2 & 4) != 0 ? null : pg1Var;
        this.C = z;
        this.D = pg1Var;
        this.G = i;
    }

    @Override // defpackage.f53
    public final boolean T0() {
        return false;
    }

    @Override // defpackage.nc3
    public final void U() {
        k1();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005d  */
    @Override // defpackage.f53
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X0() {
        /*
            r4 = this;
            uc1 r0 = r4.j1()
            int r0 = r0.ordinal()
            r1 = 1
            if (r0 == 0) goto L39
            if (r0 == r1) goto L18
            r2 = 2
            if (r0 == r2) goto L39
            r1 = 3
            if (r0 != r1) goto L14
            goto L59
        L14:
            defpackage.kp.r()
            return
        L18:
            wj3 r0 = defpackage.x92.Y(r4)
            n6 r0 = (defpackage.n6) r0
            kc1 r0 = r0.getFocusOwner()
            zc1 r2 = defpackage.dy6.b(r4)
            if (r2 == 0) goto L59
            boolean r2 = r2.C
            if (r2 != r1) goto L59
            mc1 r0 = (defpackage.mc1) r0
            n6 r1 = r0.a
            r1.F()
            ic1 r0 = r0.d
            r0.a()
            goto L59
        L39:
            wj3 r0 = defpackage.x92.Y(r4)
            n6 r0 = (defpackage.n6) r0
            kc1 r0 = r0.getFocusOwner()
            mc1 r0 = (defpackage.mc1) r0
            r2 = 8
            r3 = 0
            r0.b(r2, r1, r3)
            boolean r1 = r4.C
            if (r1 == 0) goto L54
            n6 r1 = r0.a
            r1.F()
        L54:
            ic1 r0 = r0.d
            r0.a()
        L59:
            v54 r0 = r4.H
            if (r0 == 0) goto L62
            sk r0 = (defpackage.sk) r0
            r0.F()
        L62:
            r0 = 0
            r4.H = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zc1.X0():void");
    }

    @Override // defpackage.f53
    public final void Y0() {
        if (j1().a()) {
            ((mc1) ((n6) x92.Y(this)).getFocusOwner()).b(8, true, true);
        }
    }

    public final boolean e1(int i) {
        int ordinal = by6.c(this, i).ordinal();
        if (ordinal == 0) {
            return by6.d(this);
        }
        if (ordinal == 1) {
            return false;
        }
        if (ordinal == 2) {
            return true;
        }
        if (ordinal == 3) {
            return false;
        }
        kp.r();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [f53] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [f53] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [z83] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [z83] */
    public final void f1(uc1 uc1Var, uc1 uc1Var2) {
        wa3 wa3Var;
        pg1 pg1Var;
        mc1 mc1Var = (mc1) ((n6) x92.Y(this)).getFocusOwner();
        zc1 f = mc1Var.f();
        if (!uc1Var.equals(uc1Var2) && (pg1Var = this.D) != null) {
            pg1Var.f(uc1Var, uc1Var2);
        }
        f53 f53Var = this.o;
        if (!f53Var.B) {
            h72.b("visitAncestors called on an unattached node");
        }
        f53 f53Var2 = this.o;
        gl2 X = x92.X(this);
        while (X != null) {
            if ((X.T.f.r & 5120) != 0) {
                while (f53Var2 != null) {
                    int i = f53Var2.q;
                    if ((i & 5120) != 0) {
                        if (f53Var2 != f53Var && (i & 1024) != 0) {
                            return;
                        }
                        if ((i & 4096) != 0) {
                            gr0 gr0Var = f53Var2;
                            ?? r5 = 0;
                            while (gr0Var != 0) {
                                if (gr0Var instanceof bc1) {
                                    bc1 bc1Var = (bc1) gr0Var;
                                    if (f == mc1Var.f()) {
                                        bc1Var.l0(uc1Var2);
                                    }
                                } else if ((gr0Var.q & 4096) != 0 && (gr0Var instanceof gr0)) {
                                    f53 f53Var3 = gr0Var.D;
                                    int i2 = 0;
                                    gr0Var = gr0Var;
                                    r5 = r5;
                                    while (f53Var3 != null) {
                                        if ((f53Var3.q & 4096) != 0) {
                                            i2++;
                                            r5 = r5;
                                            if (i2 == 1) {
                                                gr0Var = f53Var3;
                                            } else {
                                                if (r5 == 0) {
                                                    r5 = new z83(new f53[16]);
                                                }
                                                if (gr0Var != 0) {
                                                    r5.b(gr0Var);
                                                    gr0Var = 0;
                                                }
                                                r5.b(f53Var3);
                                            }
                                        }
                                        f53Var3 = f53Var3.t;
                                        gr0Var = gr0Var;
                                        r5 = r5;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                gr0Var = x92.O(r5);
                            }
                        }
                    }
                    f53Var2 = f53Var2.s;
                }
            }
            X = X.u();
            f53Var2 = (X == null || (wa3Var = X.T) == null) ? null : wa3Var.e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [f53] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [f53] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [z83] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [z83] */
    public final oc1 g1() {
        boolean z;
        wa3 wa3Var;
        oc1 oc1Var = new oc1();
        int i = this.G;
        if (i == 1) {
            z = true;
        } else if (i == 0) {
            z = !(((s72) ((u72) ((t72) x92.s(this, qc0.m))).a.getValue()).a == 1);
        } else {
            if (i != 2) {
                kp.w("Unknown Focusability");
                return null;
            }
            z = false;
        }
        oc1Var.c(z);
        f53 f53Var = this.o;
        if (!f53Var.B) {
            h72.b("visitAncestors called on an unattached node");
        }
        f53 f53Var2 = this.o;
        gl2 X = x92.X(this);
        loop0: while (X != null) {
            if ((X.T.f.r & 3072) != 0) {
                while (f53Var2 != null) {
                    int i2 = f53Var2.q;
                    if ((i2 & 3072) != 0) {
                        if (f53Var2 != f53Var && (i2 & 1024) != 0) {
                            break loop0;
                        }
                        if ((i2 & 2048) != 0) {
                            ?? r7 = 0;
                            gr0 gr0Var = f53Var2;
                            while (gr0Var != 0) {
                                if (gr0Var instanceof pc1) {
                                    ((pc1) gr0Var).g0(oc1Var);
                                } else if ((gr0Var.q & 2048) != 0 && (gr0Var instanceof gr0)) {
                                    f53 f53Var3 = gr0Var.D;
                                    int i3 = 0;
                                    gr0Var = gr0Var;
                                    r7 = r7;
                                    while (f53Var3 != null) {
                                        if ((f53Var3.q & 2048) != 0) {
                                            i3++;
                                            r7 = r7;
                                            if (i3 == 1) {
                                                gr0Var = f53Var3;
                                            } else {
                                                if (r7 == 0) {
                                                    r7 = new z83(new f53[16]);
                                                }
                                                if (gr0Var != 0) {
                                                    r7.b(gr0Var);
                                                    gr0Var = 0;
                                                }
                                                r7.b(f53Var3);
                                            }
                                        }
                                        f53Var3 = f53Var3.t;
                                        gr0Var = gr0Var;
                                        r7 = r7;
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                gr0Var = x92.O(r7);
                            }
                        }
                    }
                    f53Var2 = f53Var2.s;
                }
            }
            X = X.u();
            f53Var2 = (X == null || (wa3Var = X.T) == null) ? null : wa3Var.e;
        }
        return oc1Var;
    }

    public final vy3 h1(ok2 ok2Var) {
        vy3 f = g1().f();
        return f != y57.t ? ok2Var == null ? f : f.k(ok2Var.K(x92.W(this), 0L)) : ok2Var != null ? ok2Var.N(x92.W(this), false) : o35.i(0L, x92.j0(x92.W(this).q));
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x009b, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.hn2 i1() {
        /*
            r6 = this;
            f53 r0 = r6.o
            boolean r0 = r0.B
            if (r0 != 0) goto Lb
            java.lang.String r0 = "visitAncestors called on an unattached node"
            defpackage.h72.b(r0)
        Lb:
            f53 r0 = r6.o
            f53 r0 = r0.s
            gl2 r6 = defpackage.x92.X(r6)
        L13:
            r1 = 0
            if (r6 == 0) goto L9b
            wa3 r2 = r6.T
            f53 r2 = r2.f
            int r2 = r2.r
            r3 = 8388640(0x800020, float:1.1754988E-38)
            r2 = r2 & r3
            if (r2 == 0) goto L8a
        L22:
            if (r0 == 0) goto L8a
            int r2 = r0.q
            r4 = r2 & r3
            if (r4 == 0) goto L87
            r4 = 8388608(0x800000, float:1.17549435E-38)
            r4 = r4 & r2
            if (r4 == 0) goto L4d
            boolean r6 = r0 instanceof defpackage.hn2
            if (r6 == 0) goto L34
            goto L48
        L34:
            boolean r6 = r0 instanceof defpackage.gr0
            if (r6 == 0) goto L47
            gr0 r0 = (defpackage.gr0) r0
            f53 r6 = r0.D
            r0 = r1
        L3d:
            if (r6 == 0) goto L48
            boolean r2 = r6 instanceof defpackage.hn2
            if (r2 == 0) goto L44
            r0 = r6
        L44:
            f53 r6 = r6.t
            goto L3d
        L47:
            r0 = r1
        L48:
            hn2 r0 = (defpackage.hn2) r0
            if (r0 == 0) goto L9b
            return r0
        L4d:
            r2 = r2 & 32
            if (r2 == 0) goto L87
            boolean r2 = r0 instanceof defpackage.i53
            if (r2 == 0) goto L57
            r4 = r0
            goto L6c
        L57:
            boolean r2 = r0 instanceof defpackage.gr0
            if (r2 == 0) goto L6b
            r2 = r0
            gr0 r2 = (defpackage.gr0) r2
            f53 r2 = r2.D
            r4 = r1
        L61:
            if (r2 == 0) goto L6c
            boolean r5 = r2 instanceof defpackage.i53
            if (r5 == 0) goto L68
            r4 = r2
        L68:
            f53 r2 = r2.t
            goto L61
        L6b:
            r4 = r1
        L6c:
            i53 r4 = (defpackage.i53) r4
            if (r4 == 0) goto L87
            q57 r2 = r4.j()
            xw3 r5 = defpackage.ft2.a
            boolean r2 = r2.a(r5)
            if (r2 == 0) goto L87
            q57 r6 = r4.j()
            java.lang.Object r6 = r6.b()
            hn2 r6 = (defpackage.hn2) r6
            return r6
        L87:
            f53 r0 = r0.s
            goto L22
        L8a:
            gl2 r6 = r6.u()
            if (r6 == 0) goto L98
            wa3 r0 = r6.T
            if (r0 == 0) goto L98
            tr4 r0 = r0.e
            goto L13
        L98:
            r0 = r1
            goto L13
        L9b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zc1.i1():hn2");
    }

    public final uc1 j1() {
        wa3 wa3Var;
        boolean z = this.B;
        uc1 uc1Var = uc1.q;
        if (!z) {
            return uc1Var;
        }
        zc1 f = ((mc1) ((n6) x92.Y(this)).getFocusOwner()).f();
        if (f == null) {
            return uc1Var;
        }
        if (this == f) {
            return uc1.o;
        }
        if (f.B) {
            if (!f.o.B) {
                h72.b("visitAncestors called on an unattached node");
            }
            f53 f53Var = f.o.s;
            gl2 X = x92.X(f);
            while (X != null) {
                if ((X.T.f.r & 1024) != 0) {
                    while (f53Var != null) {
                        if ((f53Var.q & 1024) != 0) {
                            f53 f53Var2 = f53Var;
                            z83 z83Var = null;
                            while (f53Var2 != null) {
                                if (f53Var2 instanceof zc1) {
                                    if (this == ((zc1) f53Var2)) {
                                        return uc1.p;
                                    }
                                } else if ((f53Var2.q & 1024) != 0 && (f53Var2 instanceof gr0)) {
                                    int i = 0;
                                    for (f53 f53Var3 = ((gr0) f53Var2).D; f53Var3 != null; f53Var3 = f53Var3.t) {
                                        if ((f53Var3.q & 1024) != 0) {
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
        return uc1Var;
    }

    public final void k1() {
        int ordinal = j1().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                return;
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return;
                }
                kp.r();
                return;
            }
        }
        ez3 ez3Var = new ez3();
        d7.E(this, new v5(ez3Var, this, (byte) 27));
        Object obj = ez3Var.o;
        if (obj == null) {
            x92.g0("focusProperties");
            throw null;
        }
        if (((nc1) obj).b()) {
            return;
        }
        ((mc1) ((n6) x92.Y(this)).getFocusOwner()).b(8, true, true);
    }

    public final boolean l1(int i) {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            return g1().b() ? e1(i) : jl6.e(this, i, new y5(i, (byte) 5));
        } finally {
            Trace.endSection();
        }
    }

    @Override // defpackage.a55
    public final void R0() {
    }

    @Override // defpackage.f53
    public final void W0() {
    }
}
