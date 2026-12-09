package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ai5 extends rq4 implements pg1 {
    public boolean s;
    public final /* synthetic */ tl3 t;
    public final /* synthetic */ int u;
    public final /* synthetic */ w83 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai5(tl3 tl3Var, int i, w83 w83Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = tl3Var;
        this.u = i;
        this.v = w83Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((ai5) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new ai5(this.t, this.u, this.v, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z = this.s;
        if (!z) {
            u42.R(obj);
            po0 W = o35.W(new dh5(this.t, this.u));
            es1 es1Var = new es1(this.v, (byte) 4);
            this.s = true;
            Object b = W.b(es1Var, this);
            bi0 bi0Var = bi0.o;
            if (b == bi0Var) {
                return bi0Var;
            }
        } else {
            if (!z) {
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            u42.R(obj);
        }
        return t45.a;
    }
}
