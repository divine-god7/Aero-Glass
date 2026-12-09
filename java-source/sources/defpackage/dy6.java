package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class dy6 {
    public static final qc1 a(zc1 zc1Var, int i, pk2 pk2Var) {
        qc1 qc1Var;
        oc1 g1 = zc1Var.g1();
        qc1 qc1Var2 = g1.h;
        qc1 qc1Var3 = g1.i;
        if (i == 1) {
            return g1.b;
        }
        if (i == 2) {
            return g1.c;
        }
        if (i == 5) {
            return g1.d;
        }
        if (i == 6) {
            return g1.e;
        }
        if (i == 3) {
            int ordinal = pk2Var.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    g24.c();
                    return null;
                }
                qc1Var2 = qc1Var3;
            }
            qc1Var = qc1Var2 != qc1.b ? qc1Var2 : null;
            return qc1Var == null ? g1.f : qc1Var;
        }
        if (i == 4) {
            int ordinal2 = pk2Var.ordinal();
            if (ordinal2 == 0) {
                qc1Var2 = qc1Var3;
            } else if (ordinal2 != 1) {
                g24.c();
                return null;
            }
            qc1Var = qc1Var2 != qc1.b ? qc1Var2 : null;
            return qc1Var == null ? g1.g : qc1Var;
        }
        if (i != 7 && i != 8) {
            kp.w("invalid FocusDirection");
            return null;
        }
        u30 u30Var = new u30(i);
        mc1 mc1Var = (mc1) ((n6) x92.Y(zc1Var)).getFocusOwner();
        zc1 f = mc1Var.f();
        if (i == 7) {
            g1.j.k(u30Var);
        } else {
            g1.k.k(u30Var);
        }
        return u30Var.b ? qc1.c : f != mc1Var.f() ? qc1.d : qc1.b;
    }

    public static final zc1 b(zc1 zc1Var) {
        zc1 f = ((mc1) ((n6) x92.Y(zc1Var)).getFocusOwner()).f();
        if (f == null || !f.B) {
            return null;
        }
        return f;
    }

    public static final vy3 c(zc1 zc1Var) {
        cb3 cb3Var;
        if (zc1Var.B && (cb3Var = zc1Var.v) != null) {
            ok2 B = w70.B(cb3Var);
            if (!B.e0()) {
                B = null;
            }
            if (B != null) {
                return zc1Var.h1(B);
            }
        }
        return vy3.e;
    }

    public static final Boolean d(zc1 zc1Var, int i, pk2 pk2Var, vy3 vy3Var, rd rdVar) {
        boolean b;
        wa3 wa3Var;
        Object obj = null;
        if (i == 1 || i == 2) {
            if (i == 1) {
                b = xl5.c(zc1Var, rdVar);
            } else {
                if (i != 2) {
                    kp.w("This function should only be used for 1-D focus search");
                    return null;
                }
                b = xl5.b(zc1Var, rdVar);
            }
            return Boolean.valueOf(b);
        }
        int i2 = 3;
        if (i == 3 || i == 4 || i == 5 || i == 6) {
            return jl6.l(i, rdVar, zc1Var, vy3Var);
        }
        if (i == 7) {
            int ordinal = pk2Var.ordinal();
            if (ordinal == 0) {
                i2 = 4;
            } else if (ordinal != 1) {
                g24.c();
                return null;
            }
            zc1 b2 = b(zc1Var);
            if (b2 != null) {
                return jl6.l(i2, rdVar, b2, vy3Var);
            }
            return null;
        }
        if (i != 8) {
            throw new IllegalStateException("Focus search invoked with invalid FocusDirection ".concat(ac1.c(i)).toString());
        }
        zc1 b3 = b(zc1Var);
        boolean z = false;
        if (b3 != null) {
            if (!b3.o.B) {
                h72.b("visitAncestors called on an unattached node");
            }
            f53 f53Var = b3.o.s;
            gl2 X = x92.X(b3);
            loop0: while (true) {
                if (X == null) {
                    break;
                }
                if ((X.T.f.r & 1024) != 0) {
                    while (f53Var != null) {
                        if ((f53Var.q & 1024) != 0) {
                            f53 f53Var2 = f53Var;
                            z83 z83Var = null;
                            while (f53Var2 != null) {
                                if (f53Var2 instanceof zc1) {
                                    zc1 zc1Var2 = (zc1) f53Var2;
                                    if (zc1Var2.g1().a) {
                                        obj = zc1Var2;
                                        break loop0;
                                    }
                                } else if ((f53Var2.q & 1024) != 0 && (f53Var2 instanceof gr0)) {
                                    int i3 = 0;
                                    for (f53 f53Var3 = ((gr0) f53Var2).D; f53Var3 != null; f53Var3 = f53Var3.t) {
                                        if ((f53Var3.q & 1024) != 0) {
                                            i3++;
                                            if (i3 == 1) {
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
                                    if (i3 == 1) {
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
        if (obj != null && obj != zc1Var) {
            z = ((Boolean) rdVar.k(obj)).booleanValue();
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0026, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.zc1 e(defpackage.zc1 r8) {
        /*
            f53 r0 = r8.o
            boolean r0 = r0.B
            r1 = 0
            if (r0 != 0) goto L9
            goto Laa
        L9:
            if (r0 != 0) goto L10
            java.lang.String r0 = "visitChildren called on an unattached node"
            defpackage.h72.b(r0)
        L10:
            z83 r0 = new z83
            r2 = 16
            f53[] r3 = new defpackage.f53[r2]
            r0.<init>(r3)
            f53 r8 = r8.o
            f53 r3 = r8.t
            if (r3 != 0) goto L23
            defpackage.x92.h(r0, r8)
            goto L26
        L23:
            r0.b(r3)
        L26:
            int r8 = r0.q
            if (r8 == 0) goto Laa
            int r8 = r8 + (-1)
            java.lang.Object r8 = r0.k(r8)
            f53 r8 = (defpackage.f53) r8
            int r3 = r8.r
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 != 0) goto L3c
            defpackage.x92.h(r0, r8)
            goto L26
        L3c:
            if (r8 == 0) goto L26
            int r3 = r8.q
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto La7
            r3 = r1
        L45:
            if (r8 == 0) goto L26
            boolean r4 = r8 instanceof defpackage.zc1
            r5 = 1
            if (r4 == 0) goto L6c
            zc1 r8 = (defpackage.zc1) r8
            f53 r4 = r8.o
            boolean r4 = r4.B
            if (r4 == 0) goto La2
            uc1 r4 = r8.j1()
            int r4 = r4.ordinal()
            if (r4 == 0) goto L6b
            if (r4 == r5) goto L6b
            r5 = 2
            if (r4 == r5) goto L6b
            r8 = 3
            if (r4 != r8) goto L67
            goto La2
        L67:
            defpackage.g24.c()
            return r1
        L6b:
            return r8
        L6c:
            int r4 = r8.q
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto La2
            boolean r4 = r8 instanceof defpackage.gr0
            if (r4 == 0) goto La2
            r4 = r8
            gr0 r4 = (defpackage.gr0) r4
            f53 r4 = r4.D
            r6 = 0
        L7c:
            if (r4 == 0) goto L9f
            int r7 = r4.q
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L9c
            int r6 = r6 + 1
            if (r6 != r5) goto L8a
            r8 = r4
            goto L9c
        L8a:
            if (r3 != 0) goto L93
            z83 r3 = new z83
            f53[] r7 = new defpackage.f53[r2]
            r3.<init>(r7)
        L93:
            if (r8 == 0) goto L99
            r3.b(r8)
            r8 = r1
        L99:
            r3.b(r4)
        L9c:
            f53 r4 = r4.t
            goto L7c
        L9f:
            if (r6 != r5) goto La2
            goto L45
        La2:
            f53 r8 = defpackage.x92.O(r3)
            goto L45
        La7:
            f53 r8 = r8.t
            goto L3c
        Laa:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dy6.e(zc1):zc1");
    }

    public static final boolean f(zc1 zc1Var) {
        gl2 gl2Var;
        cb3 cb3Var;
        gl2 gl2Var2;
        cb3 cb3Var2 = zc1Var.v;
        return (cb3Var2 == null || (gl2Var = cb3Var2.I) == null || !gl2Var.J() || (cb3Var = zc1Var.v) == null || (gl2Var2 = cb3Var.I) == null || !gl2Var2.I()) ? false : true;
    }
}
