package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fe5 extends AnimatorListenerAdapter {
    public final /* synthetic */ me5 a;
    public final /* synthetic */ View b;

    public fe5(me5 me5Var, View view) {
        this.a = me5Var;
        this.b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        me5 me5Var = this.a;
        me5Var.a.e(1.0f);
        ie5.f(me5Var, this.b);
    }
}
