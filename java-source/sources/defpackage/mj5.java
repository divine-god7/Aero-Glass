package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mj5 extends rq4 implements pg1 {
    public final /* synthetic */ w83 A;
    public final /* synthetic */ w83 B;
    public final /* synthetic */ w83 C;
    public final /* synthetic */ w83 D;
    public final /* synthetic */ w83 E;
    public final /* synthetic */ w83 F;
    public final /* synthetic */ int s;
    public final /* synthetic */ int t;
    public final /* synthetic */ hn4 u;
    public final /* synthetic */ jk5 v;
    public final /* synthetic */ qm3 w;
    public final /* synthetic */ qm3 x;
    public final /* synthetic */ w83 y;
    public final /* synthetic */ w83 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj5(int i, int i2, hn4 hn4Var, jk5 jk5Var, qm3 qm3Var, qm3 qm3Var2, w83 w83Var, w83 w83Var2, w83 w83Var3, w83 w83Var4, w83 w83Var5, w83 w83Var6, w83 w83Var7, w83 w83Var8, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = i;
        this.t = i2;
        this.u = hn4Var;
        this.v = jk5Var;
        this.w = qm3Var;
        this.x = qm3Var2;
        this.y = w83Var;
        this.z = w83Var2;
        this.A = w83Var3;
        this.B = w83Var4;
        this.C = w83Var5;
        this.D = w83Var6;
        this.E = w83Var7;
        this.F = w83Var8;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        mj5 mj5Var = (mj5) r((ne0) obj2, (ai0) obj);
        t45 t45Var = t45.a;
        mj5Var.t(t45Var);
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new mj5(this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, ne0Var);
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
        if (this.u.getValue() != null) {
            lm4 lm4Var = tj5.a;
            qm3 qm3Var = this.w;
            qm3Var.i(qm3Var.h() + 1);
        } else {
            lm4 lm4Var2 = tj5.a;
            qm3 qm3Var2 = this.x;
            qm3Var2.i(qm3Var2.h() + 1);
        }
        this.v.X();
        this.y.setValue(null);
        tj5.k(this.z);
        Boolean bool = Boolean.FALSE;
        this.A.setValue(bool);
        this.B.setValue(null);
        tj5.f(this.C, false);
        tj5.h(this.D, false);
        this.E.setValue(bool);
        this.F.setValue(null);
        return t45Var;
    }
}
