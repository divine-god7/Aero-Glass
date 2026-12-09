package defpackage;

import android.content.Context;
import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hj3 implements br2, i64 {
    public final WindowManager o;
    public final er2 p;
    public final f44 q;
    public final qi3 r;
    public final WindowManager.LayoutParams s;
    public boolean t;

    public hj3(Context context, WindowManager windowManager, int i, final ui3 ui3Var, si3 si3Var, ab0 ab0Var, int i2) {
        int i3 = (i2 & 8) != 0 ? -1 : 0;
        ui3Var = (i2 & 64) != 0 ? null : ui3Var;
        si3Var = (i2 & 128) != 0 ? null : si3Var;
        this.o = windowManager;
        this.p = new er2(this, true);
        this.q = new f44(new h64(this, new e9(this, (byte) 26)));
        qi3 qi3Var = new qi3(context);
        qi3Var.o = si3Var;
        qi3Var.setFocusable(si3Var != null);
        qi3Var.setFocusableInTouchMode(si3Var != null);
        qi3Var.setMinimumHeight(1);
        qi3Var.setTag(2131296469, this);
        qi3Var.setTag(2131296472, this);
        tb0 tb0Var = new tb0(context);
        tb0Var.setContent(ab0Var);
        qi3Var.addView(tb0Var);
        if (ui3Var != null && Build.VERSION.SDK_INT >= 30) {
            qi3Var.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: gj3
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    int statusBars;
                    boolean isVisible;
                    Insets insetsIgnoringVisibility;
                    view.getClass();
                    windowInsets.getClass();
                    statusBars = WindowInsets.Type.statusBars();
                    isVisible = windowInsets.isVisible(statusBars);
                    insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(statusBars);
                    bg1.this.k(insetsIgnoringVisibility.top <= 0 ? zw.q : isVisible ? zw.o : zw.p);
                    return windowInsets;
                }
            });
        }
        this.r = qi3Var;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i3, i, 2032, 792, -3);
        layoutParams.gravity = 48;
        layoutParams.y = 0;
        if (Build.VERSION.SDK_INT >= 30) {
            layoutParams.layoutInDisplayCutoutMode = 3;
        }
        this.s = layoutParams;
    }

    public final void a(int i) {
        int blurBehindRadius;
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (i < 0) {
            i = 0;
        }
        WindowManager.LayoutParams layoutParams = this.s;
        int i2 = layoutParams.flags;
        int i3 = i > 0 ? i2 | 4 : i2 & (-5);
        if (i3 == i2) {
            blurBehindRadius = layoutParams.getBlurBehindRadius();
            if (blurBehindRadius == i) {
                return;
            }
        }
        layoutParams.flags = i3;
        layoutParams.setBlurBehindRadius(i);
        if (this.t) {
            try {
                this.o.updateViewLayout(this.r, layoutParams);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // defpackage.i64
    public final f44 c() {
        return (f44) this.q.q;
    }

    public final void d() {
        if (this.t) {
            er2 er2Var = this.p;
            er2Var.c("setCurrentState");
            er2Var.e(rq2.o);
            try {
                this.o.removeView(this.r);
            } catch (Throwable unused) {
            }
            this.t = false;
        }
    }

    public final void e(boolean z) {
        WindowManager.LayoutParams layoutParams = this.s;
        int i = layoutParams.flags;
        int i2 = z ? i & (-25) : i | 24;
        if (i2 == i) {
            return;
        }
        layoutParams.flags = i2;
        boolean z2 = this.t;
        qi3 qi3Var = this.r;
        if (z2) {
            try {
                this.o.updateViewLayout(qi3Var, layoutParams);
            } catch (Throwable unused) {
            }
        }
        if (z) {
            qi3Var.requestFocus();
        }
    }

    public final void f(int i, int i2, int i3, int i4) {
        WindowManager.LayoutParams layoutParams = this.s;
        if (layoutParams.width == i && layoutParams.height == i2 && layoutParams.gravity == i3 && layoutParams.y == i4) {
            return;
        }
        layoutParams.width = i;
        layoutParams.height = i2;
        layoutParams.gravity = i3;
        layoutParams.y = i4;
        if (this.t) {
            try {
                this.o.updateViewLayout(this.r, layoutParams);
            } catch (Throwable unused) {
            }
        }
    }

    public final void g(boolean z) {
        int i;
        int i2;
        WindowManager.LayoutParams layoutParams = this.s;
        if (z) {
            i = layoutParams.flags;
            i2 = i & (-17);
        } else {
            i = layoutParams.flags;
            i2 = i | 16;
        }
        if (i2 == i) {
            return;
        }
        layoutParams.flags = i2;
        if (this.t) {
            try {
                this.o.updateViewLayout(this.r, layoutParams);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // defpackage.br2
    public final er2 h() {
        return this.p;
    }
}
