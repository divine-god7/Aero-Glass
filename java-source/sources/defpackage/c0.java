package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class c0 implements ph0 {
    public final qh0 o;

    public c0(qh0 qh0Var) {
        this.o = qh0Var;
    }

    @Override // defpackage.ph0
    public final qh0 getKey() {
        return this.o;
    }

    @Override // defpackage.rh0
    public final /* bridge */ rh0 l(rh0 rh0Var) {
        return w70.Z(this, rh0Var);
    }

    @Override // defpackage.rh0
    public /* bridge */ ph0 q(qh0 qh0Var) {
        return w70.C(this, qh0Var);
    }

    @Override // defpackage.rh0
    public final Object t(pg1 pg1Var, Object obj) {
        return pg1Var.f(obj, this);
    }

    @Override // defpackage.rh0
    public /* bridge */ rh0 x(qh0 qh0Var) {
        return w70.V(this, qh0Var);
    }
}
