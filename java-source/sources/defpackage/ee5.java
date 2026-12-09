package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ee5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ me5 a;
    public final /* synthetic */ ff5 b;
    public final /* synthetic */ ff5 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public ee5(me5 me5Var, ff5 ff5Var, ff5 ff5Var2, int i, View view) {
        this.a = me5Var;
        this.b = ff5Var;
        this.c = ff5Var2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        me5 me5Var = this.a;
        le5 le5Var = me5Var.a;
        le5Var.e(animatedFraction);
        float c = le5Var.c();
        PathInterpolator pathInterpolator = ie5.e;
        int i = Build.VERSION.SDK_INT;
        ff5 ff5Var = this.b;
        te5 se5Var = i >= 36 ? new se5(ff5Var) : i >= 35 ? new re5(ff5Var) : i >= 34 ? new qe5(ff5Var) : i >= 31 ? new pe5(ff5Var) : i >= 30 ? new oe5(ff5Var) : new ne5(ff5Var);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            cf5 cf5Var = ff5Var.a;
            if (i3 == 0) {
                se5Var.d(i2, cf5Var.i(i2));
            } else {
                v72 i4 = cf5Var.i(i2);
                v72 i5 = this.c.a.i(i2);
                float f = 1.0f - c;
                se5Var.d(i2, ff5.a(i4, (int) (((i4.a - i5.a) * f) + 0.5d), (int) (((i4.b - i5.b) * f) + 0.5d), (int) (((i4.c - i5.c) * f) + 0.5d), (int) (((i4.d - i5.d) * f) + 0.5d)));
            }
        }
        ie5.h(this.e, se5Var.b(), Collections.singletonList(me5Var));
    }
}
