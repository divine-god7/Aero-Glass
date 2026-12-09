package defpackage;

import android.os.Build;
import android.view.View;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class z72 extends q70 implements Runnable, yc3, View.OnAttachStateChangeListener {
    public final lf5 q;
    public boolean r;
    public boolean s;
    public ff5 t;

    public z72(lf5 lf5Var) {
        super(!lf5Var.t ? 1 : 0);
        this.q = lf5Var;
    }

    @Override // defpackage.yc3
    public final ff5 b(View view, ff5 ff5Var) {
        this.t = ff5Var;
        lf5 lf5Var = this.q;
        g65 g65Var = lf5Var.r;
        cf5 cf5Var = ff5Var.a;
        g65Var.f(lo4.e(cf5Var.i(8)));
        if (this.r) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.s) {
            lf5Var.s.f(lo4.e(cf5Var.i(8)));
            lf5.b(lf5Var, ff5Var);
        }
        return lf5Var.t ? ff5.b : ff5Var;
    }

    @Override // defpackage.q70
    public final void e(me5 me5Var) {
        this.r = false;
        this.s = false;
        ff5 ff5Var = this.t;
        if (me5Var.a.b() > 0 && ff5Var != null) {
            cf5 cf5Var = ff5Var.a;
            lf5 lf5Var = this.q;
            lf5Var.s.f(lo4.e(cf5Var.i(8)));
            lf5Var.r.f(lo4.e(cf5Var.i(8)));
            lf5.b(lf5Var, ff5Var);
        }
        this.t = null;
    }

    @Override // defpackage.q70
    public final void f() {
        this.r = true;
        this.s = true;
    }

    @Override // defpackage.q70
    public final ff5 g(ff5 ff5Var, List list) {
        lf5 lf5Var = this.q;
        lf5.b(lf5Var, ff5Var);
        return lf5Var.t ? ff5.b : ff5Var;
    }

    @Override // defpackage.q70
    public final q72 h(me5 me5Var, q72 q72Var) {
        this.r = false;
        return q72Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.r) {
            this.r = false;
            this.s = false;
            ff5 ff5Var = this.t;
            if (ff5Var != null) {
                lf5 lf5Var = this.q;
                lf5Var.s.f(lo4.e(ff5Var.a.i(8)));
                lf5.b(lf5Var, ff5Var);
                this.t = null;
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
