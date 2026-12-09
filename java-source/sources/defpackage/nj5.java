package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nj5 extends rq4 implements pg1 {
    public final /* synthetic */ w83 A;
    public final /* synthetic */ w83 B;
    public final /* synthetic */ int s;
    public final /* synthetic */ int t;
    public final /* synthetic */ jk5 u;
    public final /* synthetic */ w83 v;
    public final /* synthetic */ w83 w;
    public final /* synthetic */ w83 x;
    public final /* synthetic */ w83 y;
    public final /* synthetic */ w83 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nj5(int i, int i2, jk5 jk5Var, w83 w83Var, w83 w83Var2, w83 w83Var3, w83 w83Var4, w83 w83Var5, w83 w83Var6, w83 w83Var7, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = i;
        this.t = i2;
        this.u = jk5Var;
        this.v = w83Var;
        this.w = w83Var2;
        this.x = w83Var3;
        this.y = w83Var4;
        this.z = w83Var5;
        this.A = w83Var6;
        this.B = w83Var7;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        nj5 nj5Var = (nj5) r((ne0) obj2, (ai0) obj);
        t45 t45Var = t45.a;
        nj5Var.t(t45Var);
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new nj5(this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, ne0Var);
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
        this.u.X();
        lm4 lm4Var = tj5.a;
        this.v.setValue(null);
        tj5.k(this.w);
        Boolean bool = Boolean.FALSE;
        this.x.setValue(bool);
        this.y.setValue(null);
        tj5.h(this.z, false);
        this.A.setValue(bool);
        tj5.f(this.B, true);
        return t45Var;
    }
}
