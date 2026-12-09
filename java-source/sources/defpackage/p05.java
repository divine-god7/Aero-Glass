package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class p05 extends rq4 implements pg1 {
    public final /* synthetic */ i05 A;
    public boolean s;
    public final /* synthetic */ yy0 t;
    public final /* synthetic */ float u;
    public final /* synthetic */ dm3 v;
    public final /* synthetic */ float w;
    public final /* synthetic */ float x;
    public final /* synthetic */ w83 y;
    public final /* synthetic */ d84 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p05(float f, float f2, float f3, ne0 ne0Var, yy0 yy0Var, w83 w83Var, dm3 dm3Var, d84 d84Var, i05 i05Var) {
        super(2, ne0Var);
        this.t = yy0Var;
        this.u = f;
        this.v = dm3Var;
        this.w = f2;
        this.x = f3;
        this.y = w83Var;
        this.z = d84Var;
        this.A = i05Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((p05) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new p05(this.u, this.w, this.x, ne0Var, this.t, this.y, this.v, this.z, this.A);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z = this.s;
        if (!z) {
            u42.R(obj);
            yy0 yy0Var = this.t;
            po0 W = o35.W(new j05(yy0Var, (byte) 1));
            float f = this.u;
            dm3 dm3Var = this.v;
            ha1 z2 = w70.z(new o05(W, f, dm3Var, this.w, this.x, this.y));
            k05 k05Var = new k05(this.u, this.w, this.x, null, yy0Var, this.y, dm3Var, this.z, this.A);
            this.s = true;
            Object n = x92.n(z2, k05Var, this);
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
