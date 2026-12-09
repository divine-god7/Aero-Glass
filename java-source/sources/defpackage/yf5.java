package defpackage;

import android.view.View;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class yf5 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ View o;
    public final /* synthetic */ ly3 p;

    public yf5(View view, ly3 ly3Var) {
        this.o = view;
        this.p = ly3Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.o.removeOnAttachStateChangeListener(this);
        this.p.A();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
