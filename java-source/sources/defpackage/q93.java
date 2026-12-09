package defpackage;

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class q93 {
    public e44 a;
    public boolean b;
    public y8 c;

    public abstract void b();

    public void d(o93 o93Var) {
        o93Var.getClass();
    }

    public final void e() {
        y8 y8Var = this.c;
        if (y8Var == null || !((LinkedHashSet) y8Var.b).remove(this)) {
            return;
        }
        t93 t93Var = (t93) y8Var.d;
        if (equals(t93Var.f)) {
            if (t93Var.g == -1) {
                a();
            }
            t93Var.f = null;
            t93Var.g = 0;
            t93Var.h = null;
        }
        t93Var.d.remove(this);
        t93Var.e.remove(this);
        this.c = null;
        t93Var.b();
    }

    public final void f(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
        y8 y8Var = this.c;
        if (y8Var != null) {
            ((t93) y8Var.d).b();
        }
    }

    public void a() {
    }

    public void c(o93 o93Var) {
    }
}
