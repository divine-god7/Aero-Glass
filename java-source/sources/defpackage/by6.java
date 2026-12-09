package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class by6 {
    public static final cl0 a(zc1 zc1Var, int i) {
        int ordinal = zc1Var.j1().ordinal();
        cl0 cl0Var = cl0.o;
        if (ordinal != 0) {
            cl0 cl0Var2 = cl0.p;
            if (ordinal == 1) {
                zc1 e = dy6.e(zc1Var);
                if (e == null) {
                    kp.q("ActiveParent with no focused child");
                    return null;
                }
                cl0 a = a(e, i);
                cl0 cl0Var3 = a != cl0Var ? a : null;
                if (cl0Var3 != null) {
                    return cl0Var3;
                }
                if (zc1Var.E) {
                    return cl0Var;
                }
                zc1Var.E = true;
                try {
                    oc1 g1 = zc1Var.g1();
                    u30 u30Var = new u30(i);
                    mc1 mc1Var = (mc1) ((n6) x92.Y(zc1Var)).getFocusOwner();
                    zc1 f = mc1Var.f();
                    g1.k.k(u30Var);
                    zc1 f2 = mc1Var.f();
                    if (!u30Var.b) {
                        return (f == f2 || f2 == null) ? cl0Var : qc1.d == qc1.c ? cl0Var2 : cl0.q;
                    }
                    qc1 qc1Var = qc1.b;
                    return cl0Var2;
                } finally {
                    zc1Var.E = false;
                }
            }
            if (ordinal == 2) {
                return cl0Var2;
            }
            if (ordinal != 3) {
                g24.c();
                return null;
            }
        }
        return cl0Var;
    }

    public static final cl0 b(zc1 zc1Var, int i) {
        if (!zc1Var.F) {
            zc1Var.F = true;
            try {
                oc1 g1 = zc1Var.g1();
                u30 u30Var = new u30(i);
                mc1 mc1Var = (mc1) ((n6) x92.Y(zc1Var)).getFocusOwner();
                zc1 f = mc1Var.f();
                g1.j.k(u30Var);
                zc1 f2 = mc1Var.f();
                boolean z = u30Var.b;
                cl0 cl0Var = cl0.p;
                if (z) {
                    qc1 qc1Var = qc1.b;
                    return cl0Var;
                }
                if (f != f2 && f2 != null) {
                    return qc1.d == qc1.c ? cl0Var : cl0.q;
                }
            } finally {
                zc1Var.F = false;
            }
        }
        return cl0.o;
    }

    public static final cl0 c(zc1 zc1Var, int i) {
        f53 f53Var;
        wa3 wa3Var;
        int ordinal = zc1Var.j1().ordinal();
        cl0 cl0Var = cl0.o;
        if (ordinal != 0) {
            if (ordinal == 1) {
                zc1 e = dy6.e(zc1Var);
                if (e != null) {
                    return a(e, i);
                }
                kp.q("ActiveParent with no focused child");
                return null;
            }
            if (ordinal != 2) {
                if (ordinal != 3) {
                    g24.c();
                    return null;
                }
                if (!zc1Var.o.B) {
                    h72.b("visitAncestors called on an unattached node");
                }
                f53 f53Var2 = zc1Var.o.s;
                gl2 X = x92.X(zc1Var);
                loop0: while (true) {
                    if (X == null) {
                        f53Var = null;
                        break;
                    }
                    if ((X.T.f.r & 1024) != 0) {
                        while (f53Var2 != null) {
                            if ((f53Var2.q & 1024) != 0) {
                                f53Var = f53Var2;
                                z83 z83Var = null;
                                while (f53Var != null) {
                                    if (f53Var instanceof zc1) {
                                        break loop0;
                                    }
                                    if ((f53Var.q & 1024) != 0 && (f53Var instanceof gr0)) {
                                        int i2 = 0;
                                        for (f53 f53Var3 = ((gr0) f53Var).D; f53Var3 != null; f53Var3 = f53Var3.t) {
                                            if ((f53Var3.q & 1024) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    f53Var = f53Var3;
                                                } else {
                                                    if (z83Var == null) {
                                                        z83Var = new z83(new f53[16]);
                                                    }
                                                    if (f53Var != null) {
                                                        z83Var.b(f53Var);
                                                        f53Var = null;
                                                    }
                                                    z83Var.b(f53Var3);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    f53Var = x92.O(z83Var);
                                }
                            }
                            f53Var2 = f53Var2.s;
                        }
                    }
                    X = X.u();
                    f53Var2 = (X == null || (wa3Var = X.T) == null) ? null : wa3Var.e;
                }
                zc1 zc1Var2 = (zc1) f53Var;
                if (zc1Var2 == null) {
                    return cl0Var;
                }
                int ordinal2 = zc1Var2.j1().ordinal();
                if (ordinal2 == 0) {
                    return b(zc1Var2, i);
                }
                if (ordinal2 == 1) {
                    return c(zc1Var2, i);
                }
                if (ordinal2 == 2) {
                    return cl0.p;
                }
                if (ordinal2 != 3) {
                    g24.c();
                    return null;
                }
                cl0 c = c(zc1Var2, i);
                cl0 cl0Var2 = c != cl0Var ? c : null;
                return cl0Var2 == null ? b(zc1Var2, i) : cl0Var2;
            }
        }
        return cl0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7, types: [f53] */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9, types: [f53] */
    /* JADX WARN: Type inference failed for: r1v42, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [z83] */
    public static final boolean d(zc1 zc1Var) {
        z83 z83Var;
        wa3 wa3Var;
        mc1 mc1Var;
        boolean z;
        int i;
        ?? r5;
        int i2;
        int i3;
        wa3 wa3Var2;
        mc1 mc1Var2 = (mc1) ((n6) x92.Y(zc1Var)).getFocusOwner();
        zc1 f = mc1Var2.f();
        uc1 j1 = zc1Var.j1();
        if (f == zc1Var) {
            zc1Var.f1(j1, j1);
            return true;
        }
        if ((f == null || f.C) && !zc1Var.C && !((mc1) ((n6) x92.Y(zc1Var)).getFocusOwner()).a.F()) {
            return false;
        }
        if (f != null) {
            z83Var = new z83(new zc1[16]);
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
                            z83 z83Var2 = null;
                            while (f53Var2 != null) {
                                if (f53Var2 instanceof zc1) {
                                    z83Var.b((zc1) f53Var2);
                                } else if ((f53Var2.q & 1024) != 0 && (f53Var2 instanceof gr0)) {
                                    int i4 = 0;
                                    for (f53 f53Var3 = ((gr0) f53Var2).D; f53Var3 != null; f53Var3 = f53Var3.t) {
                                        if ((f53Var3.q & 1024) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                f53Var2 = f53Var3;
                                            } else {
                                                if (z83Var2 == null) {
                                                    z83Var2 = new z83(new f53[16]);
                                                }
                                                if (f53Var2 != null) {
                                                    z83Var2.b(f53Var2);
                                                    f53Var2 = null;
                                                }
                                                z83Var2.b(f53Var3);
                                            }
                                        }
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                f53Var2 = x92.O(z83Var2);
                            }
                        }
                        f53Var = f53Var.s;
                    }
                }
                X = X.u();
                f53Var = (X == null || (wa3Var2 = X.T) == null) ? null : wa3Var2.e;
            }
        } else {
            z83Var = null;
        }
        zc1[] zc1VarArr = new zc1[16];
        zc1[] zc1VarArr2 = new zc1[16];
        if (!zc1Var.o.B) {
            h72.b("visitAncestors called on an unattached node");
        }
        f53 f53Var4 = zc1Var.o.s;
        gl2 X2 = x92.X(zc1Var);
        boolean z2 = true;
        int i5 = 0;
        int i6 = 0;
        while (X2 != null) {
            if ((X2.T.f.r & 1024) != 0) {
                while (f53Var4 != null) {
                    if ((f53Var4.q & 1024) != 0) {
                        zc1 zc1Var2 = f53Var4;
                        z83 z83Var3 = null;
                        while (zc1Var2 != 0) {
                            if (zc1Var2 instanceof zc1) {
                                zc1 zc1Var3 = zc1Var2;
                                if (x92.j(z83Var != null ? Boolean.valueOf(z83Var.j(zc1Var3)) : null, Boolean.TRUE)) {
                                    int i7 = i5 + 1;
                                    if (zc1VarArr.length < i7) {
                                        int length = zc1VarArr.length;
                                        mc1Var = mc1Var2;
                                        ?? r1 = new Object[Math.max(i7, length * 2)];
                                        i3 = i7;
                                        System.arraycopy(zc1VarArr, 0, r1, 0, length);
                                        zc1VarArr = r1;
                                    } else {
                                        mc1Var = mc1Var2;
                                        i3 = i7;
                                    }
                                    zc1VarArr[i5] = zc1Var3;
                                    i5 = i3;
                                } else {
                                    mc1Var = mc1Var2;
                                    int i8 = i6 + 1;
                                    if (zc1VarArr2.length < i8) {
                                        int length2 = zc1VarArr2.length;
                                        ?? r52 = new Object[Math.max(i8, length2 * 2)];
                                        i2 = i8;
                                        System.arraycopy(zc1VarArr2, 0, r52, 0, length2);
                                        zc1VarArr2 = r52;
                                    } else {
                                        i2 = i8;
                                    }
                                    zc1VarArr2[i6] = zc1Var3;
                                    i6 = i2;
                                }
                                if (zc1Var3 == f) {
                                    z2 = false;
                                }
                                z = false;
                            } else {
                                mc1Var = mc1Var2;
                                z = true;
                            }
                            if (z && (zc1Var2.q & 1024) != 0 && (zc1Var2 instanceof gr0)) {
                                f53 f53Var5 = zc1Var2.D;
                                int i9 = 0;
                                zc1Var2 = zc1Var2;
                                while (f53Var5 != null) {
                                    if ((f53Var5.q & 1024) != 0) {
                                        int i10 = i9 + 1;
                                        if (i10 == 1) {
                                            zc1Var2 = f53Var5;
                                            i = i10;
                                        } else {
                                            if (z83Var3 == null) {
                                                i = i10;
                                                r5 = new z83(new f53[16]);
                                            } else {
                                                i = i10;
                                                r5 = z83Var3;
                                            }
                                            if (zc1Var2 != 0) {
                                                r5.b(zc1Var2);
                                                zc1Var2 = 0;
                                            }
                                            r5.b(f53Var5);
                                            z83Var3 = r5;
                                            zc1Var2 = zc1Var2;
                                        }
                                        i9 = i;
                                    }
                                    f53Var5 = f53Var5.t;
                                    zc1Var2 = zc1Var2;
                                }
                                if (i9 == 1) {
                                    mc1Var2 = mc1Var;
                                }
                            }
                            zc1Var2 = x92.O(z83Var3);
                            mc1Var2 = mc1Var;
                        }
                    }
                    f53Var4 = f53Var4.s;
                    mc1Var2 = mc1Var2;
                }
            }
            mc1 mc1Var3 = mc1Var2;
            X2 = X2.u();
            f53Var4 = (X2 == null || (wa3Var = X2.T) == null) ? null : wa3Var.e;
            mc1Var2 = mc1Var3;
        }
        mc1 mc1Var4 = mc1Var2;
        if (z2 && f != null && !e(f, false)) {
            return false;
        }
        d7.E(zc1Var, new la(zc1Var, (byte) 18));
        int ordinal = zc1Var.j1().ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        g24.c();
                        return false;
                    }
                }
            }
            ((mc1) ((n6) x92.Y(zc1Var)).getFocusOwner()).i(zc1Var);
        }
        uc1 uc1Var = uc1.q;
        uc1 uc1Var2 = uc1.o;
        if (z2 && f != null) {
            f.f1(uc1Var2, uc1Var);
        }
        uc1 uc1Var3 = uc1.p;
        if (z83Var != null) {
            int i11 = z83Var.q - 1;
            Object[] objArr = z83Var.o;
            if (i11 < objArr.length) {
                while (i11 >= 0) {
                    zc1 zc1Var4 = (zc1) objArr[i11];
                    if (mc1Var4.f() != zc1Var) {
                        return false;
                    }
                    zc1Var4.f1(uc1Var3, uc1Var);
                    i11--;
                }
            }
        }
        int i12 = i6 - 1;
        if (i12 < zc1VarArr2.length) {
            while (i12 >= 0) {
                zc1 zc1Var5 = zc1VarArr2[i12];
                if (mc1Var4.f() != zc1Var) {
                    return false;
                }
                zc1Var5.f1(zc1Var5 == f ? uc1Var2 : uc1Var, uc1Var3);
                i12--;
            }
        }
        if (mc1Var4.f() != zc1Var) {
            return false;
        }
        zc1Var.f1(j1, uc1Var2);
        return mc1Var4.f() == zc1Var;
    }

    public static final boolean e(zc1 zc1Var, boolean z) {
        int ordinal = zc1Var.j1().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                zc1 e = dy6.e(zc1Var);
                if (!(e != null ? e(e, z) : true)) {
                    return false;
                }
                zc1Var.f1(uc1.p, uc1.q);
                return true;
            }
            if (ordinal == 2) {
                return z;
            }
            if (ordinal != 3) {
                g24.c();
                return false;
            }
        }
        return true;
    }
}
