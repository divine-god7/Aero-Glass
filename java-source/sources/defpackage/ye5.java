package defpackage;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class ye5 extends xe5 {
    public static final ff5 w;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        w = ff5.c(windowInsets, null);
    }

    public ye5(ff5 ff5Var, WindowInsets windowInsets) {
        super(ff5Var, windowInsets);
    }

    @Override // defpackage.ue5, defpackage.cf5
    public v72 i(int i) {
        Insets insets;
        insets = this.c.getInsets(df5.a(i));
        return v72.c(insets);
    }

    @Override // defpackage.ue5, defpackage.cf5
    public v72 j(int i) {
        Insets insetsIgnoringVisibility;
        insetsIgnoringVisibility = this.c.getInsetsIgnoringVisibility(df5.a(i));
        return v72.c(insetsIgnoringVisibility);
    }

    @Override // defpackage.ue5, defpackage.cf5
    public boolean u(int i) {
        boolean isVisible;
        isVisible = this.c.isVisible(df5.a(i));
        return isVisible;
    }

    public ye5(ff5 ff5Var, ye5 ye5Var) {
        super(ff5Var, ye5Var);
    }

    @Override // defpackage.ue5, defpackage.cf5
    public final void d(View view) {
    }
}
