package defpackage;

import android.graphics.Path;
import android.os.Build;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class lf5 {
    public static final WeakHashMap w = new WeakHashMap();
    public final me a;
    public final me b;
    public final me c;
    public final me d;
    public final me e;
    public final me f;
    public final me g;
    public final me h;
    public final me i;
    public final g65 j;
    public final tm3 k;
    public final q45 l;
    public final g65 m;
    public final g65 n;
    public final g65 o;
    public final g65 p;
    public final g65 q;
    public final g65 r;
    public final g65 s;
    public final boolean t;
    public int u;
    public final z72 v;

    public lf5(View view) {
        me meVar = new me(4, "captionBar");
        this.a = meVar;
        me meVar2 = new me(128, "displayCutout");
        this.b = meVar2;
        me meVar3 = new me(8, "ime");
        this.c = meVar3;
        me meVar4 = new me(32, "mandatorySystemGestures");
        this.d = meVar4;
        me meVar5 = new me(2, "navigationBars");
        this.e = meVar5;
        me meVar6 = new me(1, "statusBars");
        this.f = meVar6;
        me meVar7 = new me(519, "systemBars");
        this.g = meVar7;
        me meVar8 = new me(16, "systemGestures");
        this.h = meVar8;
        me meVar9 = new me(64, "tappableElement");
        this.i = meVar9;
        g65 g65Var = new g65(new e82(0, 0, 0, 0), "waterfall");
        this.j = g65Var;
        this.k = ux5.x(null);
        q45 q45Var = new q45(new q45(meVar7, meVar3), meVar2);
        this.l = q45Var;
        new q45(q45Var, new q45(new q45(new q45(meVar9, meVar4), meVar8), g65Var));
        this.m = wn4.l(4, "captionBarIgnoringVisibility");
        this.n = wn4.l(2, "navigationBarsIgnoringVisibility");
        this.o = wn4.l(1, "statusBarsIgnoringVisibility");
        this.p = wn4.l(519, "systemBarsIgnoringVisibility");
        this.q = wn4.l(64, "tappableElementIgnoringVisibility");
        this.r = new g65(new e82(0, 0, 0, 0), "imeAnimationTarget");
        this.s = new g65(new e82(0, 0, 0, 0), "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(2131296342) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.t = bool != null ? bool.booleanValue() : false;
        this.v = new z72(this);
        int i = v75.a;
        ff5 a = r75.a(view);
        if (a != null) {
            cf5 cf5Var = a.a;
            meVar.f(cf5Var.u(4));
            meVar2.f(cf5Var.u(128));
            meVar3.f(cf5Var.u(8));
            meVar4.f(cf5Var.u(32));
            meVar5.f(cf5Var.u(2));
            meVar6.f(cf5Var.u(1));
            meVar7.f(cf5Var.u(519));
            meVar8.f(cf5Var.u(16));
            meVar9.f(cf5Var.u(64));
        }
    }

    public static void b(lf5 lf5Var, ff5 ff5Var) {
        boolean z = false;
        lf5Var.a.g(ff5Var, 0);
        lf5Var.c.g(ff5Var, 0);
        lf5Var.b.g(ff5Var, 0);
        lf5Var.e.g(ff5Var, 0);
        lf5Var.f.g(ff5Var, 0);
        lf5Var.g.g(ff5Var, 0);
        lf5Var.h.g(ff5Var, 0);
        lf5Var.i.g(ff5Var, 0);
        lf5Var.d.g(ff5Var, 0);
        lf5Var.m.f(lo4.e(ff5Var.a.j(4)));
        lf5Var.n.f(lo4.e(ff5Var.a.j(2)));
        lf5Var.o.f(lo4.e(ff5Var.a.j(1)));
        lf5Var.p.f(lo4.e(ff5Var.a.j(519)));
        lf5Var.q.f(lo4.e(ff5Var.a.j(64)));
        xw0 h = ff5Var.a.h();
        lf5Var.j.f(lo4.e(h != null ? h.a() : v72.e));
        ha haVar = null;
        if (h != null) {
            Path c = Build.VERSION.SDK_INT >= 31 ? i7.c(h.a) : null;
            if (c != null) {
                haVar = new ha(c);
            }
        }
        lf5Var.k.setValue(haVar);
        synchronized (ej4.c) {
            r83 r83Var = ej4.j.h;
            if (r83Var != null) {
                if (r83Var.h()) {
                    z = true;
                }
            }
        }
        if (z) {
            ej4.c();
        }
    }

    public final void a(View view) {
        if (this.u == 0) {
            z72 z72Var = this.v;
            z72Var.r = false;
            z72Var.s = false;
            z72Var.t = null;
            int i = v75.a;
            q75.b(view, z72Var);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(z72Var);
            me5.a(view, z72Var);
        }
        this.u++;
    }
}
