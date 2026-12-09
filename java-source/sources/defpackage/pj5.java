package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pj5 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ vy3 t;
    public final /* synthetic */ w83 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pj5(vy3 vy3Var, w83 w83Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.t = vy3Var;
        this.u = w83Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                ((pj5) r(ne0Var, ai0Var)).t(t45Var);
                break;
            default:
                ((pj5) r(ne0Var, ai0Var)).t(t45Var);
                break;
        }
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        w83 w83Var = this.u;
        vy3 vy3Var = this.t;
        switch (b) {
            case u42.s /* 0 */:
                return new pj5(vy3Var, w83Var, ne0Var, (byte) 0);
            default:
                return new pj5(vy3Var, w83Var, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        w83 w83Var = this.u;
        vy3 vy3Var = this.t;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                if (vy3Var != null) {
                    lm4 lm4Var = tj5.a;
                    ((bg1) w83Var.getValue()).k(x61.p);
                    break;
                }
                break;
            default:
                u42.R(obj);
                if (vy3Var != null) {
                    lm4 lm4Var2 = tj5.a;
                    ((bg1) w83Var.getValue()).k(h21.p);
                    break;
                }
                break;
        }
        return t45Var;
    }
}
