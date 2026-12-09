package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class iv4 implements xr3 {
    public final View a;
    public final sk b;
    public final u5 c;
    public boolean d;
    public bg1 e;
    public bg1 f;
    public bv4 g;
    public j52 h;
    public final ArrayList i;
    public final yl2 j;
    public Rect k;
    public final yk0 l;
    public final z83 m;
    public pc n;

    public iv4(View view, n6 n6Var, u5 u5Var) {
        sk skVar = new sk();
        skVar.o = view;
        e9 e9Var = new e9(skVar, (byte) 10);
        kp2 kp2Var = kp2.p;
        skVar.p = e44.K(kp2Var, e9Var);
        skVar.q = new m04(view);
        this.a = view;
        this.b = skVar;
        this.c = u5Var;
        this.e = new n64((byte) 26);
        this.f = new n64((byte) 27);
        this.g = new bv4(4, aw4.b, "");
        this.h = j52.g;
        this.i = new ArrayList();
        this.j = e44.K(kp2Var, new cp4(this, (byte) 2));
        this.l = new yk0(n6Var, skVar);
        this.m = new z83(new hv4[16]);
    }

    @Override // defpackage.xr3
    public final void a(bv4 bv4Var, kx3 kx3Var, qv4 qv4Var, ya yaVar, vy3 vy3Var, vy3 vy3Var2) {
        yk0 yk0Var = this.l;
        synchronized (yk0Var.c) {
            try {
                yk0Var.j = bv4Var;
                yk0Var.l = kx3Var;
                yk0Var.k = qv4Var;
                yk0Var.m = yaVar;
                yk0Var.n = vy3Var;
                yk0Var.o = vy3Var2;
                if (!yk0Var.e) {
                    if (yk0Var.d) {
                    }
                }
                yk0Var.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.xr3
    public final void b() {
        i(hv4.o);
    }

    @Override // defpackage.xr3
    public final void c(bv4 bv4Var, bv4 bv4Var2) {
        boolean z = (aw4.b(this.g.b, bv4Var2.b) && x92.j(this.g.c, bv4Var2.c)) ? false : true;
        this.g = bv4Var2;
        int size = this.i.size();
        for (int i = 0; i < size; i++) {
            py3 py3Var = (py3) ((WeakReference) this.i.get(i)).get();
            if (py3Var != null) {
                py3Var.d(bv4Var2);
            }
        }
        yk0 yk0Var = this.l;
        synchronized (yk0Var.c) {
            yk0Var.j = null;
            yk0Var.l = null;
            yk0Var.k = null;
            yk0Var.m = xa.r;
            yk0Var.n = null;
            yk0Var.o = null;
        }
        if (x92.j(bv4Var, bv4Var2)) {
            if (z) {
                sk skVar = this.b;
                int f = aw4.f(bv4Var2.b);
                int e = aw4.e(bv4Var2.b);
                aw4 aw4Var = this.g.c;
                int f2 = aw4Var != null ? aw4.f(aw4Var.a) : -1;
                aw4 aw4Var2 = this.g.c;
                ((InputMethodManager) ((yl2) skVar.p).getValue()).updateSelection((View) skVar.o, f, e, f2, aw4Var2 != null ? aw4.e(aw4Var2.a) : -1);
                return;
            }
            return;
        }
        if (bv4Var != null && (!x92.j(bv4Var.a.p, bv4Var2.a.p) || (aw4.b(bv4Var.b, bv4Var2.b) && !x92.j(bv4Var.c, bv4Var2.c)))) {
            sk skVar2 = this.b;
            ((InputMethodManager) ((yl2) skVar2.p).getValue()).restartInput((View) skVar2.o);
            return;
        }
        int size2 = this.i.size();
        for (int i2 = 0; i2 < size2; i2++) {
            py3 py3Var2 = (py3) ((WeakReference) this.i.get(i2)).get();
            if (py3Var2 != null) {
                py3Var2.e(this.g, this.b);
            }
        }
    }

    @Override // defpackage.xr3
    public final void d() {
        i(hv4.q);
    }

    @Override // defpackage.xr3
    public final void e() {
        i(hv4.r);
    }

    @Override // defpackage.xr3
    public final void f() {
        this.d = false;
        this.e = new c84((byte) 29);
        this.f = new gv4((byte) 0);
        this.k = null;
        i(hv4.p);
    }

    @Override // defpackage.xr3
    public final void g(vy3 vy3Var) {
        Rect rect;
        this.k = new Rect(b33.W(vy3Var.a), b33.W(vy3Var.b), b33.W(vy3Var.c), b33.W(vy3Var.d));
        if (!this.i.isEmpty() || (rect = this.k) == null) {
            return;
        }
        this.a.requestRectangleOnScreen(new Rect(rect));
    }

    @Override // defpackage.xr3
    public final void h(bv4 bv4Var, j52 j52Var, cy2 cy2Var, yg0 yg0Var) {
        this.d = true;
        this.g = bv4Var;
        this.h = j52Var;
        this.e = cy2Var;
        this.f = yg0Var;
        i(hv4.o);
    }

    public final void i(hv4 hv4Var) {
        this.m.b(hv4Var);
        if (this.n == null) {
            pc pcVar = new pc(this, (byte) 8);
            this.c.execute(pcVar);
            this.n = pcVar;
        }
    }
}
