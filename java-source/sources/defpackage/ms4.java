package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ms4 {
    public final t67 a = new t67();

    public ms4(tz5 tz5Var) {
        tz5Var.v(new y37(this));
    }

    public final boolean a(Exception exc) {
        t67 t67Var = this.a;
        t67Var.getClass();
        o35.u(exc, "Exception must not be null");
        synchronized (t67Var.a) {
            try {
                if (t67Var.c) {
                    return false;
                }
                t67Var.c = true;
                t67Var.f = exc;
                t67Var.b.b(t67Var);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Object obj) {
        this.a.m(obj);
    }

    public ms4() {
    }
}
