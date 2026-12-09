package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class kb2 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ View t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kb2(View view, Object obj, Object obj2, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.t = view;
        this.u = obj;
        this.v = obj2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                ((kb2) r(ne0Var, ai0Var)).t(t45Var);
                break;
            default:
                ((kb2) r(ne0Var, ai0Var)).t(t45Var);
                break;
        }
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new kb2(this.t, (n74) this.u, (w83) this.v, ne0Var, (byte) 0);
            default:
                return new kb2(this.t, (Boolean) this.u, (Boolean) this.v, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        Window window;
        byte b = this.s;
        Object obj2 = this.v;
        Object obj3 = this.u;
        View view = this.t;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                w83 w83Var = (w83) obj2;
                u42.R(obj);
                float f = eb2.a;
                float f2 = 32.335f * view.getResources().getDisplayMetrics().density;
                n74 n74Var = (n74) obj3;
                if (n74Var == null) {
                    WindowInsets rootWindowInsets = view.getRootWindowInsets();
                    if (rootWindowInsets != null) {
                        w83Var.setValue(nb2.d(rootWindowInsets.getDisplayCutout(), view.getWidth(), ff5.c(rootWindowInsets, view).a.i(1).b, f2, null));
                        break;
                    }
                } else {
                    w83Var.setValue(nb2.d(n74Var.a(), view.getWidth(), n74Var.b(), f2, new Integer(n74Var.b())));
                    break;
                }
                break;
            default:
                u42.R(obj);
                Context context = view.getContext();
                Activity activity = context instanceof Activity ? (Activity) context : null;
                if (activity != null && (window = activity.getWindow()) != null) {
                    m04 m04Var = new m04(view);
                    int i = Build.VERSION.SDK_INT;
                    tn4 kf5Var = i >= 35 ? new kf5(window, m04Var) : i >= 30 ? new jf5(window, m04Var) : new gf5(window, m04Var);
                    Boolean bool = (Boolean) obj3;
                    if (bool != null) {
                        kf5Var.h(bool.booleanValue());
                    }
                    Boolean bool2 = (Boolean) obj2;
                    if (bool2 != null) {
                        kf5Var.g(bool2.booleanValue());
                        break;
                    }
                }
                break;
        }
        return t45Var;
    }
}
