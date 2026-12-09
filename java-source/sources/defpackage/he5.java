package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class he5 implements View.OnApplyWindowInsetsListener {
    public final q70 a;
    public ff5 b;

    public he5(View view, q70 q70Var) {
        ff5 ff5Var;
        this.a = q70Var;
        int i = v75.a;
        ff5 a = r75.a(view);
        if (a != null) {
            int i2 = Build.VERSION.SDK_INT;
            ff5Var = (i2 >= 36 ? new se5(a) : i2 >= 35 ? new re5(a) : i2 >= 34 ? new qe5(a) : i2 >= 31 ? new pe5(a) : i2 >= 30 ? new oe5(a) : new ne5(a)).b();
        } else {
            ff5Var = null;
        }
        this.b = ff5Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int[] iArr;
        boolean z;
        if (!view.isLaidOut()) {
            this.b = ff5.c(windowInsets, view);
            return view.getTag(2131296443) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }
        ff5 c = ff5.c(windowInsets, view);
        cf5 cf5Var = c.a;
        ff5 ff5Var = this.b;
        if (ff5Var == null) {
            int i = v75.a;
            ff5Var = r75.a(view);
            this.b = ff5Var;
        }
        if (ff5Var == null) {
            this.b = c;
            if (view.getTag(2131296443) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            q70 j = ie5.j(view);
            if (j == null || !Objects.equals((ff5) j.p, c)) {
                int[] iArr2 = new int[1];
                int[] iArr3 = new int[1];
                ff5 ff5Var2 = this.b;
                int i2 = 1;
                while (i2 <= 512) {
                    v72 i3 = cf5Var.i(i2);
                    v72 i4 = ff5Var2.a.i(i2);
                    int i5 = i3.a;
                    int i6 = i3.d;
                    int i7 = i3.c;
                    int i8 = i3.b;
                    int i9 = i4.a;
                    int i10 = i4.d;
                    int[] iArr4 = iArr2;
                    int i11 = i4.c;
                    int i12 = i4.b;
                    if (i5 > i9 || i8 > i12 || i7 > i11 || i6 > i10) {
                        iArr = iArr3;
                        z = true;
                    } else {
                        iArr = iArr3;
                        z = false;
                    }
                    if (z != (i5 < i9 || i8 < i12 || i7 < i11 || i6 < i10)) {
                        if (z) {
                            iArr4[0] = iArr4[0] | i2;
                        } else {
                            iArr[0] = iArr[0] | i2;
                        }
                    }
                    i2 <<= 1;
                    iArr2 = iArr4;
                    iArr3 = iArr;
                }
                int i13 = iArr2[0];
                int i14 = iArr3[0];
                int i15 = i13 | i14;
                if (i15 == 0) {
                    this.b = c;
                    if (view.getTag(2131296443) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                } else {
                    ff5 ff5Var3 = this.b;
                    me5 me5Var = new me5(i15, (i13 & 8) != 0 ? ie5.e : (i14 & 8) != 0 ? ie5.f : (i13 & 519) != 0 ? ie5.g : (i14 & 519) != 0 ? ie5.h : null, (i15 & 8) != 0 ? 160L : 250L);
                    me5Var.a.e(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(me5Var.a.b());
                    v72 i16 = cf5Var.i(i15);
                    v72 i17 = ff5Var3.a.i(i15);
                    int min = Math.min(i16.a, i17.a);
                    int i18 = i16.b;
                    int i19 = i17.b;
                    int min2 = Math.min(i18, i19);
                    int i20 = i16.c;
                    int i21 = i17.c;
                    int min3 = Math.min(i20, i21);
                    int i22 = i16.d;
                    int i23 = i17.d;
                    q72 q72Var = new q72((Object) v72.b(min, min2, min3, Math.min(i22, i23)), (Object) v72.b(Math.max(i16.a, i17.a), Math.max(i18, i19), Math.max(i20, i21), Math.max(i22, i23)), (byte) 27);
                    ie5.g(view, me5Var, c, false);
                    duration.addUpdateListener(new ee5(me5Var, c, ff5Var3, i15, view));
                    duration.addListener(new fe5(me5Var, view));
                    ge5 ge5Var = new ge5(view, me5Var, q72Var, duration, (byte) 0);
                    if (view != null) {
                        bg3 bg3Var = new bg3(view, ge5Var);
                        view.getViewTreeObserver().addOnPreDrawListener(bg3Var);
                        view.addOnAttachStateChangeListener(bg3Var);
                    } else {
                        kp.t("view == null");
                    }
                    this.b = c;
                    if (view.getTag(2131296443) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                }
            } else if (view.getTag(2131296443) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        }
        return windowInsets;
    }
}
