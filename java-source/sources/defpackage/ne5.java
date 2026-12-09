package defpackage;

import android.view.WindowInsets;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class ne5 extends te5 {
    public final WindowInsets.Builder e;

    public ne5(ff5 ff5Var) {
        super(ff5Var);
        WindowInsets b = ff5Var.b();
        this.e = b != null ? new WindowInsets.Builder(b) : new WindowInsets.Builder();
    }

    @Override // defpackage.te5
    public ff5 b() {
        a();
        ff5 c = ff5.c(this.e.build(), null);
        v72[] v72VarArr = this.b;
        cf5 cf5Var = c.a;
        cf5Var.w(v72VarArr);
        cf5Var.v(null);
        cf5Var.A(this.c);
        cf5Var.B(this.d);
        return c;
    }

    @Override // defpackage.te5
    public void f(v72 v72Var) {
        this.e.setMandatorySystemGestureInsets(v72Var.d());
    }

    @Override // defpackage.te5
    public void g(v72 v72Var) {
        this.e.setStableInsets(v72Var.d());
    }

    @Override // defpackage.te5
    public void h(v72 v72Var) {
        this.e.setSystemGestureInsets(v72Var.d());
    }

    @Override // defpackage.te5
    public void i(v72 v72Var) {
        this.e.setSystemWindowInsets(v72Var.d());
    }

    @Override // defpackage.te5
    public void j(v72 v72Var) {
        this.e.setTappableElementInsets(v72Var.d());
    }

    public ne5() {
        this.e = new WindowInsets.Builder();
    }
}
