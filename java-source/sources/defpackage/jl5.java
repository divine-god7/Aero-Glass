package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class jl5 implements ec0, zq2 {
    public final n6 o;
    public final kc0 p;
    public boolean q;
    public er2 r;
    public ab0 s = d7.b;

    public jl5(n6 n6Var, kc0 kc0Var) {
        this.o = n6Var;
        this.p = kc0Var;
    }

    public final void a() {
        if (!this.q) {
            this.q = true;
            n6 n6Var = this.o;
            n6Var.getView().setTag(2131296478, null);
            er2 er2Var = this.r;
            if (er2Var != null) {
                er2Var.f(this);
            }
            this.r = null;
            hx0 hx0Var = n6Var.u;
            if (hx0Var != null) {
                hx0Var.p.a();
            }
            n6Var.u = null;
        }
        this.p.p();
    }

    public final void b(pg1 pg1Var) {
        this.o.setOnReadyForComposition(new v4(this, (ab0) pg1Var, (byte) 21));
    }

    @Override // defpackage.zq2
    public final void l(br2 br2Var, qq2 qq2Var) {
        if (qq2Var == qq2.ON_DESTROY) {
            a();
        } else {
            if (qq2Var != qq2.ON_CREATE || this.q) {
                return;
            }
            b(this.s);
        }
    }
}
