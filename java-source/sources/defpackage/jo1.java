package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jo1 extends rq4 implements pg1 {
    public final /* synthetic */ String s;
    public final /* synthetic */ mj1 t;
    public final /* synthetic */ float u;
    public final /* synthetic */ float v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo1(String str, mj1 mj1Var, float f, float f2, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = str;
        this.t = mj1Var;
        this.u = f;
        this.v = f2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((jo1) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new jo1(this.s, this.t, this.u, this.v, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        u42.R(obj);
        return vz6.b(this.s, this.t, this.u, this.v);
    }
}
