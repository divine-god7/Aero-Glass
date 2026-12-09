package defpackage;

import android.app.Activity;
import android.content.ContextWrapper;
import android.graphics.Insets;
import android.os.Build;
import android.os.CancellationSignal;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsAnimationController;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class i52 {
    public final View a;
    public k44 b;
    public CancellationSignal c;
    public float d;
    public boolean e;

    public i52(View view) {
        view.getClass();
        this.a = view;
    }

    public final void a(boolean z) {
        Window window;
        boolean isFinished;
        boolean isCancelled;
        CancellationSignal cancellationSignal = this.c;
        if (cancellationSignal != null) {
            cancellationSignal.cancel();
        }
        Activity activity = null;
        this.c = null;
        k44 k44Var = this.b;
        this.b = null;
        if (k44Var != null) {
            tz5 tz5Var = (tz5) k44Var.o;
            isFinished = ((WindowInsetsAnimationController) tz5Var.p).isFinished();
            if (!isFinished) {
                isCancelled = ((WindowInsetsAnimationController) tz5Var.p).isCancelled();
                if (!isCancelled) {
                    ((WindowInsetsAnimationController) tz5Var.p).finish(z);
                    return;
                }
            }
        }
        View view = this.a;
        Object context = view.getContext();
        context.getClass();
        while (true) {
            if (!(context instanceof Activity)) {
                if (!(context instanceof ContextWrapper)) {
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
                context.getClass();
            } else {
                activity = (Activity) context;
                break;
            }
        }
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        m04 m04Var = new m04(view);
        int i = Build.VERSION.SDK_INT;
        tn4 kf5Var = i >= 35 ? new kf5(window, m04Var) : i >= 30 ? new jf5(window, m04Var) : new gf5(window, m04Var);
        if (z) {
            kf5Var.j(8);
        } else {
            kf5Var.c(8);
        }
    }

    public final void b(float f) {
        Insets hiddenStateInsets;
        Insets shownStateInsets;
        this.d = b33.x(f, 0.0f, 1.0f);
        k44 k44Var = this.b;
        if (k44Var == null) {
            return;
        }
        tz5 tz5Var = (tz5) k44Var.o;
        hiddenStateInsets = ((WindowInsetsAnimationController) tz5Var.p).getHiddenStateInsets();
        int i = v72.c(hiddenStateInsets).d;
        shownStateInsets = ((WindowInsetsAnimationController) tz5Var.p).getShownStateInsets();
        ((WindowInsetsAnimationController) tz5Var.p).setInsetsAndAlpha(v72.b(0, 0, 0, b33.W(((v72.c(shownStateInsets).d - i) * this.d) + i)).d(), 1.0f, this.d);
    }
}
