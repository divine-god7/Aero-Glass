package defpackage;

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class u8 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ u8(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.o) {
            case u42.s /* 0 */:
                v8 v8Var = (v8) this.p;
                Context context = view.getContext();
                if (!v8Var.c) {
                    context.getApplicationContext().registerComponentCallbacks(v8Var.d);
                    v8Var.c = true;
                    break;
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                v8 v8Var = (v8) obj;
                Context context = view.getContext();
                if (v8Var.c) {
                    context.getApplicationContext().unregisterComponentCallbacks(v8Var.d);
                    v8Var.c = false;
                    break;
                }
                break;
            case 1:
                a0 a0Var = (a0) obj;
                for (Object obj2 : qm6.a(a0Var)) {
                    if (obj2 instanceof View) {
                        View view2 = (View) obj2;
                        view2.getClass();
                        Object tag = view2.getTag(2131296375);
                        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                        if (bool != null ? bool.booleanValue() : false) {
                            break;
                        }
                    }
                }
                a0Var.d();
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((zm4) obj).e(null);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
