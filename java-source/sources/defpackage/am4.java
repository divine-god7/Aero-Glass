package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class am4 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ w83 t;
    public final /* synthetic */ w83 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ am4(w83 w83Var, w83 w83Var2, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.t = w83Var;
        this.u = w83Var2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                ((am4) r(ne0Var, ai0Var)).t(t45Var);
                break;
            case 1:
                ((am4) r(ne0Var, ai0Var)).t(t45Var);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((am4) r(ne0Var, ai0Var)).t(t45Var);
                break;
            default:
                ((am4) r(ne0Var, ai0Var)).t(t45Var);
                break;
        }
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        w83 w83Var = this.u;
        w83 w83Var2 = this.t;
        switch (b) {
            case u42.s /* 0 */:
                return new am4(w83Var2, w83Var, ne0Var, (byte) 0);
            case 1:
                return new am4(w83Var2, w83Var, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new am4(w83Var2, w83Var, ne0Var, (byte) 2);
            default:
                return new am4(w83Var2, w83Var, ne0Var, (byte) 3);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        w83 w83Var = this.u;
        w83 w83Var2 = this.t;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                if (((bm4) w83Var2.getValue()).a.length() > 0) {
                    w83Var.setValue("");
                    break;
                }
                break;
            case 1:
                u42.R(obj);
                lm4 lm4Var = tj5.a;
                ((bg1) w83Var2.getValue()).k(Boolean.valueOf(((k61) w83Var.getValue()) != null));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                u42.R(obj);
                lm4 lm4Var2 = tj5.a;
                if (((vj5) w83Var2.getValue()).e) {
                    tj5.k(w83Var);
                    break;
                }
                break;
            default:
                u42.R(obj);
                lm4 lm4Var3 = tj5.a;
                bg1 bg1Var = (bg1) w83Var2.getValue();
                Boolean bool = (Boolean) w83Var.getValue();
                bool.booleanValue();
                bg1Var.k(bool);
                break;
        }
        return t45Var;
    }
}
