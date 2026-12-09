package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class r75 {
    public static ff5 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        ff5 c = ff5.c(rootWindowInsets, null);
        cf5 cf5Var = c.a;
        cf5Var.y(c);
        View rootView = view.getRootView();
        cf5Var.d(rootView);
        cf5Var.p(rootView);
        cf5Var.q();
        return c;
    }
}
