package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xh5 extends rq4 implements pg1 {
    public final /* synthetic */ float s;
    public final /* synthetic */ float t;
    public final /* synthetic */ w83 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh5(float f, float f2, w83 w83Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = f;
        this.t = f2;
        this.u = w83Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        xh5 xh5Var = (xh5) r((ne0) obj2, (ai0) obj);
        t45 t45Var = t45.a;
        xh5Var.t(t45Var);
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new xh5(this.s, this.t, this.u, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        u42.R(obj);
        float f = this.s;
        if (ey0.a(f, 0.0f) > 0) {
            float f2 = this.t;
            if (ey0.a(f2, 0.0f) > 0) {
                lm4 lm4Var = li5.a;
                ((bg1) this.u.getValue()).k(new r40(f, f2));
            }
        }
        return t45.a;
    }
}
