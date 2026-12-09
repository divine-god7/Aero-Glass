package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ux1 extends rq4 implements pg1 {
    public final /* synthetic */ w83 A;
    public final /* synthetic */ byte s;
    public /* synthetic */ Object t;
    public final /* synthetic */ int u;
    public final /* synthetic */ int v;
    public final /* synthetic */ o01 w;
    public final /* synthetic */ w83 x;
    public final /* synthetic */ eg0 y;
    public final /* synthetic */ w83 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ux1(int i, int i2, o01 o01Var, w83 w83Var, eg0 eg0Var, w83 w83Var2, w83 w83Var3, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = i;
        this.v = i2;
        this.w = o01Var;
        this.x = w83Var;
        this.y = eg0Var;
        this.z = w83Var2;
        this.A = w83Var3;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                ((ux1) r(ne0Var, ai0Var)).t(t45Var);
                break;
            default:
                ((ux1) r(ne0Var, ai0Var)).t(t45Var);
                break;
        }
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                ux1 ux1Var = new ux1(this.u, this.v, this.w, this.x, this.y, this.z, this.A, ne0Var, (byte) 0);
                ux1Var.t = obj;
                return ux1Var;
            default:
                ux1 ux1Var2 = new ux1(this.u, this.v, this.w, this.x, this.y, this.z, this.A, ne0Var, (byte) 1);
                ux1Var2.t = obj;
                return ux1Var2;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        int i = this.v;
        int i2 = this.u;
        switch (b) {
            case u42.s /* 0 */:
                ai0 ai0Var = (ai0) this.t;
                u42.R(obj);
                if (i2 != i) {
                    qy1.d(ai0Var, this.w, this.x, this.y, this.z, this.A);
                    break;
                }
                break;
            default:
                ai0 ai0Var2 = (ai0) this.t;
                u42.R(obj);
                if (i2 != i) {
                    qy1.d(ai0Var2, this.w, this.x, this.y, this.z, this.A);
                    break;
                }
                break;
        }
        return t45Var;
    }
}
