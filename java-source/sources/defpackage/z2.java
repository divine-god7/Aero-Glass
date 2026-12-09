package defpackage;

import android.app.Application;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class z2 implements qh1 {
    public volatile jn0 o;
    public final Object p = new Object();
    public final la0 q;
    public final x3 r;
    public se1 s;

    public z2(la0 la0Var) {
        this.q = la0Var;
        this.r = new x3(la0Var);
    }

    public final jn0 a() {
        String str;
        la0 la0Var = this.q;
        if (la0Var.getApplication() instanceof qh1) {
            ln0 ln0Var = (ln0) ((y2) n63.u(this.r, y2.class));
            return new jn0(ln0Var.a, ln0Var.b);
        }
        if (Application.class.equals(la0Var.getApplication().getClass())) {
            str = "Did you forget to specify your Application's class name in your manifest's <application />'s android:name attribute?";
        } else {
            str = "Found: " + la0Var.getApplication().getClass();
        }
        throw new IllegalStateException("Hilt Activity must be attached to an @HiltAndroidApp Application. ".concat(str));
    }

    public final void b() {
        x3 x3Var = this.r;
        la0 la0Var = x3Var.o;
        t3 t3Var = new t3(x3Var.p, (byte) 0);
        h85 g = la0Var.g();
        nk0 g2 = wn4.g(la0Var);
        g2.getClass();
        y8 y8Var = new y8(g, t3Var, g2);
        o60 a = fz3.a(v3.class);
        String b = a.b();
        if (b == null) {
            kp.q("Local and anonymous classes can not be ViewModels");
            return;
        }
        se1 se1Var = ((v3) y8Var.f(a, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(b))).c;
        this.s = se1Var;
        if (((p73) se1Var.p) == null) {
            nk0 f = this.q.f();
            if (se1Var.o) {
                se1Var.p = (p73) f;
            } else {
                kp.w("setExtras should only be called for an Activity that extends ComponentActivity");
            }
        }
    }

    @Override // defpackage.qh1
    public final Object d() {
        if (this.o == null) {
            synchronized (this.p) {
                try {
                    if (this.o == null) {
                        this.o = a();
                    }
                } finally {
                }
            }
        }
        return this.o;
    }
}
