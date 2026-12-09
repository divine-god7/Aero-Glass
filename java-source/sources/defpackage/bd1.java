package defpackage;

import android.view.View;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bd1 extends f53 implements pc1 {
    @Override // defpackage.pc1
    public final void g0(nc1 nc1Var) {
        View a = cx6.a(this);
        nc1Var.c(this.o.B && cx6.a(this).hasFocusable());
        View findFocus = a.findFocus();
        if (findFocus != null) {
            nc1Var.d(hc1.a(findFocus, a));
        }
    }
}
