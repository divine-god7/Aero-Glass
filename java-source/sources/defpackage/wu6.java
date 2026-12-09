package defpackage;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class wu6 {
    public static float a(EdgeEffect edgeEffect, float f, float f2, tu0 tu0Var) {
        float f3 = e21.a;
        double b = tu0Var.b() * 386.0878f * 160.0f * 0.84f;
        double d = e21.a * b;
        if (((float) (Math.exp((e21.b / e21.c) * Math.log((Math.abs(f) * 0.35f) / d)) * d)) > c(edgeEffect) * f2) {
            return 0.0f;
        }
        d(edgeEffect, b33.W(f));
        return f;
    }

    public static EdgeEffect b(Context context) {
        return Build.VERSION.SDK_INT >= 31 ? i7.a(context) : new zs1(context);
    }

    public static float c(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return i7.d(edgeEffect);
        }
        return 0.0f;
    }

    public static void d(EdgeEffect edgeEffect, int i) {
        if (Build.VERSION.SDK_INT >= 31) {
            edgeEffect.onAbsorb(i);
        } else if (edgeEffect.isFinished()) {
            edgeEffect.onAbsorb(i);
        }
    }

    public static float e(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return i7.f(edgeEffect, f, f2);
        }
        edgeEffect.onPull(f, f2);
        return f;
    }

    public static void f(EdgeEffect edgeEffect, float f) {
        if (!(edgeEffect instanceof zs1)) {
            edgeEffect.onRelease();
            return;
        }
        zs1 zs1Var = (zs1) edgeEffect;
        float f2 = zs1Var.b + f;
        zs1Var.b = f2;
        if (Math.abs(f2) > zs1Var.a) {
            zs1Var.onRelease();
        }
    }
}
