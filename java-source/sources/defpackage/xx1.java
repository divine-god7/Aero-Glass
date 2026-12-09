package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xx1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ y4 t;
    public final /* synthetic */ w83 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xx1(y4 y4Var, w83 w83Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.t = y4Var;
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
                ((xx1) r(ne0Var, ai0Var)).t(t45Var);
                break;
            case 1:
                ((xx1) r(ne0Var, ai0Var)).t(t45Var);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((xx1) r(ne0Var, ai0Var)).t(t45Var);
                break;
            default:
                ((xx1) r(ne0Var, ai0Var)).t(t45Var);
                break;
        }
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        w83 w83Var = this.u;
        y4 y4Var = this.t;
        switch (b) {
            case u42.s /* 0 */:
                return new xx1(y4Var, w83Var, ne0Var, (byte) 0);
            case 1:
                return new xx1(y4Var, w83Var, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new xx1(y4Var, w83Var, ne0Var, (byte) 2);
            default:
                return new xx1(y4Var, w83Var, ne0Var, (byte) 3);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        y4 y4Var = this.t;
        w83 w83Var = this.u;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                m35 m35Var = qy1.a;
                if (((Boolean) w83Var.getValue()).booleanValue()) {
                    y4Var.a(t57.z(e74.t, null, null, 6));
                    break;
                }
                break;
            case 1:
                u42.R(obj);
                m35 m35Var2 = qy1.a;
                if (((Boolean) w83Var.getValue()).booleanValue()) {
                    y4Var.a(t57.z(e74.y, null, null, 6));
                    break;
                }
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                u42.R(obj);
                m35 m35Var3 = qy1.a;
                if (((Boolean) w83Var.getValue()).booleanValue()) {
                    y4Var.a(t57.z(e74.z, null, null, 6));
                    break;
                }
                break;
            default:
                u42.R(obj);
                m35 m35Var4 = qy1.a;
                if (((Boolean) w83Var.getValue()).booleanValue()) {
                    y4Var.a(t57.z(e74.A, null, null, 6));
                    break;
                }
                break;
        }
        return t45Var;
    }
}
