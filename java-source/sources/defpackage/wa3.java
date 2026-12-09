package defpackage;

import java.util.HashSet;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class wa3 {
    public final gl2 a;
    public final va3 b;
    public final n72 c;
    public cb3 d;
    public final tr4 e;
    public f53 f;
    public h83 g;
    public h83 h;
    public h83 i;
    public ua3 j;

    public wa3(gl2 gl2Var) {
        this.a = gl2Var;
        va3 va3Var = new va3();
        va3Var.r = -1;
        this.b = va3Var;
        n72 n72Var = new n72(gl2Var);
        this.c = n72Var;
        this.d = n72Var;
        tr4 tr4Var = n72Var.p0;
        this.e = tr4Var;
        this.f = tr4Var;
        this.g = new h83();
    }

    public static f53 a(e53 e53Var, f53 f53Var) {
        f53 f53Var2;
        if (e53Var instanceof m53) {
            f53Var2 = ((m53) e53Var).h();
            f53Var2.q = db3.f(f53Var2);
        } else {
            yw ywVar = new yw();
            ywVar.q = db3.d(e53Var);
            ywVar.C = e53Var;
            ywVar.E = new HashSet();
            f53Var2 = ywVar;
        }
        if (f53Var2.B) {
            h72.b("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        f53Var2.w = true;
        f53 f53Var3 = f53Var.t;
        if (f53Var3 != null) {
            f53Var3.s = f53Var2;
            f53Var2.t = f53Var3;
        }
        f53Var.t = f53Var2;
        f53Var2.s = f53Var;
        return f53Var2;
    }

    public static f53 b(f53 f53Var) {
        boolean z = f53Var.B;
        if (z) {
            d83 d83Var = db3.a;
            if (!z) {
                h72.b("autoInvalidateRemovedNode called on unattached node");
            }
            db3.a(f53Var, -1, 2);
            f53Var.b1();
            f53Var.V0();
        }
        f53 f53Var2 = f53Var.t;
        f53 f53Var3 = f53Var.s;
        if (f53Var2 != null) {
            f53Var2.s = f53Var3;
            f53Var.t = null;
        }
        if (f53Var3 != null) {
            f53Var3.t = f53Var2;
            f53Var.s = null;
        }
        f53Var3.getClass();
        return f53Var3;
    }

    public static void h(e53 e53Var, e53 e53Var2, f53 f53Var) {
        if ((e53Var instanceof m53) && (e53Var2 instanceof m53)) {
            f53Var.getClass();
            ((m53) e53Var2).i(f53Var);
            if (f53Var.B) {
                db3.c(f53Var);
                return;
            } else {
                f53Var.x = true;
                return;
            }
        }
        if (!(f53Var instanceof yw)) {
            h72.b("Unknown Modifier.Node type");
            return;
        }
        yw ywVar = (yw) f53Var;
        if (ywVar.B) {
            ywVar.f1();
        }
        ywVar.C = e53Var2;
        ywVar.q = db3.d(e53Var2);
        if (ywVar.B) {
            ywVar.e1(false);
        }
        if (f53Var.B) {
            db3.c(f53Var);
        } else {
            f53Var.x = true;
        }
    }

    public final boolean c(int i) {
        return (this.f.r & i) != 0;
    }

    public final void d(f53 f53Var, cb3 cb3Var) {
        for (f53 f53Var2 = f53Var.s; f53Var2 != null; f53Var2 = f53Var2.s) {
            if (f53Var2 == this.b) {
                gl2 u = this.a.u();
                cb3Var.K = u != null ? u.T.c : null;
                this.d = cb3Var;
                return;
            } else {
                if ((f53Var2.q & 2) != 0) {
                    return;
                }
                f53Var2.d1(cb3Var);
            }
        }
    }

    public final void e() {
        for (f53 f53Var = this.f; f53Var != null; f53Var = f53Var.t) {
            f53Var.a1();
            if (f53Var.w) {
                d83 d83Var = db3.a;
                if (!f53Var.B) {
                    h72.b("autoInvalidateInsertedNode called on unattached node");
                }
                db3.a(f53Var, -1, 1);
            }
            if (f53Var.x) {
                db3.c(f53Var);
            }
            f53Var.w = false;
            f53Var.x = false;
        }
    }

    public final void f(int i, h83 h83Var, h83 h83Var2, f53 f53Var, boolean z) {
        wa3 wa3Var;
        int i2;
        h83 h83Var3;
        h83 h83Var4;
        ua3 ua3Var = this.j;
        if (ua3Var == null) {
            wa3Var = this;
            i2 = i;
            h83Var3 = h83Var;
            h83Var4 = h83Var2;
            ua3 ua3Var2 = new ua3(wa3Var, f53Var, i2, h83Var3, h83Var4, z);
            wa3Var.j = ua3Var2;
            ua3Var = ua3Var2;
        } else {
            wa3Var = this;
            i2 = i;
            h83Var3 = h83Var;
            h83Var4 = h83Var2;
            ua3Var.d(f53Var);
            ua3Var.e(i2);
            ua3Var.c(h83Var3);
            ua3Var.b(h83Var4);
            ua3Var.f(z);
        }
        wa3Var.j = null;
        b60.d(h83Var3.b - i2, h83Var4.b - i2, ua3Var);
        wa3Var.j = ua3Var;
        int i3 = 0;
        for (f53 f53Var2 = wa3Var.e.s; f53Var2 != null && f53Var2 != wa3Var.b; f53Var2 = f53Var2.s) {
            i3 |= f53Var2.q;
            f53Var2.r = i3;
        }
    }

    public final void g() {
        gl2 gl2Var;
        al2 al2Var;
        f53 f53Var = this.e.s;
        cb3 cb3Var = this.c;
        f53 f53Var2 = f53Var;
        while (true) {
            gl2Var = this.a;
            if (f53Var2 == null) {
                break;
            }
            xk2 l = x92.l(f53Var2);
            if (l != null) {
                cb3 cb3Var2 = f53Var2.v;
                if (cb3Var2 != null) {
                    al2 al2Var2 = (al2) cb3Var2;
                    xk2 xk2Var = al2Var2.p0;
                    al2Var2.N1(l);
                    al2Var = al2Var2;
                    if (xk2Var != f53Var2) {
                        uj3 uj3Var = al2Var2.h0;
                        al2Var = al2Var2;
                        if (uj3Var != null) {
                            ((vt1) uj3Var).c();
                            al2Var = al2Var2;
                        }
                    }
                } else {
                    al2 al2Var3 = new al2(gl2Var, l);
                    f53Var2.d1(al2Var3);
                    al2Var = al2Var3;
                }
                cb3Var.K = al2Var;
                al2Var.J = cb3Var;
                cb3Var = al2Var;
            } else {
                f53Var2.d1(cb3Var);
            }
            f53Var2 = f53Var2.s;
        }
        gl2 u = gl2Var.u();
        cb3Var.K = u != null ? u.T.c : null;
        this.d = cb3Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        f53 f53Var = this.f;
        tr4 tr4Var = this.e;
        if (f53Var != tr4Var) {
            while (true) {
                if (f53Var == null || f53Var == tr4Var) {
                    break;
                }
                sb.append(String.valueOf(f53Var));
                if (f53Var.t == tr4Var) {
                    sb.append("]");
                    break;
                }
                sb.append(",");
                f53Var = f53Var.t;
            }
        } else {
            sb.append("]");
        }
        return sb.toString();
    }
}
