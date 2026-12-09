package defpackage;

import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class if5 implements WindowInsetsAnimationControlListener {
    public k44 a = null;
    public final /* synthetic */ k44 b;

    public if5(k44 k44Var) {
        this.b = k44Var;
    }

    public final void onCancelled(WindowInsetsAnimationController windowInsetsAnimationController) {
        i52 i52Var = (i52) this.b.o;
        i52Var.b = null;
        i52Var.c = null;
    }

    public final void onFinished(WindowInsetsAnimationController windowInsetsAnimationController) {
        this.a.getClass();
        ((i52) this.b.o).b = null;
    }

    public final void onReady(WindowInsetsAnimationController windowInsetsAnimationController, int i) {
        k44 k44Var = new k44();
        k44Var.o = new tz5(windowInsetsAnimationController, (byte) 16);
        this.a = k44Var;
        i52 i52Var = (i52) this.b.o;
        i52Var.c = null;
        i52Var.b = k44Var;
        i52Var.b(i52Var.d);
    }
}
