package defpackage;

import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class me5 {
    public le5 a;

    public me5(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new ke5(zj4.g(i, interpolator, j));
        } else {
            this.a = new ie5(i, interpolator, j);
        }
    }

    public static void a(View view, q70 q70Var) {
        if (Build.VERSION.SDK_INT >= 30) {
            view.setWindowInsetsAnimationCallback(q70Var != null ? new je5(q70Var) : null);
        } else {
            ie5.k(view, q70Var);
        }
    }
}
