package defpackage;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class af5 extends ze5 {
    public static final ff5 x;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        x = ff5.c(windowInsets, null);
    }

    public af5(ff5 ff5Var, WindowInsets windowInsets) {
        super(ff5Var, windowInsets);
    }

    @Override // defpackage.ye5, defpackage.ue5, defpackage.cf5
    public v72 i(int i) {
        Insets insets;
        insets = this.c.getInsets(ef5.a(i));
        return v72.c(insets);
    }

    @Override // defpackage.ye5, defpackage.ue5, defpackage.cf5
    public v72 j(int i) {
        Insets insetsIgnoringVisibility;
        insetsIgnoringVisibility = this.c.getInsetsIgnoringVisibility(ef5.a(i));
        return v72.c(insetsIgnoringVisibility);
    }

    @Override // defpackage.ye5, defpackage.ue5, defpackage.cf5
    public boolean u(int i) {
        boolean isVisible;
        isVisible = this.c.isVisible(ef5.a(i));
        return isVisible;
    }

    public af5(ff5 ff5Var, af5 af5Var) {
        super(ff5Var, af5Var);
    }

    @Override // defpackage.ue5, defpackage.cf5
    public void p(View view) {
    }
}
