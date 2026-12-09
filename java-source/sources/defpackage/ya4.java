package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ya4 {
    public final f53 a;
    public final boolean b;
    public final gl2 c;
    public final ta4 d;
    public ya4 e;
    public final int f;

    public ya4(f53 f53Var, boolean z, gl2 gl2Var, ta4 ta4Var) {
        this.a = f53Var;
        this.b = z;
        this.c = gl2Var;
        this.d = ta4Var;
        this.f = gl2Var.p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [f53] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [f53] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v9 */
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
    public final vy3 a(cb3 cb3Var) {
        gr0 gr0Var;
        ya4 l = l();
        if (l == null) {
            return vy3.e;
        }
        f53 f53Var = l.c.T.f;
        if ((f53Var.r & 8) != 0) {
            loop0: while (f53Var != null) {
                if ((f53Var.q & 8) != 0) {
                    gr0Var = f53Var;
                    ?? r5 = 0;
                    while (gr0Var != 0) {
                        if (gr0Var instanceof wa4) {
                            if (gr0Var.i()) {
                                break loop0;
                            }
                        } else if ((gr0Var.q & 8) != 0 && (gr0Var instanceof gr0)) {
                            f53 f53Var2 = gr0Var.D;
                            int i = 0;
                            gr0Var = gr0Var;
                            r5 = r5;
                            while (f53Var2 != null) {
                                if ((f53Var2.q & 8) != 0) {
                                    i++;
                                    r5 = r5;
                                    if (i == 1) {
                                        gr0Var = f53Var2;
                                    } else {
                                        if (r5 == 0) {
                                            r5 = new z83(new f53[16]);
                                        }
                                        if (gr0Var != 0) {
                                            r5.b(gr0Var);
                                            gr0Var = 0;
                                        }
                                        r5.b(f53Var2);
                                    }
                                }
                                f53Var2 = f53Var2.t;
                                gr0Var = gr0Var;
                                r5 = r5;
                            }
                            if (i == 1) {
                            }
                        }
                        gr0Var = x92.O(r5);
                    }
                }
                if ((f53Var.r & 8) == 0) {
                    break;
                }
                f53Var = f53Var.t;
            }
        }
        gr0Var = 0;
        wa4 wa4Var = (wa4) gr0Var;
        cb3 U = wa4Var != null ? x92.U(wa4Var, 8) : null;
        return U == null ? l.a(cb3Var) : U.N(cb3Var, true);
    }

    public final ya4 b(t34 t34Var, bg1 bg1Var) {
        ta4 ta4Var = new ta4();
        ta4Var.q = false;
        ta4Var.r = false;
        bg1Var.k(ta4Var);
        ya4 ya4Var = new ya4(new xa4(bg1Var), false, new gl2(this.f + (t34Var != null ? 1000000000 : 2000000000), true), ta4Var);
        ya4Var.e = this;
        return ya4Var;
    }

    public final void c(gl2 gl2Var, ArrayList arrayList) {
        z83 y = gl2Var.y();
        Object[] objArr = y.o;
        int i = y.q;
        for (int i2 = 0; i2 < i; i2++) {
            gl2 gl2Var2 = (gl2) objArr[i2];
            if (gl2Var2.I() && !gl2Var2.e0) {
                if (gl2Var2.T.c(8)) {
                    arrayList.add(n63.f(gl2Var2, this.b));
                } else {
                    c(gl2Var2, arrayList);
                }
            }
        }
    }

    public final cb3 d() {
        if (!n()) {
            wa4 f = f();
            return f != null ? x92.U(f, 8) : this.c.T.c;
        }
        ya4 l = l();
        if (l != null) {
            return l.d();
        }
        return null;
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2) {
        q(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            ya4 ya4Var = (ya4) arrayList.get(size2);
            if (ya4Var.o()) {
                arrayList2.add(ya4Var);
            } else if (!ya4Var.d.r) {
                ya4Var.e(arrayList, arrayList2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final wa4 f() {
        f53 f53Var;
        boolean z;
        boolean z2 = this.d.q;
        Object obj = null;
        gl2 gl2Var = this.c;
        if (!z2) {
            f53 f53Var2 = gl2Var.T.f;
            if ((f53Var2.r & 8) != 0) {
                loop3: while (f53Var2 != null) {
                    if ((f53Var2.q & 8) != 0) {
                        f53Var = f53Var2;
                        z83 z83Var = null;
                        while (f53Var != null) {
                            if (f53Var instanceof wa4) {
                                if (((wa4) f53Var).i()) {
                                    obj = f53Var;
                                }
                            } else if ((f53Var.q & 8) != 0 && (f53Var instanceof gr0)) {
                                int i = 0;
                                for (f53 f53Var3 = ((gr0) f53Var).D; f53Var3 != null; f53Var3 = f53Var3.t) {
                                    if ((f53Var3.q & 8) != 0) {
                                        i++;
                                        if (i == 1) {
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
                                if (i == 1) {
                                }
                            }
                            f53Var = x92.O(z83Var);
                        }
                    }
                    if ((f53Var2.r & 8) == 0) {
                        break;
                    }
                    f53Var2 = f53Var2.t;
                }
            }
            return (wa4) obj;
        }
        f53 f53Var4 = gl2Var.T.f;
        if ((f53Var4.r & 8) != 0) {
            f53Var = null;
            while (f53Var4 != null) {
                if ((f53Var4.q & 8) != 0) {
                    f53 f53Var5 = f53Var4;
                    z83 z83Var2 = null;
                    while (f53Var5 != null) {
                        if (f53Var5 instanceof wa4) {
                            wa4 wa4Var = (wa4) f53Var5;
                            if (wa4Var.i()) {
                                if (wa4Var.A0()) {
                                    return wa4Var;
                                }
                                if (f53Var == null) {
                                    f53Var = wa4Var;
                                }
                            }
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z && (f53Var5.q & 8) != 0 && (f53Var5 instanceof gr0)) {
                            int i2 = 0;
                            for (f53 f53Var6 = ((gr0) f53Var5).D; f53Var6 != null; f53Var6 = f53Var6.t) {
                                if ((f53Var6.q & 8) != 0) {
                                    i2++;
                                    if (i2 == 1) {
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
                            if (i2 == 1) {
                            }
                        }
                        f53Var5 = x92.O(z83Var2);
                    }
                }
                if ((f53Var4.r & 8) == 0) {
                    break;
                }
                f53Var4 = f53Var4.t;
            }
            obj = f53Var;
        }
        return (wa4) obj;
    }

    public final vy3 g() {
        cb3 d = d();
        if (d != null) {
            if (!d.k1().B) {
                d = null;
            }
            if (d != null) {
                return w70.B(d).N(d, true);
            }
        }
        return vy3.e;
    }

    public final vy3 h() {
        cb3 d = d();
        if (d != null) {
            if (!d.k1().B) {
                d = null;
            }
            if (d != null) {
                return w70.p(d, true);
            }
        }
        return vy3.e;
    }

    public final List i(boolean z, boolean z2) {
        if (!z && this.d.r) {
            return s31.o;
        }
        ArrayList arrayList = new ArrayList();
        if (!o()) {
            return q(arrayList, z2);
        }
        ArrayList arrayList2 = new ArrayList();
        e(arrayList, arrayList2);
        return arrayList2;
    }

    public final ta4 k() {
        boolean o = o();
        ta4 ta4Var = this.d;
        if (!o) {
            return ta4Var;
        }
        ta4 d = ta4Var.d();
        p(new ArrayList(), d);
        return d;
    }

    public final ya4 l() {
        gl2 gl2Var;
        ya4 ya4Var = this.e;
        if (ya4Var != null) {
            return ya4Var;
        }
        gl2 gl2Var2 = this.c;
        boolean z = this.b;
        if (z) {
            gl2Var = gl2Var2.u();
            while (gl2Var != null) {
                ta4 w = gl2Var.w();
                if (w != null && w.q) {
                    break;
                }
                gl2Var = gl2Var.u();
            }
        }
        gl2Var = null;
        if (gl2Var == null) {
            gl2 u = gl2Var2.u();
            while (true) {
                if (u == null) {
                    gl2Var = null;
                    break;
                }
                if (u.T.c(8)) {
                    gl2Var = u;
                    break;
                }
                u = u.u();
            }
        }
        if (gl2Var == null) {
            return null;
        }
        return n63.f(gl2Var, z);
    }

    public final vy3 m() {
        fr0 f = f();
        if (f == null) {
            return this.c.T.c.H1();
        }
        f53 f53Var = ((f53) f).o;
        Object g = this.d.o.g(sa4.b);
        if (g == null) {
            g = null;
        }
        return b33.E(f53Var, g != null, true);
    }

    public final boolean n() {
        return this.e != null;
    }

    public final boolean o() {
        return this.b && this.d.q;
    }

    public final void p(ArrayList arrayList, ta4 ta4Var) {
        if (this.d.r) {
            return;
        }
        q(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            ya4 ya4Var = (ya4) arrayList.get(size2);
            if (!ya4Var.o()) {
                ta4Var.f(ya4Var.d);
                ya4Var.p(arrayList, ta4Var);
            }
        }
    }

    public final List q(ArrayList arrayList, boolean z) {
        if (n()) {
            return s31.o;
        }
        c(this.c, arrayList);
        if (z) {
            ta4 ta4Var = this.d;
            q83 q83Var = ta4Var.o;
            Object g = q83Var.g(db4.x);
            if (g == null) {
                g = null;
            }
            t34 t34Var = (t34) g;
            if (t34Var != null && ta4Var.q && !arrayList.isEmpty()) {
                arrayList.add(b(t34Var, new e6(t34Var, (byte) 24)));
            }
            gb4 gb4Var = db4.a;
            if (q83Var.c(gb4Var) && !arrayList.isEmpty() && ta4Var.q) {
                Object g2 = q83Var.g(gb4Var);
                if (g2 == null) {
                    g2 = null;
                }
                List list = (List) g2;
                String str = list != null ? (String) v70.w0(list) : null;
                if (str != null) {
                    arrayList.add(0, b(null, new p32(str, (byte) 1)));
                }
            }
        }
        return arrayList;
    }
}
