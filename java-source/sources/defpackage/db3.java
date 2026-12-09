package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class db3 {
    public static final d83 a;

    static {
        d83 d83Var = gc3.a;
        a = new d83();
    }

    public static final void a(f53 f53Var, int i, int i2) {
        if (!(f53Var instanceof gr0)) {
            b(f53Var, i & f53Var.q, i2);
            return;
        }
        gr0 gr0Var = (gr0) f53Var;
        int i3 = gr0Var.C;
        b(f53Var, i3 & i, i2);
        int i4 = (~i3) & i;
        for (f53 f53Var2 = gr0Var.D; f53Var2 != null; f53Var2 = f53Var2.t) {
            a(f53Var2, i4, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(f53 f53Var, int i, int i2) {
        if (i2 != 0 || f53Var.T0()) {
            if ((i & 2) != 0 && (f53Var instanceof xk2)) {
                x92.E((xk2) f53Var);
                if (i2 == 2) {
                    x92.U(f53Var, 2).x1();
                }
            }
            if ((i & 128) != 0 && i2 != 2) {
                x92.X(f53Var).E();
            }
            if ((4194304 & i) != 0 && i2 != 2) {
                x92.X(f53Var).V(false);
            }
            if ((i & 256) != 0 && (f53Var instanceof ss1)) {
                if (i2 == 1) {
                    gl2 X = x92.X(f53Var);
                    X.b0(X.d0 + 1);
                } else if (i2 == 2) {
                    x92.X(f53Var).b0(r0.d0 - 1);
                }
                if (i2 != 2) {
                    gl2 X2 = x92.X(f53Var);
                    if (X2.d0 != 0 && !X2.p() && !X2.q() && !X2.c0) {
                        n6 n6Var = (n6) jl2.a(X2);
                        f44 f44Var = (f44) n6Var.h0.e;
                        if (X2.d0 > 0) {
                            ((z83) f44Var.p).b(X2);
                            X2.c0 = true;
                        }
                        n6Var.H(null);
                    }
                }
            }
            if ((i & 4) != 0 && (f53Var instanceof g01)) {
                o35.P((g01) f53Var);
            }
            if ((i & 8) != 0 && (f53Var instanceof wa4)) {
                x92.X(f53Var).F = true;
            }
            if ((i & 64) != 0 && (f53Var instanceof vm3)) {
                kl2 kl2Var = x92.X((vm3) f53Var).U;
                kl2Var.p.E = true;
                a13 a13Var = kl2Var.q;
                if (a13Var != null) {
                    a13Var.K = true;
                }
            }
            if ((i & 2048) != 0 && (f53Var instanceof pc1)) {
                pc1 pc1Var = (pc1) f53Var;
                q30.g();
                pc1Var.g0(q30.a);
                if (q30.f()) {
                    f53 f53Var2 = (f53) pc1Var;
                    if (!f53Var2.o.B) {
                        h72.b("visitChildren called on an unattached node");
                    }
                    z83 z83Var = new z83(new f53[16]);
                    f53 f53Var3 = f53Var2.o;
                    f53 f53Var4 = f53Var3.t;
                    if (f53Var4 == null) {
                        x92.h(z83Var, f53Var3);
                    } else {
                        z83Var.b(f53Var4);
                    }
                    while (true) {
                        int i3 = z83Var.q;
                        if (i3 == 0) {
                            break;
                        }
                        f53 f53Var5 = (f53) z83Var.k(i3 - 1);
                        if ((f53Var5.r & 1024) == 0) {
                            x92.h(z83Var, f53Var5);
                        } else {
                            while (true) {
                                if (f53Var5 == null) {
                                    break;
                                }
                                if ((f53Var5.q & 1024) != 0) {
                                    z83 z83Var2 = null;
                                    while (f53Var5 != null) {
                                        if (f53Var5 instanceof zc1) {
                                            zx6.a((zc1) f53Var5);
                                        } else if ((f53Var5.q & 1024) != 0 && (f53Var5 instanceof gr0)) {
                                            int i4 = 0;
                                            for (f53 f53Var6 = ((gr0) f53Var5).D; f53Var6 != null; f53Var6 = f53Var6.t) {
                                                if ((f53Var6.q & 1024) != 0) {
                                                    i4++;
                                                    if (i4 == 1) {
                                                        f53Var5 = f53Var6;
                                                    } else {
                                                        if (z83Var2 == null) {
                                                            z83Var2 = new z83(new f53[16]);
                                                        }
                                                        if (f53Var5 != null) {
                                                            z83Var2.b(f53Var5);
                                                            f53Var5 = null;
                                                        }
                                                        z83Var2.b(f53Var6);
                                                    }
                                                }
                                            }
                                            if (i4 == 1) {
                                            }
                                        }
                                        f53Var5 = x92.O(z83Var2);
                                    }
                                } else {
                                    f53Var5 = f53Var5.t;
                                }
                            }
                        }
                    }
                }
            }
            if ((i & 4096) != 0 && (f53Var instanceof bc1)) {
                bc1 bc1Var = (bc1) f53Var;
                ic1 ic1Var = ((mc1) ((n6) x92.Y(bc1Var)).getFocusOwner()).d;
                if (ic1Var.d.a(bc1Var)) {
                    ic1Var.a();
                }
            }
            if ((i & 2097152) != 0 && (f53Var instanceof x62) && i2 == 2) {
                ((x62) f53Var).I();
            }
        }
    }

    public static final void c(f53 f53Var) {
        if (!f53Var.B) {
            h72.b("autoInvalidateUpdatedNode called on unattached node");
        }
        a(f53Var, -1, 0);
    }

    public static final int d(e53 e53Var) {
        int i = e53Var instanceof uk2 ? 3 : 1;
        if (e53Var instanceof f01) {
            i |= 4;
        }
        if (e53Var instanceof ua4) {
            i |= 8;
        }
        if (e53Var instanceof at3) {
            i |= 16;
        }
        if (e53Var instanceof j53) {
            i |= 32;
        }
        if (e53Var instanceof um3) {
            i |= 64;
        }
        return e53Var instanceof h00 ? 524288 | i : i;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int e(defpackage.f53 r4) {
        /*
            int r0 = r4.q
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.Class r0 = r4.getClass()
            d83 r1 = defpackage.db3.a
            int r2 = r1.d(r0)
            if (r2 < 0) goto L16
            int[] r4 = r1.c
            r4 = r4[r2]
            return r4
        L16:
            boolean r2 = r4 instanceof defpackage.xk2
            if (r2 == 0) goto L1c
            r2 = 3
            goto L1d
        L1c:
            r2 = 1
        L1d:
            boolean r3 = r4 instanceof defpackage.g01
            if (r3 == 0) goto L23
            r2 = r2 | 4
        L23:
            boolean r3 = r4 instanceof defpackage.wa4
            if (r3 == 0) goto L29
            r2 = r2 | 8
        L29:
            boolean r3 = r4 instanceof defpackage.bt3
            if (r3 == 0) goto L2f
            r2 = r2 | 16
        L2f:
            boolean r3 = r4 instanceof defpackage.i53
            if (r3 == 0) goto L35
            r2 = r2 | 32
        L35:
            boolean r3 = r4 instanceof defpackage.vm3
            if (r3 == 0) goto L3b
            r2 = r2 | 64
        L3b:
            boolean r3 = r4 instanceof defpackage.pd3
            if (r3 == 0) goto L43
            r3 = 4194304(0x400000, float:5.877472E-39)
        L41:
            r2 = r2 | r3
            goto L51
        L43:
            boolean r3 = r4 instanceof defpackage.mk2
            if (r3 == 0) goto L4b
            r3 = 4194432(0x400080, float:5.877651E-39)
            goto L41
        L4b:
            boolean r3 = r4 instanceof defpackage.n33
            if (r3 == 0) goto L51
            r2 = r2 | 128(0x80, float:1.794E-43)
        L51:
            boolean r3 = r4 instanceof defpackage.ss1
            if (r3 == 0) goto L57
            r2 = r2 | 256(0x100, float:3.59E-43)
        L57:
            boolean r3 = r4 instanceof defpackage.zc1
            if (r3 == 0) goto L5d
            r2 = r2 | 1024(0x400, float:1.435E-42)
        L5d:
            boolean r3 = r4 instanceof defpackage.pc1
            if (r3 == 0) goto L63
            r2 = r2 | 2048(0x800, float:2.87E-42)
        L63:
            boolean r3 = r4 instanceof defpackage.bc1
            if (r3 == 0) goto L69
            r2 = r2 | 4096(0x1000, float:5.74E-42)
        L69:
            boolean r3 = r4 instanceof defpackage.jd2
            if (r3 == 0) goto L6f
            r2 = r2 | 8192(0x2000, float:1.14794E-41)
        L6f:
            boolean r3 = r4 instanceof defpackage.g6
            if (r3 == 0) goto L75
            r2 = r2 | 16384(0x4000, float:2.2959E-41)
        L75:
            boolean r3 = r4 instanceof defpackage.lc0
            if (r3 == 0) goto L7d
            r3 = 32768(0x8000, float:4.5918E-41)
            r2 = r2 | r3
        L7d:
            boolean r3 = r4 instanceof defpackage.l25
            if (r3 == 0) goto L84
            r3 = 262144(0x40000, float:3.67342E-40)
            r2 = r2 | r3
        L84:
            boolean r3 = r4 instanceof defpackage.h00
            if (r3 == 0) goto L8b
            r3 = 524288(0x80000, float:7.34684E-40)
            r2 = r2 | r3
        L8b:
            boolean r3 = r4 instanceof defpackage.a55
            if (r3 == 0) goto L92
            r3 = 1048576(0x100000, float:1.469368E-39)
            r2 = r2 | r3
        L92:
            boolean r3 = r4 instanceof defpackage.x62
            if (r3 == 0) goto L99
            r3 = 2097152(0x200000, float:2.938736E-39)
            r2 = r2 | r3
        L99:
            boolean r4 = r4 instanceof defpackage.hn2
            if (r4 == 0) goto La0
            r4 = 8388608(0x800000, float:1.17549435E-38)
            r2 = r2 | r4
        La0:
            r1.h(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db3.e(f53):int");
    }

    public static final int f(f53 f53Var) {
        if (!(f53Var instanceof gr0)) {
            return e(f53Var);
        }
        gr0 gr0Var = (gr0) f53Var;
        int i = gr0Var.C;
        for (f53 f53Var2 = gr0Var.D; f53Var2 != null; f53Var2 = f53Var2.t) {
            i |= f(f53Var2);
        }
        return i;
    }

    public static final boolean g(int i) {
        return ((i & 128) != 0) | ((i & 4194304) != 0);
    }
}
