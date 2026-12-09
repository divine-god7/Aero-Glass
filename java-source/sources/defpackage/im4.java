package defpackage;

import android.graphics.Path;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class im4 {
    public static final /* synthetic */ int a = 0;
    public static final /* synthetic */ int b = 0;

    public static final long a(int i, int i2) {
        if (i < 0 || i2 < 0) {
            i72.a("start and end cannot be negative. [start: " + i + ", end: " + i2 + "]");
        }
        long j = (i2 & 4294967295L) | (i << 32);
        int i3 = aw4.c;
        return j;
    }

    public static final long b(int i, long j) {
        int i2 = aw4.c;
        int i3 = (int) (j >> 32);
        int i4 = i3 < 0 ? 0 : i3;
        if (i4 > i) {
            i4 = i;
        }
        int i5 = (int) (4294967295L & j);
        int i6 = i5 >= 0 ? i5 : 0;
        if (i6 <= i) {
            i = i6;
        }
        return (i4 == i3 && i == i5) ? j : a(i4, i);
    }

    public static final void c(eu1 eu1Var, l65 l65Var) {
        ArrayList arrayList = l65Var.x;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            n65 n65Var = (n65) arrayList.get(i);
            if (n65Var instanceof p65) {
                in3 in3Var = new in3();
                p65 p65Var = (p65) n65Var;
                in3Var.d = p65Var.p;
                in3Var.n = true;
                in3Var.c();
                in3Var.s.a.setFillType(p65Var.q == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
                in3Var.c();
                in3Var.c();
                in3Var.b = p65Var.r;
                in3Var.c();
                in3Var.c = p65Var.s;
                in3Var.c();
                in3Var.g = p65Var.t;
                in3Var.c();
                in3Var.e = p65Var.u;
                in3Var.c();
                in3Var.f = p65Var.v;
                in3Var.o = true;
                in3Var.c();
                in3Var.h = p65Var.w;
                in3Var.o = true;
                in3Var.c();
                in3Var.i = p65Var.x;
                in3Var.o = true;
                in3Var.c();
                in3Var.j = p65Var.y;
                in3Var.o = true;
                in3Var.c();
                in3Var.k = p65Var.z;
                in3Var.p = true;
                in3Var.c();
                in3Var.l = p65Var.A;
                in3Var.p = true;
                in3Var.c();
                in3Var.m = p65Var.B;
                in3Var.p = true;
                in3Var.c();
                eu1Var.e(i, in3Var);
            } else if (n65Var instanceof l65) {
                eu1 eu1Var2 = new eu1();
                l65 l65Var2 = (l65) n65Var;
                eu1Var2.k = l65Var2.o;
                eu1Var2.c();
                eu1Var2.l = l65Var2.p;
                eu1Var2.s = true;
                eu1Var2.c();
                eu1Var2.o = l65Var2.s;
                eu1Var2.s = true;
                eu1Var2.c();
                eu1Var2.p = l65Var2.t;
                eu1Var2.s = true;
                eu1Var2.c();
                eu1Var2.q = l65Var2.u;
                eu1Var2.s = true;
                eu1Var2.c();
                eu1Var2.r = l65Var2.v;
                eu1Var2.s = true;
                eu1Var2.c();
                eu1Var2.m = l65Var2.q;
                eu1Var2.s = true;
                eu1Var2.c();
                eu1Var2.n = l65Var2.r;
                eu1Var2.s = true;
                eu1Var2.c();
                eu1Var2.f = l65Var2.w;
                eu1Var2.g = true;
                eu1Var2.c();
                c(eu1Var2, l65Var2);
                eu1Var.e(i, eu1Var2);
            }
        }
    }

    public static final o65 d(d52 d52Var, ih1 ih1Var) {
        tu0 tu0Var = (tu0) ih1Var.j(qc0.h);
        float f = d52Var.j;
        boolean e = ih1Var.e((Float.floatToRawIntBits(tu0Var.b()) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
        Object P = ih1Var.P();
        if (e || P == yb0.a) {
            eu1 eu1Var = new eu1();
            c(eu1Var, d52Var.f);
            float f2 = d52Var.b;
            float f3 = d52Var.c;
            long floatToRawIntBits = (Float.floatToRawIntBits(tu0Var.D(f2)) << 32) | (Float.floatToRawIntBits(tu0Var.D(f3)) & 4294967295L);
            float f4 = d52Var.d;
            float f5 = d52Var.e;
            if (Float.isNaN(f4)) {
                f4 = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
            }
            if (Float.isNaN(f5)) {
                f5 = Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L));
            }
            long floatToRawIntBits2 = (Float.floatToRawIntBits(f4) << 32) | (4294967295L & Float.floatToRawIntBits(f5));
            o65 o65Var = new o65(eu1Var);
            String str = d52Var.a;
            long j = d52Var.g;
            jy jyVar = j != 16 ? new jy(d52Var.h, j) : null;
            boolean z = d52Var.i;
            o65Var.e.setValue(new rh4(floatToRawIntBits));
            o65Var.f.setValue(Boolean.valueOf(z));
            j65 j65Var = o65Var.g;
            j65Var.g.setValue(jyVar);
            j65Var.i.setValue(new rh4(floatToRawIntBits2));
            j65Var.c = str;
            ih1Var.m0(o65Var);
            P = o65Var;
        }
        return (o65) P;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [bg1] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [f53] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [f53] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [z83] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [z83] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static final void e(fr0 fr0Var, Object obj, bg1 bg1Var) {
        wa3 wa3Var;
        if (!((f53) fr0Var).o.B) {
            h72.b("visitAncestors called on an unattached node");
        }
        f53 f53Var = ((f53) fr0Var).o.s;
        gl2 X = x92.X(fr0Var);
        while (X != null) {
            if ((X.T.f.r & 262144) != 0) {
                while (f53Var != null) {
                    if ((f53Var.q & 262144) != 0) {
                        gr0 gr0Var = f53Var;
                        ?? r4 = 0;
                        while (gr0Var != 0) {
                            if (gr0Var instanceof l25) {
                                l25 l25Var = (l25) gr0Var;
                                if (!(obj.equals(l25Var.r()) ? ((Boolean) bg1Var.k(l25Var)).booleanValue() : true)) {
                                    return;
                                }
                            } else if ((gr0Var.q & 262144) != 0 && (gr0Var instanceof gr0)) {
                                f53 f53Var2 = gr0Var.D;
                                int i = 0;
                                gr0Var = gr0Var;
                                r4 = r4;
                                while (f53Var2 != null) {
                                    if ((f53Var2.q & 262144) != 0) {
                                        i++;
                                        r4 = r4;
                                        if (i == 1) {
                                            gr0Var = f53Var2;
                                        } else {
                                            if (r4 == 0) {
                                                r4 = new z83(new f53[16]);
                                            }
                                            if (gr0Var != 0) {
                                                r4.b(gr0Var);
                                                gr0Var = 0;
                                            }
                                            r4.b(f53Var2);
                                        }
                                    }
                                    f53Var2 = f53Var2.t;
                                    gr0Var = gr0Var;
                                    r4 = r4;
                                }
                                if (i == 1) {
                                }
                            }
                            gr0Var = x92.O(r4);
                        }
                    }
                    f53Var = f53Var.s;
                }
            }
            X = X.u();
            f53Var = (X == null || (wa3Var = X.T) == null) ? null : wa3Var.e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [fr0, java.lang.Object, l25] */
    /* JADX WARN: Type inference failed for: r11v0, types: [bg1] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [f53] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [f53] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [z83] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [z83] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static final void f(l25 l25Var, bg1 bg1Var) {
        wa3 wa3Var;
        f53 f53Var = (f53) l25Var;
        if (!f53Var.o.B) {
            h72.b("visitAncestors called on an unattached node");
        }
        f53 f53Var2 = f53Var.o.s;
        gl2 X = x92.X(l25Var);
        while (X != null) {
            if ((X.T.f.r & 262144) != 0) {
                while (f53Var2 != null) {
                    if ((f53Var2.q & 262144) != 0) {
                        gr0 gr0Var = f53Var2;
                        ?? r5 = 0;
                        while (gr0Var != 0) {
                            boolean z = true;
                            if (gr0Var instanceof l25) {
                                l25 l25Var2 = (l25) gr0Var;
                                if (x92.j(l25Var.r(), l25Var2.r()) && l25Var.getClass() == l25Var2.getClass()) {
                                    z = ((Boolean) bg1Var.k(l25Var2)).booleanValue();
                                }
                                if (!z) {
                                    return;
                                }
                            } else if ((gr0Var.q & 262144) != 0 && (gr0Var instanceof gr0)) {
                                f53 f53Var3 = gr0Var.D;
                                int i = 0;
                                gr0Var = gr0Var;
                                r5 = r5;
                                while (f53Var3 != null) {
                                    if ((f53Var3.q & 262144) != 0) {
                                        i++;
                                        r5 = r5;
                                        if (i == 1) {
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
                                if (i == 1) {
                                }
                            }
                            gr0Var = x92.O(r5);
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
    /* JADX WARN: Type inference failed for: r13v0, types: [bg1] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [f53] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [f53] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [z83] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [z83] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static final void g(f53 f53Var, String str, bg1 bg1Var) {
        if (!f53Var.o.B) {
            h72.b("visitSubtreeIf called on an unattached node");
        }
        z83 z83Var = new z83(new f53[16]);
        f53 f53Var2 = f53Var.o;
        f53 f53Var3 = f53Var2.t;
        if (f53Var3 == null) {
            x92.h(z83Var, f53Var2);
        } else {
            z83Var.b(f53Var3);
        }
        while (true) {
            int i = z83Var.q;
            if (i == 0) {
                return;
            }
            f53 f53Var4 = (f53) z83Var.k(i - 1);
            if ((f53Var4.r & 262144) != 0) {
                for (f53 f53Var5 = f53Var4; f53Var5 != null && f53Var5.B; f53Var5 = f53Var5.t) {
                    if ((f53Var5.q & 262144) != 0) {
                        gr0 gr0Var = f53Var5;
                        ?? r6 = 0;
                        while (gr0Var != 0) {
                            if (gr0Var instanceof l25) {
                                l25 l25Var = (l25) gr0Var;
                                k25 k25Var = str.equals(l25Var.r()) ? (k25) bg1Var.k(l25Var) : k25.o;
                                if (k25Var == k25.q) {
                                    return;
                                }
                                if (k25Var == k25.p) {
                                    break;
                                }
                            } else if ((gr0Var.q & 262144) != 0 && (gr0Var instanceof gr0)) {
                                f53 f53Var6 = gr0Var.D;
                                int i2 = 0;
                                gr0Var = gr0Var;
                                r6 = r6;
                                while (f53Var6 != null) {
                                    if ((f53Var6.q & 262144) != 0) {
                                        i2++;
                                        r6 = r6;
                                        if (i2 == 1) {
                                            gr0Var = f53Var6;
                                        } else {
                                            if (r6 == 0) {
                                                r6 = new z83(new f53[16]);
                                            }
                                            if (gr0Var != 0) {
                                                r6.b(gr0Var);
                                                gr0Var = 0;
                                            }
                                            r6.b(f53Var6);
                                        }
                                    }
                                    f53Var6 = f53Var6.t;
                                    gr0Var = gr0Var;
                                    r6 = r6;
                                }
                                if (i2 == 1) {
                                }
                            }
                            gr0Var = x92.O(r6);
                        }
                    }
                }
            }
            x92.h(z83Var, f53Var4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, l25] */
    /* JADX WARN: Type inference failed for: r13v0, types: [bg1] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [f53] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [f53] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [z83] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [z83] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static final void h(l25 l25Var, bg1 bg1Var) {
        f53 f53Var = (f53) l25Var;
        if (!f53Var.o.B) {
            h72.b("visitSubtreeIf called on an unattached node");
        }
        z83 z83Var = new z83(new f53[16]);
        f53 f53Var2 = f53Var.o;
        f53 f53Var3 = f53Var2.t;
        if (f53Var3 == null) {
            x92.h(z83Var, f53Var2);
        } else {
            z83Var.b(f53Var3);
        }
        while (true) {
            int i = z83Var.q;
            if (i == 0) {
                return;
            }
            f53 f53Var4 = (f53) z83Var.k(i - 1);
            if ((f53Var4.r & 262144) != 0) {
                for (f53 f53Var5 = f53Var4; f53Var5 != null && f53Var5.B; f53Var5 = f53Var5.t) {
                    if ((f53Var5.q & 262144) != 0) {
                        gr0 gr0Var = f53Var5;
                        ?? r7 = 0;
                        while (gr0Var != 0) {
                            if (gr0Var instanceof l25) {
                                l25 l25Var2 = (l25) gr0Var;
                                k25 k25Var = (x92.j(l25Var.r(), l25Var2.r()) && l25Var.getClass() == l25Var2.getClass()) ? (k25) bg1Var.k(l25Var2) : k25.o;
                                if (k25Var == k25.q) {
                                    return;
                                }
                                if (k25Var == k25.p) {
                                    break;
                                }
                            } else if ((gr0Var.q & 262144) != 0 && (gr0Var instanceof gr0)) {
                                f53 f53Var6 = gr0Var.D;
                                int i2 = 0;
                                gr0Var = gr0Var;
                                r7 = r7;
                                while (f53Var6 != null) {
                                    if ((f53Var6.q & 262144) != 0) {
                                        i2++;
                                        r7 = r7;
                                        if (i2 == 1) {
                                            gr0Var = f53Var6;
                                        } else {
                                            if (r7 == 0) {
                                                r7 = new z83(new f53[16]);
                                            }
                                            if (gr0Var != 0) {
                                                r7.b(gr0Var);
                                                gr0Var = 0;
                                            }
                                            r7.b(f53Var6);
                                        }
                                    }
                                    f53Var6 = f53Var6.t;
                                    gr0Var = gr0Var;
                                    r7 = r7;
                                }
                                if (i2 == 1) {
                                }
                            }
                            gr0Var = x92.O(r7);
                        }
                    }
                }
            }
            x92.h(z83Var, f53Var4);
        }
    }

    public static void i(int i, int i2) {
        String c;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                c = pp6.c("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    kp.q(ru3.j(i2, "negative size: "));
                    return;
                }
                c = pp6.c("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(c);
        }
    }

    public static void j(int i, int i2) {
        if (i < 0 || i > i2) {
            kp.m(l(i, i2, "index"));
        }
    }

    public static void k(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? l(i, i3, "start index") : (i2 < 0 || i2 > i3) ? l(i2, i3, "end index") : pp6.c("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public static String l(int i, int i2, String str) {
        if (i < 0) {
            return pp6.c("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return pp6.c("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        kp.q(ru3.j(i2, "negative size: "));
        return null;
    }
}
