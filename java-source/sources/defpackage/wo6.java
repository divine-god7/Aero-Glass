package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class wo6 {
    public static final yb4 a(yb4 yb4Var, av6 av6Var) {
        yb4Var.getClass();
        av6Var.getClass();
        if (!x92.j(yb4Var.c(), ac4.b)) {
            return yb4Var.f() ? a(yb4Var.j(0), av6Var) : yb4Var;
        }
        is6.a(yb4Var);
        return yb4Var;
    }

    public static final Object b(zc1 zc1Var, int i, bg1 bg1Var) {
        int i2;
        int i3;
        Object obj;
        f53 f53Var;
        hn2 i1;
        wa3 wa3Var;
        if (!zc1Var.o.B) {
            h72.b("visitAncestors called on an unattached node");
        }
        f53 f53Var2 = zc1Var.o.s;
        gl2 X = x92.X(zc1Var);
        loop0: while (true) {
            i2 = 0;
            i3 = 1;
            obj = null;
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
                                int i4 = 0;
                                for (f53 f53Var3 = ((gr0) f53Var).D; f53Var3 != null; f53Var3 = f53Var3.t) {
                                    if ((f53Var3.q & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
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
                                if (i4 == 1) {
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
        if ((zc1Var2 == null || !x92.j(zc1Var2.i1(), zc1Var.i1())) && (i1 = zc1Var.i1()) != null) {
            int i5 = 5;
            if (i != 5) {
                i5 = 6;
                if (i != 6) {
                    i5 = 3;
                    if (i != 3) {
                        i5 = 4;
                        if (i != 4) {
                            if (i == 1) {
                                i3 = 2;
                            } else if (i != 2) {
                                kp.w("Unsupported direction for beyond bounds layout");
                            }
                            if (i1.C.a() > 0 || !i1.C.c() || !i1.B) {
                                return bg1Var.k(hn2.F);
                            }
                            boolean f1 = i1.f1(i3);
                            in2 in2Var = i1.C;
                            int b = f1 ? in2Var.b() : in2Var.e();
                            ez3 ez3Var = new ez3();
                            j00 j00Var = i1.D;
                            j00Var.getClass();
                            dn2 dn2Var = new dn2(b, b);
                            j00Var.a.b(dn2Var);
                            ez3Var.o = dn2Var;
                            int d = i1.C.d() * 2;
                            int a = i1.C.a();
                            if (d > a) {
                                d = a;
                            }
                            while (obj == null && i1.e1((dn2) ez3Var.o, i3) && i2 < d) {
                                dn2 dn2Var2 = (dn2) ez3Var.o;
                                int i6 = dn2Var2.a;
                                int i7 = dn2Var2.b;
                                if (i1.f1(i3)) {
                                    i7++;
                                } else {
                                    i6--;
                                }
                                j00 j00Var2 = i1.D;
                                j00Var2.getClass();
                                dn2 dn2Var3 = new dn2(i6, i7);
                                j00Var2.a.b(dn2Var3);
                                i1.D.a.j((dn2) ez3Var.o);
                                ez3Var.o = dn2Var3;
                                i2++;
                                x92.X(i1).k();
                                obj = bg1Var.k(new gn2(i1, ez3Var, i3));
                            }
                            i1.D.a.j((dn2) ez3Var.o);
                            x92.X(i1).k();
                            return obj;
                        }
                    }
                }
            }
            i3 = i5;
            if (i1.C.a() > 0) {
            }
            return bg1Var.k(hn2.F);
        }
        return null;
    }

    public static final pl5 c(hc2 hc2Var, yb4 yb4Var) {
        yb4Var.getClass();
        j46 c = yb4Var.c();
        if (c instanceof ht3) {
            return pl5.t;
        }
        if (x92.j(c, uo4.c)) {
            return pl5.r;
        }
        if (!x92.j(c, uo4.d)) {
            return pl5.q;
        }
        yb4 a = a(yb4Var.j(0), hc2Var.b);
        j46 c2 = a.c();
        if ((c2 instanceof gv3) || x92.j(c2, ac4.c)) {
            return pl5.s;
        }
        throw new nc2("Value of type '" + a.b() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + a.c() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }
}
