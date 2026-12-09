package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ey3 {
    public fy3 a;
    public int b;
    public dh1 c;
    public pg1 d;
    public int e;
    public d83 f;
    public q83 g;

    public ey3(fy3 fy3Var) {
        this.a = fy3Var;
    }

    public final boolean a() {
        if (this.a != null) {
            dh1 dh1Var = this.c;
            if (dh1Var != null ? dh1Var.a() : false) {
                return true;
            }
        }
        return false;
    }

    public final ja2 b(Object obj) {
        ja2 a;
        fy3 fy3Var = this.a;
        return (fy3Var == null || (a = fy3Var.a(this, obj)) == null) ? ja2.o : a;
    }

    public final void c() {
        fy3 fy3Var = this.a;
        if (fy3Var != null) {
            fy3Var.b();
        }
        this.a = null;
        this.f = null;
        this.g = null;
        this.d = null;
    }

    public final void d(boolean z) {
        int i = this.b;
        this.b = z ? i | 32 : i & (-33);
    }

    public final void e(pg1 pg1Var) {
        this.d = pg1Var;
    }
}
