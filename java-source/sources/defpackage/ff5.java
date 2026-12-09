package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ff5 {
    public static final ff5 b;
    public final cf5 a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = af5.x;
        } else if (i >= 30) {
            b = ye5.w;
        } else {
            b = cf5.b;
        }
    }

    public ff5(ff5 ff5Var) {
        if (ff5Var == null) {
            this.a = new cf5(this);
            return;
        }
        cf5 cf5Var = ff5Var.a;
        int i = Build.VERSION.SDK_INT;
        if (i >= 35 && (cf5Var instanceof bf5)) {
            this.a = new bf5(this, (bf5) cf5Var);
        } else if (i >= 34 && (cf5Var instanceof af5)) {
            this.a = new af5(this, (af5) cf5Var);
        } else if (i >= 31 && (cf5Var instanceof ze5)) {
            this.a = new ze5(this, (ze5) cf5Var);
        } else if (i >= 30 && (cf5Var instanceof ye5)) {
            this.a = new ye5(this, (ye5) cf5Var);
        } else if (cf5Var instanceof xe5) {
            this.a = new xe5(this, (xe5) cf5Var);
        } else if (cf5Var instanceof we5) {
            this.a = new we5(this, (we5) cf5Var);
        } else if (cf5Var instanceof ve5) {
            this.a = new ve5(this, (ve5) cf5Var);
        } else if (cf5Var instanceof ue5) {
            this.a = new ue5(this, (ue5) cf5Var);
        } else {
            this.a = new cf5(this);
        }
        cf5Var.e(this);
    }

    public static v72 a(v72 v72Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, v72Var.a - i);
        int max2 = Math.max(0, v72Var.b - i2);
        int max3 = Math.max(0, v72Var.c - i3);
        int max4 = Math.max(0, v72Var.d - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? v72Var : v72.b(max, max2, max3, max4);
    }

    public static ff5 c(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        ff5 ff5Var = new ff5(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            int i = v75.a;
            ff5 a = r75.a(view);
            cf5 cf5Var = ff5Var.a;
            cf5Var.y(a);
            View rootView = view.getRootView();
            cf5Var.d(rootView);
            cf5Var.p(rootView);
            cf5Var.q();
            cf5Var.z(view.getWindowSystemUiVisibility());
        }
        return ff5Var;
    }

    public final WindowInsets b() {
        cf5 cf5Var = this.a;
        if (cf5Var instanceof ue5) {
            return ((ue5) cf5Var).c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ff5) {
            return y33.a(this.a, ((ff5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        cf5 cf5Var = this.a;
        if (cf5Var == null) {
            return 0;
        }
        return cf5Var.hashCode();
    }

    public ff5(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.a = new bf5(this, windowInsets);
            return;
        }
        if (i >= 34) {
            this.a = new af5(this, windowInsets);
            return;
        }
        if (i >= 31) {
            this.a = new ze5(this, windowInsets);
        } else if (i >= 30) {
            this.a = new ye5(this, windowInsets);
        } else {
            this.a = new xe5(this, windowInsets);
        }
    }
}
