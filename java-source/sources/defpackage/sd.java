package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class sd implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ y75 p;
    public final /* synthetic */ gl2 q;

    public /* synthetic */ sd(y75 y75Var, gl2 gl2Var, byte b) {
        this.o = b;
        this.p = y75Var;
        this.q = gl2Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        WindowInsets b;
        byte b2 = this.o;
        t45 t45Var = t45.a;
        gl2 gl2Var = this.q;
        y75 y75Var = this.p;
        switch (b2) {
            case u42.s /* 0 */:
                ec.e(y75Var, gl2Var);
                ((n6) y75Var.q).R = true;
                int[] iArr = y75Var.B;
                int i = iArr[0];
                int i2 = iArr[1];
                View view = y75Var.p;
                view.getLocationOnScreen(iArr);
                long j = y75Var.C;
                long S = ((ok2) obj).S();
                y75Var.C = S;
                ff5 ff5Var = y75Var.D;
                if (ff5Var != null && ((i != iArr[0] || i2 != iArr[1] || !b92.a(j, S)) && (b = y75Var.e(ff5Var).b()) != null)) {
                    view.dispatchApplyWindowInsets(b);
                    break;
                }
                break;
            case 1:
                View view2 = y75Var.p;
                wj3 wj3Var = (wj3) obj;
                n6 n6Var = wj3Var instanceof n6 ? (n6) wj3Var : null;
                if (n6Var != null) {
                    n6Var.getAndroidViewsHandler$ui().getHolderToLayoutNode().put(y75Var, gl2Var);
                    n6Var.getAndroidViewsHandler$ui().addView(y75Var);
                    n6Var.getAndroidViewsHandler$ui().getLayoutNodeToHolder().put(gl2Var, y75Var);
                    y75Var.setImportantForAccessibility(1);
                    v75.a(y75Var, new h6(n6Var, gl2Var, n6Var));
                }
                if (view2.getParent() != y75Var) {
                    y75Var.addView(view2);
                    break;
                }
                break;
            default:
                ec.e(y75Var, gl2Var);
                break;
        }
        return t45Var;
    }
}
