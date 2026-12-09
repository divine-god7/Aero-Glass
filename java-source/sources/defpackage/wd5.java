package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wd5 extends rq4 implements pg1 {
    public final /* synthetic */ yd5 s;
    public final /* synthetic */ fd5 t;
    public final /* synthetic */ int u;
    public final /* synthetic */ int v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd5(yd5 yd5Var, fd5 fd5Var, int i, int i2, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = yd5Var;
        this.t = fd5Var;
        this.u = i;
        this.v = i2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((wd5) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new wd5(this.s, this.t, this.u, this.v, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        u42.R(obj);
        return this.s.a.c(this.t, this.u, this.v);
    }
}
