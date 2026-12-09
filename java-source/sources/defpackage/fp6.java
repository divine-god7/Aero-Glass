package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class fp6 {
    public static final Object a(fr0 fr0Var, zf1 zf1Var, pe0 pe0Var) {
        Object obj;
        cb3 W;
        Object q0;
        wa3 wa3Var;
        if (((f53) fr0Var).o.B) {
            f53 f53Var = (f53) fr0Var;
            if (!f53Var.o.B) {
                h72.b("visitAncestors called on an unattached node");
            }
            f53 f53Var2 = f53Var.o.s;
            gl2 X = x92.X(fr0Var);
            loop0: while (true) {
                obj = null;
                if (X == null) {
                    break;
                }
                if ((X.T.f.r & 524288) != 0) {
                    while (f53Var2 != null) {
                        if ((f53Var2.q & 524288) != 0) {
                            f53 f53Var3 = f53Var2;
                            z83 z83Var = null;
                            while (f53Var3 != null) {
                                if (f53Var3 instanceof h00) {
                                    obj = f53Var3;
                                    break loop0;
                                }
                                if ((f53Var3.q & 524288) != 0 && (f53Var3 instanceof gr0)) {
                                    int i = 0;
                                    for (f53 f53Var4 = ((gr0) f53Var3).D; f53Var4 != null; f53Var4 = f53Var4.t) {
                                        if ((f53Var4.q & 524288) != 0) {
                                            i++;
                                            if (i == 1) {
                                                f53Var3 = f53Var4;
                                            } else {
                                                if (z83Var == null) {
                                                    z83Var = new z83(new f53[16]);
                                                }
                                                if (f53Var3 != null) {
                                                    z83Var.b(f53Var3);
                                                    f53Var3 = null;
                                                }
                                                z83Var.b(f53Var4);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                f53Var3 = x92.O(z83Var);
                            }
                        }
                        f53Var2 = f53Var2.s;
                    }
                }
                X = X.u();
                f53Var2 = (X == null || (wa3Var = X.T) == null) ? null : wa3Var.e;
            }
            h00 h00Var = (h00) obj;
            if (h00Var != null && (q0 = h00Var.q0((W = x92.W(fr0Var)), new v5(zf1Var, W, (byte) 7), pe0Var)) == bi0.o) {
                return q0;
            }
        }
        return t45.a;
    }

    public int b() {
        return 0;
    }

    public fo5 c(int i) {
        throw new IndexOutOfBoundsException("cannot read from empty metadata");
    }

    public Object d(int i) {
        throw new IndexOutOfBoundsException("cannot read from empty metadata");
    }

    public Object e(fo5 fo5Var) {
        return null;
    }
}
