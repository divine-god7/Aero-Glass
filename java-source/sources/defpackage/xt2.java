package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class xt2 {
    public static final t11 a = new t11(new zw1((byte) 8), (byte) 0);

    public static gd3 a(ih1 ih1Var) {
        gd3 gd3Var = (gd3) ih1Var.j(a);
        Object obj = null;
        if (gd3Var == null) {
            ih1Var.d0(1208426157);
            View view = (View) ih1Var.j(e7.f);
            view.getClass();
            while (true) {
                if (view == null) {
                    gd3Var = null;
                    break;
                }
                Object tag = view.getTag(2131296471);
                gd3 gd3Var2 = tag instanceof gd3 ? (gd3) tag : null;
                if (gd3Var2 != null) {
                    gd3Var = gd3Var2;
                    break;
                }
                Object b = ho4.b(view);
                view = b instanceof View ? (View) b : null;
            }
        } else {
            ih1Var.d0(1208423708);
        }
        ih1Var.q(false);
        if (gd3Var != null) {
            ih1Var.d0(1208423789);
            ih1Var.q(false);
            return gd3Var;
        }
        ih1Var.d0(1208428160);
        Context context = (Context) ih1Var.j(e7.b);
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                break;
            }
            if (context instanceof gd3) {
                obj = context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        gd3 gd3Var3 = (gd3) obj;
        ih1Var.q(false);
        return gd3Var3;
    }
}
