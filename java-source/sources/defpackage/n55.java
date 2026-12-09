package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class n55 implements ph0 {
    public final n55 o;
    public final ep0 p;

    public n55(n55 n55Var, ep0 ep0Var) {
        this.o = n55Var;
        this.p = ep0Var;
    }

    public final void a(ep0 ep0Var) {
        if (this.p == ep0Var) {
            kp.w("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        n55 n55Var = this.o;
        if (n55Var != null) {
            n55Var.a(ep0Var);
        }
    }

    @Override // defpackage.ph0
    public final qh0 getKey() {
        return y57.z;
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
