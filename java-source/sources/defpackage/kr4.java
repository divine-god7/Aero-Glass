package defpackage;

import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class kr4 extends c82 {
    public bg1 F;
    public lf5 G;

    @Override // defpackage.x72, defpackage.f53
    public final void W0() {
        View U = b33.U(this);
        WeakHashMap weakHashMap = lf5.w;
        lf5 d = wn4.d(U);
        d.a(U);
        de5 de5Var = (de5) this.F.k(d);
        if (!x92.j(de5Var, this.E)) {
            this.E = de5Var;
            f1();
        }
        this.G = d;
        super.W0();
    }

    @Override // defpackage.x72, defpackage.f53
    public final void X0() {
        View U = b33.U(this);
        lf5 lf5Var = this.G;
        if (lf5Var != null) {
            int i = lf5Var.u - 1;
            lf5Var.u = i;
            if (i == 0) {
                int i2 = v75.a;
                q75.b(U, null);
                me5.a(U, null);
                U.removeOnAttachStateChangeListener(lf5Var.v);
            }
        }
        super.X0();
    }
}
