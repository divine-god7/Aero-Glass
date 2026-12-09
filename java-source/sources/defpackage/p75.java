package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class p75 implements View.OnApplyWindowInsetsListener {
    public ff5 a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ yc3 c;

    public p75(View view, yc3 yc3Var) {
        this.b = view;
        this.c = yc3Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        ff5 c = ff5.c(windowInsets, view);
        int i = Build.VERSION.SDK_INT;
        yc3 yc3Var = this.c;
        if (i < 30) {
            q75.a(windowInsets, this.b);
            if (c.equals(this.a)) {
                return yc3Var.b(view, c).b();
            }
        }
        this.a = c;
        ff5 b = yc3Var.b(view, c);
        if (i >= 30) {
            return b.b();
        }
        int i2 = v75.a;
        view.requestApplyInsets();
        return b.b();
    }
}
