package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ua3 {
    public f53 a;
    public int b;
    public h83 c;
    public h83 d;
    public boolean e;
    public final /* synthetic */ wa3 f;

    public ua3(wa3 wa3Var, f53 f53Var, int i, h83 h83Var, h83 h83Var2, boolean z) {
        this.f = wa3Var;
        this.a = f53Var;
        this.b = i;
        this.c = h83Var;
        this.d = h83Var2;
        this.e = z;
    }

    public final boolean a(int i, int i2) {
        e53 e53Var = (e53) this.c.g(this.b + i);
        e53 e53Var2 = (e53) this.d.g(this.b + i2);
        return x92.j(e53Var, e53Var2) || e53Var.getClass() == e53Var2.getClass();
    }

    public final void b(h83 h83Var) {
        this.d = h83Var;
    }

    public final void c(h83 h83Var) {
        this.c = h83Var;
    }

    public final void d(f53 f53Var) {
        this.a = f53Var;
    }

    public final void e(int i) {
        this.b = i;
    }

    public final void f(boolean z) {
        this.e = z;
    }
}
