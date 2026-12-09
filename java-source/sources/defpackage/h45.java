package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class h45 implements xo {
    public final Object o;
    public final ArrayList p = new ArrayList();
    public Object q;

    public h45(gl2 gl2Var) {
        this.o = gl2Var;
        this.q = gl2Var;
    }

    public final void a() {
        this.p.clear();
        this.q = this.o;
        ((gl2) this.o).Q();
    }

    @Override // defpackage.xo
    public final void b(int i, Object obj) {
        ((gl2) this.q).B(i, (gl2) obj);
    }

    @Override // defpackage.xo
    public final void c(Object obj) {
        this.p.add(this.q);
        this.q = obj;
    }

    @Override // defpackage.xo
    public final void e() {
        xy3 rectManager;
        n5 m16getAutofillManager;
        xy3 rectManager2;
        gl2 gl2Var = (gl2) this.q;
        wa3 wa3Var = gl2Var.T;
        if (!gl2Var.I()) {
            h72.a("onReuse is only expected on attached node");
        }
        y75 y75Var = gl2Var.C;
        if (y75Var != null) {
            y75Var.g();
        }
        ul2 ul2Var = gl2Var.V;
        if (ul2Var != null) {
            ul2Var.i(false);
        }
        gl2Var.H = false;
        if (gl2Var.e0) {
            gl2Var.e0 = false;
        } else {
            f53 f53Var = gl2Var.T.e;
            for (f53 f53Var2 = f53Var; f53Var2 != null; f53Var2 = f53Var2.s) {
                if (f53Var2.B) {
                    f53Var2.Z0();
                }
            }
            for (f53 f53Var3 = f53Var; f53Var3 != null; f53Var3 = f53Var3.s) {
                if (f53Var3.B) {
                    f53Var3.b1();
                }
            }
            while (f53Var != null) {
                if (f53Var.B) {
                    f53Var.V0();
                }
                f53Var = f53Var.s;
            }
        }
        int i = gl2Var.p;
        wj3 wj3Var = gl2Var.B;
        if (wj3Var != null && (rectManager2 = ((n6) wj3Var).getRectManager()) != null) {
            rectManager2.h(gl2Var);
        }
        gl2Var.p = va4.a.addAndGet(1);
        wj3 wj3Var2 = gl2Var.B;
        if (wj3Var2 != null) {
            n6 n6Var = (n6) wj3Var2;
            n6Var.getLayoutNodes().g(i);
            n6Var.getLayoutNodes().i(gl2Var.p, gl2Var);
        }
        for (f53 f53Var4 = wa3Var.f; f53Var4 != null; f53Var4 = f53Var4.t) {
            f53Var4.U0();
        }
        wa3Var.e();
        if (wa3Var.c(8)) {
            gl2Var.G();
        }
        gl2.X(gl2Var);
        wj3 wj3Var3 = gl2Var.B;
        if (wj3Var3 != null && (m16getAutofillManager = ((n6) wj3Var3).m16getAutofillManager()) != null) {
            n6 n6Var2 = m16getAutofillManager.q;
            f44 f44Var = m16getAutofillManager.o;
            t73 t73Var = m16getAutofillManager.v;
            if (t73Var.f(i)) {
                f44Var.w(n6Var2, i, false);
            }
            ta4 w = gl2Var.w();
            if (w != null && w.o.b(db4.q)) {
                t73Var.a(gl2Var.p);
                f44Var.w(n6Var2, gl2Var.p, true);
            }
        }
        wj3 wj3Var4 = gl2Var.B;
        if (wj3Var4 == null || (rectManager = ((n6) wj3Var4).getRectManager()) == null) {
            return;
        }
        rectManager.g(gl2Var);
    }

    @Override // defpackage.xo
    public final void f(int i, Object obj) {
    }

    @Override // defpackage.xo
    public final void g() {
        wj3 wj3Var = ((gl2) this.o).B;
        if (wj3Var != null) {
            ((n6) wj3Var).x();
        }
    }

    @Override // defpackage.xo
    public final void h(int i, int i2, int i3) {
        ((gl2) this.q).M(i, i2, i3);
    }

    @Override // defpackage.xo
    public final Object i() {
        return this.q;
    }

    @Override // defpackage.xo
    public final void j(int i, int i2) {
        ((gl2) this.q).R(i, i2);
    }

    @Override // defpackage.xo
    public final void m() {
        this.q = this.p.remove(r0.size() - 1);
    }
}
