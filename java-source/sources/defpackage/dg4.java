package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dg4 {
    public final tm3 a;
    public final tm3 b;
    public final fi c;
    public final long d;
    public long e;
    public float f;
    public float g;
    public long h;
    public long i;
    public b75 j;

    public dg4() {
        Boolean bool = Boolean.FALSE;
        this.a = ux5.x(bool);
        this.b = ux5.x(bool);
        this.c = new fi((byte) 3);
        this.d = q53.a();
        this.e = b80.k;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = o15.b;
        this.i = 0L;
    }

    public final boolean a() {
        return !(this.f == 1.0f);
    }

    public final boolean b() {
        return !(this.g == 1.0f);
    }

    public final boolean c() {
        return !t82.a(this.i, 0L);
    }

    public final boolean d() {
        return !g45.a(this.e, b80.k);
    }

    public final boolean e() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    public final boolean f() {
        return ((Boolean) this.a.getValue()).booleanValue();
    }

    public final void g(boolean z) {
        tm3 tm3Var = this.a;
        boolean booleanValue = ((Boolean) tm3Var.getValue()).booleanValue();
        tm3 tm3Var2 = this.b;
        if (booleanValue && !z) {
            tm3Var2.setValue(Boolean.TRUE);
        } else if (z) {
            tm3Var2.setValue(Boolean.FALSE);
        }
        tm3Var.setValue(Boolean.valueOf(z));
    }
}
