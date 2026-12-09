package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class yu6 {
    public static final void a(la0 la0Var, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i < 35) {
            Window window = la0Var.getWindow();
            if (i >= 35) {
                g2.c(window);
            } else if (i >= 30) {
                ww0.c(window);
            } else {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1792);
            }
        }
        if (i >= 30) {
            Window window2 = la0Var.getWindow();
            WindowManager.LayoutParams attributes = la0Var.getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 3;
            window2.setAttributes(attributes);
        }
        la0Var.getWindow().setNavigationBarContrastEnforced(false);
        Window window3 = la0Var.getWindow();
        m04 m04Var = new m04(la0Var.getWindow().getDecorView());
        int i2 = Build.VERSION.SDK_INT;
        tn4 kf5Var = i2 >= 35 ? new kf5(window3, m04Var) : i2 >= 30 ? new jf5(window3, m04Var) : new gf5(window3, m04Var);
        kf5Var.h(z);
        kf5Var.g(z);
    }
}
