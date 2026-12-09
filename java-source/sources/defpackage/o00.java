package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o00 extends rq4 implements pg1 {
    public /* synthetic */ Object s;
    public final /* synthetic */ p00 t;
    public final /* synthetic */ cb3 u;
    public final /* synthetic */ v5 v;
    public final /* synthetic */ c w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o00(p00 p00Var, cb3 cb3Var, v5 v5Var, c cVar, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = p00Var;
        this.u = cb3Var;
        this.v = v5Var;
        this.w = cVar;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((o00) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        o00 o00Var = new o00(this.t, this.u, this.v, this.w, ne0Var);
        o00Var.s = obj;
        return o00Var;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        u42.R(obj);
        ai0 ai0Var = (ai0) this.s;
        p00 p00Var = this.t;
        kp0.M(ai0Var, null, new p((Object) p00Var, (Object) this.u, (Object) this.v, (ne0) null, (byte) 3), 3);
        return kp0.M(ai0Var, null, new n(p00Var, this.w, (ne0) null, (byte) 7), 3);
    }
}
