package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class w74 extends rq4 implements pg1 {
    public /* synthetic */ Object s;
    public final /* synthetic */ bz3 t;
    public final /* synthetic */ float u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w74(bz3 bz3Var, float f, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = bz3Var;
        this.u = f;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        w74 w74Var = (w74) r((ne0) obj2, (a84) obj);
        t45 t45Var = t45.a;
        w74Var.t(t45Var);
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        w74 w74Var = new w74(this.t, this.u, ne0Var);
        w74Var.s = obj;
        return w74Var;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        u42.R(obj);
        this.t.o = ((a84) this.s).a(this.u);
        return t45.a;
    }
}
