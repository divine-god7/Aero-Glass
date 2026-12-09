package defpackage;

import android.R;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class ma0 {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    public static void a(la0 la0Var, ab0 ab0Var) {
        View childAt = ((ViewGroup) la0Var.getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        tb0 tb0Var = childAt instanceof tb0 ? (tb0) childAt : null;
        if (tb0Var != null) {
            tb0Var.setParentCompositionContext(null);
            tb0Var.setContent(ab0Var);
            return;
        }
        tb0 tb0Var2 = new tb0(la0Var);
        tb0Var2.setParentCompositionContext(null);
        tb0Var2.setContent(ab0Var);
        View decorView = la0Var.getWindow().getDecorView();
        if (lo4.b(decorView) == null) {
            decorView.setTag(2131296469, la0Var);
        }
        if (w55.d(decorView) == null) {
            decorView.setTag(2131296473, la0Var);
        }
        if (aq4.b(decorView) == null) {
            decorView.setTag(2131296472, la0Var);
        }
        la0Var.setContentView(tb0Var2, a);
    }
}
