package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class o65 extends am3 {
    public final tm3 e = ux5.x(new rh4(0));
    public final tm3 f = ux5.x(Boolean.FALSE);
    public final j65 g;
    public final tm3 h;
    public float i;
    public d80 j;

    public o65(eu1 eu1Var) {
        j65 j65Var = new j65(eu1Var);
        j65Var.f = new cp4(this, (byte) 4);
        this.g = j65Var;
        this.h = new tm3(t45.a, c53.y);
        this.i = 1.0f;
    }

    @Override // defpackage.am3
    public final void a(float f) {
        this.i = f;
    }

    @Override // defpackage.am3
    public final void b(d80 d80Var) {
        this.j = d80Var;
    }

    @Override // defpackage.am3
    public final long e() {
        return ((rh4) this.e.getValue()).a;
    }

    @Override // defpackage.am3
    public final void f(h01 h01Var) {
        d80 d80Var = this.j;
        j65 j65Var = this.g;
        if (d80Var == null) {
            d80Var = (d80) j65Var.g.getValue();
        }
        if (((Boolean) this.f.getValue()).booleanValue() && h01Var.getLayoutDirection() == pk2.p) {
            long o0 = h01Var.o0();
            sk L = h01Var.L();
            long t = L.t();
            L.i().o();
            try {
                ((m04) L.o).q(-1.0f, 1.0f, o0);
                j65Var.e(h01Var, this.i, d80Var);
            } finally {
                ru3.w(L, t);
            }
        } else {
            j65Var.e(h01Var, this.i, d80Var);
        }
        this.h.getValue();
    }
}
