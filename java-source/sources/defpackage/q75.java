package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class q75 {
    public static void a(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(2131296452);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    public static void b(View view, yc3 yc3Var) {
        p75 p75Var = yc3Var != null ? new p75(view, yc3Var) : null;
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(2131296443, p75Var);
        }
        if (view.getTag(2131296442) != null) {
            return;
        }
        if (p75Var != null) {
            view.setOnApplyWindowInsetsListener(p75Var);
        } else {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(2131296452));
        }
    }
}
