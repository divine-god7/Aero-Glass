package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class s93 {
    public y8 a;
    public boolean b;

    public final void a() {
        y8 y8Var = this.a;
        if (y8Var == null) {
            kp.w("This input is not added to any dispatcher.");
            return;
        }
        if (!this.b) {
            y8Var.d(this, null);
        }
        t93 t93Var = (t93) y8Var.d;
        q3 q3Var = (q3) y8Var.a;
        if (equals(t93Var.h) && -1 == t93Var.g) {
            q93 q93Var = t93Var.f;
            if (q93Var == null) {
                q93Var = t93Var.c(-1);
            }
            t93Var.f = null;
            t93Var.g = 0;
            t93Var.h = null;
            if (q93Var == null) {
                ((fd3) q3Var.o).a.run();
            } else {
                q93Var.b();
            }
            t93Var.a.k(null, u93.l);
        }
        this.b = false;
    }

    public void b(boolean z) {
    }
}
