package defpackage;

import android.view.WindowInsets;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class ve5 extends ue5 {
    public v72 s;

    public ve5(ff5 ff5Var, ve5 ve5Var) {
        super(ff5Var, ve5Var);
        this.s = null;
        this.s = ve5Var.s;
    }

    @Override // defpackage.cf5
    public ff5 b() {
        return ff5.c(this.c.consumeStableInsets(), null);
    }

    @Override // defpackage.cf5
    public ff5 c() {
        return ff5.c(this.c.consumeSystemWindowInsets(), null);
    }

    @Override // defpackage.cf5
    public final v72 l() {
        v72 v72Var = this.s;
        if (v72Var != null) {
            return v72Var;
        }
        WindowInsets windowInsets = this.c;
        v72 b = v72.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.s = b;
        return b;
    }

    @Override // defpackage.cf5
    public boolean s() {
        return this.c.isConsumed();
    }

    public ve5(ff5 ff5Var, WindowInsets windowInsets) {
        super(ff5Var, windowInsets);
        this.s = null;
    }
}
