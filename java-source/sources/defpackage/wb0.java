package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class wb0 {
    public final View a;
    public boolean b;
    public fc0 c;
    public br2 d;
    public i64 e;
    public i85 f;
    public final g52 g;
    public final w14 h;
    public final Configuration i;
    public final w83 j;
    public final za6 k;
    public final od l;
    public final f44 m;
    public final b70 n;
    public final nd1 o;
    public final w83 p;
    public final vu1 q;
    public final qd r;
    public final il2 s;
    public final mp2 t;
    public final e40 u;
    public int v;
    public final e9 w;
    public wb x;
    public final vb0 y;

    public wb0(wb0 wb0Var, View view, fc0 fc0Var, br2 br2Var, i64 i64Var, i85 i85Var) {
        g52 g52Var;
        Configuration configuration;
        w83 x;
        za6 za6Var;
        od odVar;
        f44 f44Var;
        b70 r5Var;
        nd1 g70Var;
        w83 tm3Var;
        qd qdVar;
        boolean j = x92.j(wb0Var != null ? wb0Var.a.getContext() : null, view.getContext());
        this.a = view;
        this.c = fc0Var;
        this.d = br2Var;
        this.e = i64Var;
        this.f = i85Var;
        if (j) {
            wb0Var.getClass();
            g52Var = wb0Var.g;
        } else {
            g52Var = new g52();
        }
        this.g = g52Var;
        this.h = wb0Var != null ? wb0Var.h : new w14();
        if (j) {
            wb0Var.getClass();
            configuration = wb0Var.i;
        } else {
            configuration = new Configuration(view.getContext().getResources().getConfiguration());
        }
        this.i = configuration;
        if (j) {
            wb0Var.getClass();
            x = wb0Var.j;
        } else {
            x = ux5.x(new Configuration(configuration));
        }
        this.j = x;
        if (j) {
            wb0Var.getClass();
            za6Var = wb0Var.k;
        } else {
            Context context = view.getContext();
            za6Var = new za6((byte) 10);
            Object systemService = context.getSystemService("accessibility");
            systemService.getClass();
        }
        this.k = za6Var;
        if (j) {
            wb0Var.getClass();
            odVar = wb0Var.l;
        } else {
            odVar = new od(view.getContext());
        }
        this.l = odVar;
        if (j) {
            wb0Var.getClass();
            f44Var = wb0Var.m;
        } else {
            f44Var = new f44((Object) view.getContext(), (byte) 1);
        }
        this.m = f44Var;
        if (j) {
            wb0Var.getClass();
            r5Var = wb0Var.n;
        } else {
            r5Var = new r5(f44Var);
        }
        this.n = r5Var;
        if (j) {
            wb0Var.getClass();
            g70Var = wb0Var.o;
        } else {
            view.getContext();
            g70Var = new g70((byte) 11);
        }
        this.o = g70Var;
        if (j) {
            wb0Var.getClass();
            tm3Var = wb0Var.p;
        } else {
            tm3Var = new tm3(d7.j(view.getContext()), za6.t);
        }
        this.p = tm3Var;
        this.q = view == (wb0Var != null ? wb0Var.a : null) ? wb0Var.q : new hr3(view);
        if (j) {
            wb0Var.getClass();
            qdVar = wb0Var.r;
        } else {
            qdVar = new qd(ViewConfiguration.get(view.getContext()));
        }
        this.r = qdVar;
        this.s = wb0Var != null ? wb0Var.s : new il2();
        this.t = new mp2();
        this.u = wb0Var != null ? wb0Var.u : new e40();
        this.w = new e9(this, (byte) 4);
        this.y = new vb0(this);
    }

    public final void a(n6 n6Var, ab0 ab0Var, ih1 ih1Var, int i) {
        ih1Var.e0(123858079);
        int i2 = (ih1Var.h(n6Var) ? 4 : 2) | i | (ih1Var.h(ab0Var) ? 32 : 16) | (ih1Var.h(this) ? 256 : 128);
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            Object tag = n6Var.getTag(2131296374);
            Set set = null;
            Set set2 = (!(tag instanceof Set) || ((tag instanceof uc2) && !(tag instanceof yc2))) ? null : (Set) tag;
            if (set2 == null) {
                Object parent = n6Var.getParent();
                View view = parent instanceof View ? (View) parent : null;
                Object tag2 = view != null ? view.getTag(2131296374) : null;
                if ((tag2 instanceof Set) && (!(tag2 instanceof uc2) || (tag2 instanceof yc2))) {
                    set = (Set) tag2;
                }
            } else {
                set = set2;
            }
            if (set != null) {
                set.add(ih1Var.y());
                ih1Var.q = true;
                ih1Var.C = true;
                ih1Var.c.d();
                ih1Var.H.d();
                fi4 fi4Var = ih1Var.I;
                ci4 ci4Var = fi4Var.a;
                fi4Var.e = ci4Var.x;
                fi4Var.f = ci4Var.y;
            }
            boolean f = ih1Var.f(n6Var.getView());
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (f || P == g70Var) {
                P = new j85(n6Var.getView());
                ih1Var.m0(P);
            }
            j85 j85Var = (j85) P;
            yw3 a = vt2.a.a(d());
            ww3 ww3Var = au2.a;
            g();
            i64 i64Var = this.e;
            i64Var.getClass();
            yw3 a2 = ww3Var.a(i64Var);
            yw3 a3 = e7.d.a(this.g);
            yw3 a4 = e7.e.a(this.h);
            t11 t11Var = qc0.v;
            boolean h = ih1Var.h(this);
            Object P2 = ih1Var.P();
            byte b = 3;
            if (h || P2 == g70Var) {
                P2 = new e6(this, b);
                ih1Var.m0(P2);
            }
            yw3 c = t11Var.c((bg1) P2);
            yw3 a5 = e7.b.a(n6Var.getContext());
            yw3 a6 = f82.a.a(set);
            yw3 a7 = e7.a.a(n6Var.getConfiguration());
            t11 t11Var2 = y54.a;
            boolean h2 = ih1Var.h(n6Var);
            Object P3 = ih1Var.P();
            if (h2 || P3 == g70Var) {
                P3 = new a6(n6Var, (byte) 2);
                ih1Var.m0(P3);
            }
            yw3 c2 = t11Var2.c((bg1) P3);
            yw3 a8 = e7.f.a(n6Var.getView());
            t11 t11Var3 = qc0.x;
            boolean h3 = ih1Var.h(n6Var);
            Object P4 = ih1Var.P();
            if (h3 || P4 == g70Var) {
                P4 = new a6(n6Var, (byte) 3);
                ih1Var.m0(P4);
            }
            b33.b(new yw3[]{a, a2, a3, a4, c, a5, a6, a7, c2, a8, t11Var3.c((bg1) P4), qc0.t.a(n6Var.getViewConfiguration()), h22.a.a(j85Var)}, d7.I(1317454175, new ub0(n6Var, this, ab0Var), ih1Var), ih1Var, 56);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new ub0(this, n6Var, ab0Var, i);
        }
    }

    public final void b() {
        int i = this.v - 1;
        this.v = i;
        if (i < 0) {
            Log.e("ComposeViewContext", "View count has dropped below 0");
            i = 0;
            this.v = 0;
        }
        if (i == 0) {
            View view = this.a;
            Context context = view.getContext();
            vb0 vb0Var = this.y;
            context.unregisterComponentCallbacks(vb0Var);
            mp2 mp2Var = this.t;
            if (mp2Var.b == null) {
                mp2Var.a = null;
            }
            view.getViewTreeObserver().removeOnWindowFocusChangeListener(vb0Var);
        }
    }

    public final fc0 c() {
        g();
        fc0 fc0Var = this.c;
        fc0Var.getClass();
        return fc0Var;
    }

    public final br2 d() {
        g();
        br2 br2Var = this.d;
        br2Var.getClass();
        return br2Var;
    }

    public final void e() {
        int i = this.v + 1;
        this.v = i;
        if (i == 1) {
            View view = this.a;
            Context context = view.getContext();
            vb0 vb0Var = this.y;
            context.registerComponentCallbacks(vb0Var);
            f(view.getResources().getConfiguration());
            boolean hasWindowFocus = view.hasWindowFocus();
            mp2 mp2Var = this.t;
            mp2Var.c.setValue(Boolean.valueOf(hasWindowFocus));
            tm3 tm3Var = mp2Var.b;
            e9 e9Var = this.w;
            if (tm3Var == null) {
                mp2Var.a = e9Var;
            }
            if (tm3Var != null) {
                tm3Var.setValue(e9Var.a());
            }
            view.getViewTreeObserver().addOnWindowFocusChangeListener(vb0Var);
        }
    }

    public final void f(Configuration configuration) {
        int updateFrom = this.i.updateFrom(configuration);
        if (updateFrom != 0) {
            Iterator it = this.g.a.entrySet().iterator();
            while (it.hasNext()) {
                e52 e52Var = (e52) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                if (e52Var == null || Configuration.needNewResources(updateFrom, e52Var.a())) {
                    it.remove();
                }
            }
            this.j.setValue(new Configuration(configuration));
            w14 w14Var = this.h;
            synchronized (w14Var) {
                w14Var.a.c();
            }
            if ((268435456 & updateFrom) != 0) {
                this.p.setValue(d7.j(this.a.getContext()));
            }
            if ((805248384 & updateFrom) != 0) {
                mp2 mp2Var = this.t;
                e9 e9Var = this.w;
                tm3 tm3Var = mp2Var.b;
                if (tm3Var != null) {
                    tm3Var.setValue(e9Var.a());
                }
            }
        }
    }

    public final void g() {
        if (this.b) {
            return;
        }
        this.b = true;
        fc0 fc0Var = this.c;
        View view = this.a;
        if (fc0Var == null) {
            fc0 a = cg5.a(view);
            if (a == null) {
                Object parent = view.getParent();
                while (a == null && (parent instanceof View)) {
                    View view2 = (View) parent;
                    a = cg5.a(view2);
                    parent = ho4.b(view2);
                }
            }
            if (a == null) {
                a = cg5.b(view);
            }
            this.c = a;
        }
        if (this.d == null) {
            br2 b = lo4.b(view);
            if (b == null) {
                kp.w("Composed into a View which doesn't propagate ViewTreeLifecycleOwner!");
                return;
            }
            this.d = b;
        }
        if (this.e == null) {
            i64 b2 = aq4.b(view);
            if (b2 == null) {
                kp.w("Composed into a View which doesn't propagate ViewTreeSavedStateRegistryOwner!");
                return;
            }
            this.e = b2;
        }
        if (this.f == null) {
            this.f = w55.d(view);
        }
    }
}
