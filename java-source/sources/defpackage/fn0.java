package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class fn0 extends rq4 implements pg1 {
    public boolean s;
    public final /* synthetic */ c44 t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ bg1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn0(ne0 ne0Var, bg1 bg1Var, c44 c44Var, boolean z, boolean z2) {
        super(2, ne0Var);
        this.t = c44Var;
        this.u = z;
        this.v = z2;
        this.w = bg1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((fn0) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new fn0(ne0Var, this.w, this.t, this.u, this.v);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z = this.s;
        if (z) {
            if (z) {
                u42.R(obj);
                return obj;
            }
            kp.w("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        u42.R(obj);
        bg1 bg1Var = this.w;
        c44 c44Var = this.t;
        boolean z2 = this.v;
        boolean z3 = this.u;
        hn0 hn0Var = new hn0(null, bg1Var, c44Var, z2, z3);
        this.s = true;
        Object j = c44Var.j(z3, hn0Var, this);
        bi0 bi0Var = bi0.o;
        return j == bi0Var ? bi0Var : j;
    }
}
