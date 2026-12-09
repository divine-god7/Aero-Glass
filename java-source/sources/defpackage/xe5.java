package defpackage;

import android.view.WindowInsets;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class xe5 extends we5 {
    public v72 t;
    public v72 u;
    public v72 v;

    public xe5(ff5 ff5Var, WindowInsets windowInsets) {
        super(ff5Var, windowInsets);
        this.t = null;
        this.u = null;
        this.v = null;
    }

    @Override // defpackage.cf5
    public v72 k() {
        v72 v72Var = this.u;
        if (v72Var != null) {
            return v72Var;
        }
        v72 c = v72.c(this.c.getMandatorySystemGestureInsets());
        this.u = c;
        return c;
    }

    @Override // defpackage.cf5
    public v72 m() {
        v72 v72Var = this.t;
        if (v72Var != null) {
            return v72Var;
        }
        v72 c = v72.c(this.c.getSystemGestureInsets());
        this.t = c;
        return c;
    }

    @Override // defpackage.cf5
    public v72 o() {
        v72 v72Var = this.v;
        if (v72Var != null) {
            return v72Var;
        }
        v72 c = v72.c(this.c.getTappableElementInsets());
        this.v = c;
        return c;
    }

    @Override // defpackage.ue5, defpackage.cf5
    public ff5 r(int i, int i2, int i3, int i4) {
        return ff5.c(this.c.inset(i, i2, i3, i4), null);
    }

    public xe5(ff5 ff5Var, xe5 xe5Var) {
        super(ff5Var, xe5Var);
        this.t = null;
        this.u = null;
        this.v = null;
    }
}
