package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ie5 extends le5 {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final g61 f = new g61();
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public ie5(int i, Interpolator interpolator, long j) {
        super(i, interpolator, j);
    }

    public static void f(me5 me5Var, View view) {
        q70 j = j(view);
        if (j != null) {
            j.e(me5Var);
            if (j.o == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                f(me5Var, viewGroup.getChildAt(i));
            }
        }
    }

    public static void g(View view, me5 me5Var, ff5 ff5Var, boolean z) {
        q70 j = j(view);
        if (j != null) {
            j.p = ff5Var;
            if (!z) {
                j.f();
                z = j.o == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                g(viewGroup.getChildAt(i), me5Var, ff5Var, z);
            }
        }
    }

    public static void h(View view, ff5 ff5Var, List list) {
        q70 j = j(view);
        if (j != null) {
            ff5Var = j.g(ff5Var, list);
            if (j.o == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                h(viewGroup.getChildAt(i), ff5Var, list);
            }
        }
    }

    public static void i(View view, me5 me5Var, q72 q72Var) {
        q70 j = j(view);
        if (j != null) {
            j.h(me5Var, q72Var);
            if (j.o == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                i(viewGroup.getChildAt(i), me5Var, q72Var);
            }
        }
    }

    public static q70 j(View view) {
        Object tag = view.getTag(2131296452);
        if (tag instanceof he5) {
            return ((he5) tag).a;
        }
        return null;
    }

    public static void k(View view, q70 q70Var) {
        View.OnApplyWindowInsetsListener he5Var = q70Var != null ? new he5(view, q70Var) : null;
        view.setTag(2131296452, he5Var);
        if (view.getTag(2131296442) == null && view.getTag(2131296443) == null) {
            view.setOnApplyWindowInsetsListener(he5Var);
        }
    }
}
