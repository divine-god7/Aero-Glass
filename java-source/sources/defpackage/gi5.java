package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gi5 extends rq4 implements pg1 {
    public boolean s;
    public final /* synthetic */ tl3 t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ pm3 v;
    public final /* synthetic */ w83 w;
    public final /* synthetic */ y61 x;
    public final /* synthetic */ w83 y;
    public final /* synthetic */ zz0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi5(tl3 tl3Var, boolean z, pm3 pm3Var, w83 w83Var, y61 y61Var, w83 w83Var2, zz0 zz0Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = tl3Var;
        this.u = z;
        this.v = pm3Var;
        this.w = w83Var;
        this.x = y61Var;
        this.y = w83Var2;
        this.z = zz0Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((gi5) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new gi5(this.t, this.u, this.v, this.w, this.x, this.y, this.z, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z = this.s;
        if (!z) {
            u42.R(obj);
            po0 W = o35.W(new hx2(this.t, this.u, this.v, this.w));
            qf qfVar = new qf(this.x, this.y, this.z);
            this.s = true;
            Object b = W.b(qfVar, this);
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
