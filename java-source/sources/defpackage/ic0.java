package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ic0 implements di3, ph0 {
    public static final c53 p = new c53(14);
    public final ih1 o;

    public ic0(ih1 ih1Var) {
        this.o = ih1Var;
    }

    @Override // defpackage.di3
    public final List c(Integer num) {
        return this.o.I();
    }

    @Override // defpackage.di3
    public final boolean d() {
        return this.o.C;
    }

    @Override // defpackage.ph0
    public final qh0 getKey() {
        return p;
    }

    @Override // defpackage.rh0
    public final /* bridge */ rh0 l(rh0 rh0Var) {
        return w70.Z(this, rh0Var);
    }

    @Override // defpackage.rh0
    public final /* bridge */ ph0 q(qh0 qh0Var) {
        return w70.C(this, qh0Var);
    }

    @Override // defpackage.rh0
    public final Object t(pg1 pg1Var, Object obj) {
        return pg1Var.f(obj, this);
    }

    @Override // defpackage.rh0
    public final /* bridge */ rh0 x(qh0 qh0Var) {
        return w70.V(this, qh0Var);
    }
}
