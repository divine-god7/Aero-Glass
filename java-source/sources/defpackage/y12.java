package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class y12 extends rq4 implements pg1 {
    public boolean s;
    public final /* synthetic */ ha1 t;
    public final /* synthetic */ r12 u;
    public final /* synthetic */ la5 v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ float x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y12(ha1 ha1Var, r12 r12Var, la5 la5Var, boolean z, float f, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = ha1Var;
        this.u = r12Var;
        this.v = la5Var;
        this.w = z;
        this.x = f;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((y12) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new y12(this.t, this.u, this.v, this.w, this.x, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z = this.s;
        if (!z) {
            u42.R(obj);
            byte b = 0;
            nb1 nb1Var = new nb1(this.t, o35.W(new u12(this.u, b)), v12.v, b);
            x12 x12Var = new x12(this.u, this.v, this.w, this.x, null);
            this.s = true;
            Object n = x92.n(nb1Var, x12Var, this);
            bi0 bi0Var = bi0.o;
            if (n == bi0Var) {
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
