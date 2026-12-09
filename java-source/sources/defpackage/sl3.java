package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class sl3 extends rq4 implements pg1 {
    public boolean s;
    public final /* synthetic */ tl3 t;
    public final /* synthetic */ int u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sl3(tl3 tl3Var, int i, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = tl3Var;
        this.u = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((sl3) r((ne0) obj2, (a84) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new sl3(this.t, this.u, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z = this.s;
        tl3 tl3Var = this.t;
        if (!z) {
            u42.R(obj);
            this.s = true;
            Object i = tl3Var.i(this);
            bi0 bi0Var = bi0.o;
            if (i == bi0Var) {
                return bi0Var;
            }
        } else {
            if (!z) {
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            u42.R(obj);
        }
        tl3Var.t(tl3Var.j(this.u), 0.0f, true);
        return t45.a;
    }
}
