package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kg3 extends rq4 implements pg1 {
    public final /* synthetic */ int s;
    public final /* synthetic */ int t;
    public final /* synthetic */ w83 u;
    public final /* synthetic */ w83 v;
    public final /* synthetic */ w83 w;
    public final /* synthetic */ w83 x;
    public final /* synthetic */ w83 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg3(int i, int i2, w83 w83Var, w83 w83Var2, w83 w83Var3, w83 w83Var4, w83 w83Var5, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = i;
        this.t = i2;
        this.u = w83Var;
        this.v = w83Var2;
        this.w = w83Var3;
        this.x = w83Var4;
        this.y = w83Var5;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        kg3 kg3Var = (kg3) r((ne0) obj2, (ai0) obj);
        t45 t45Var = t45.a;
        kg3Var.t(t45Var);
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new kg3(this.s, this.t, this.u, this.v, this.w, this.x, this.y, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        u42.R(obj);
        int i = this.s;
        int i2 = this.t;
        t45 t45Var = t45.a;
        if (i == i2) {
            return t45Var;
        }
        ng3.f(this.u, this.v, this.w);
        this.x.setValue(hd1.r);
        this.y.setValue(Boolean.TRUE);
        return t45Var;
    }
}
