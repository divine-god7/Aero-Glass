package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class p9 implements xr3 {
    public pp2 a;
    public zm4 b;
    public wp2 c;
    public bg4 d;

    @Override // defpackage.xr3
    public final void a(bv4 bv4Var, kx3 kx3Var, qv4 qv4Var, ya yaVar, vy3 vy3Var, vy3 vy3Var2) {
        wp2 wp2Var = this.c;
        if (wp2Var != null) {
            qp2 qp2Var = wp2Var.m;
            synchronized (qp2Var.c) {
                try {
                    qp2Var.j = bv4Var;
                    qp2Var.l = kx3Var;
                    qp2Var.k = qv4Var;
                    qp2Var.m = vy3Var;
                    qp2Var.n = vy3Var2;
                    if (!qp2Var.e) {
                        if (qp2Var.d) {
                        }
                    }
                    qp2Var.a();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.xr3
    public final void b() {
        j(null);
    }

    @Override // defpackage.xr3
    public final void c(bv4 bv4Var, bv4 bv4Var2) {
        wp2 wp2Var = this.c;
        if (wp2Var != null) {
            boolean z = (aw4.b(wp2Var.h.b, bv4Var2.b) && x92.j(wp2Var.h.c, bv4Var2.c)) ? false : true;
            wp2Var.h = bv4Var2;
            int size = wp2Var.j.size();
            for (int i = 0; i < size; i++) {
                qy3 qy3Var = (qy3) ((WeakReference) wp2Var.j.get(i)).get();
                if (qy3Var != null) {
                    qy3Var.g = bv4Var2;
                }
            }
            qp2 qp2Var = wp2Var.m;
            synchronized (qp2Var.c) {
                qp2Var.j = null;
                qp2Var.l = null;
                qp2Var.k = null;
                qp2Var.m = null;
                qp2Var.n = null;
            }
            if (x92.j(bv4Var, bv4Var2)) {
                if (z) {
                    q72 q72Var = wp2Var.b;
                    int f = aw4.f(bv4Var2.b);
                    int e = aw4.e(bv4Var2.b);
                    aw4 aw4Var = wp2Var.h.c;
                    int f2 = aw4Var != null ? aw4.f(aw4Var.a) : -1;
                    aw4 aw4Var2 = wp2Var.h.c;
                    q72Var.i().updateSelection((View) q72Var.p, f, e, f2, aw4Var2 != null ? aw4.e(aw4Var2.a) : -1);
                    return;
                }
                return;
            }
            if (bv4Var != null && (!x92.j(bv4Var.a.p, bv4Var2.a.p) || (aw4.b(bv4Var.b, bv4Var2.b) && !x92.j(bv4Var.c, bv4Var2.c)))) {
                q72 q72Var2 = wp2Var.b;
                q72Var2.i().restartInput((View) q72Var2.p);
                return;
            }
            int size2 = wp2Var.j.size();
            for (int i2 = 0; i2 < size2; i2++) {
                qy3 qy3Var2 = (qy3) ((WeakReference) wp2Var.j.get(i2)).get();
                if (qy3Var2 != null) {
                    bv4 bv4Var3 = wp2Var.h;
                    q72 q72Var3 = wp2Var.b;
                    if (qy3Var2.k) {
                        qy3Var2.g = bv4Var3;
                        if (qy3Var2.i) {
                            q72Var3.i().updateExtractedText((View) q72Var3.p, qy3Var2.h, f16.a(bv4Var3));
                        }
                        aw4 aw4Var3 = bv4Var3.c;
                        long j = bv4Var3.b;
                        int f3 = aw4Var3 != null ? aw4.f(aw4Var3.a) : -1;
                        aw4 aw4Var4 = bv4Var3.c;
                        q72Var3.i().updateSelection((View) q72Var3.p, aw4.f(j), aw4.e(j), f3, aw4Var4 != null ? aw4.e(aw4Var4.a) : -1);
                    }
                }
            }
        }
    }

    @Override // defpackage.xr3
    public final void d() {
        yj4 yj4Var;
        pp2 pp2Var = this.a;
        if (pp2Var == null || (yj4Var = (yj4) x92.s(pp2Var, qc0.q)) == null) {
            return;
        }
        ((qr0) yj4Var).b();
    }

    @Override // defpackage.xr3
    public final void e() {
        yj4 yj4Var;
        pp2 pp2Var = this.a;
        if (pp2Var == null || (yj4Var = (yj4) x92.s(pp2Var, qc0.q)) == null) {
            return;
        }
        ((qr0) yj4Var).a();
    }

    @Override // defpackage.xr3
    public final void f() {
        zm4 zm4Var = this.b;
        if (zm4Var != null) {
            zm4Var.e(null);
        }
        this.b = null;
        u83 i = i();
        if (i != null) {
            bg4 bg4Var = (bg4) i;
            synchronized (bg4Var) {
                bg4Var.v(bg4Var.p() + bg4Var.y, bg4Var.x, bg4Var.p() + bg4Var.y, bg4Var.p() + bg4Var.y + bg4Var.z);
            }
        }
    }

    @Override // defpackage.xr3
    public final void g(vy3 vy3Var) {
        Rect rect;
        wp2 wp2Var = this.c;
        if (wp2Var != null) {
            wp2Var.l = new Rect(b33.W(vy3Var.a), b33.W(vy3Var.b), b33.W(vy3Var.c), b33.W(vy3Var.d));
            if (!wp2Var.j.isEmpty() || (rect = wp2Var.l) == null) {
                return;
            }
            wp2Var.a.requestRectangleOnScreen(new Rect(rect));
        }
    }

    @Override // defpackage.xr3
    public final void h(bv4 bv4Var, j52 j52Var, cy2 cy2Var, yg0 yg0Var) {
        j(new l9((Object) bv4Var, (Object) this, (Object) j52Var, (Object) cy2Var, (Object) yg0Var, (byte) 0));
    }

    public final u83 i() {
        bg4 bg4Var = this.d;
        if (bg4Var != null) {
            return bg4Var;
        }
        if (!yo4.a) {
            return null;
        }
        bg4 f = x92.f(0, 2, b10.q);
        this.d = f;
        return f;
    }

    public final void j(l9 l9Var) {
        pp2 pp2Var = this.a;
        if (pp2Var == null) {
            return;
        }
        this.b = pp2Var.B ? kp0.M(pp2Var.S0(), null, new gy1((Object) pp2Var, (Object) new o9(l9Var, this, pp2Var, r4, (byte) 0), (ne0) r4, (byte) 10), 1) : null;
    }

    public final void k(pp2 pp2Var) {
        pp2 pp2Var2 = this.a;
        if (pp2Var2 != pp2Var) {
            k72.c("Expected textInputModifierNode to be " + pp2Var + " but was " + pp2Var2);
        }
        this.a = null;
    }
}
