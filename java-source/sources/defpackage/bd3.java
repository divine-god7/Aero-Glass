package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class bd3 implements OnBackAnimationCallback {
    public final /* synthetic */ zc3 a;

    public bd3(zc3 zc3Var) {
        this.a = zc3Var;
    }

    public final void onBackCancelled() {
        zc3 zc3Var = this.a;
        y8 y8Var = zc3Var.a;
        if (y8Var == null) {
            kp.w("This input is not added to any dispatcher.");
            return;
        }
        if (!zc3Var.b) {
            y8Var.d(zc3Var, null);
        }
        t93 t93Var = (t93) y8Var.d;
        if (zc3Var.equals(t93Var.h) && -1 == t93Var.g) {
            q93 q93Var = t93Var.f;
            if (q93Var == null) {
                q93Var = t93Var.c(-1);
            }
            t93Var.f = null;
            t93Var.g = 0;
            t93Var.h = null;
            if (q93Var != null) {
                q93Var.a();
            }
            t93Var.a.k(null, u93.l);
        }
        zc3Var.b = false;
    }

    public final void onBackInvoked() {
        this.a.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        o93 d = gj0.d(backEvent);
        zc3 zc3Var = this.a;
        y8 y8Var = zc3Var.a;
        if (y8Var == null) {
            kp.w("This input is not added to any dispatcher.");
            return;
        }
        if (zc3Var.b) {
            t93 t93Var = (t93) y8Var.d;
            if (zc3Var.equals(t93Var.h) && -1 == t93Var.g) {
                q93 q93Var = t93Var.f;
                if (q93Var == null) {
                    q93Var = t93Var.c(-1);
                }
                if (q93Var != null) {
                    q93Var.c(d);
                }
                t93Var.a.k(null, new v93(d));
            }
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        o93 d = gj0.d(backEvent);
        zc3 zc3Var = this.a;
        y8 y8Var = zc3Var.a;
        if (y8Var == null) {
            kp.w("This input is not added to any dispatcher.");
        } else {
            if (zc3Var.b) {
                return;
            }
            y8Var.d(zc3Var, d);
            zc3Var.b = true;
        }
    }
}
