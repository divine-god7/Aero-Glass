package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class uj implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ bg1 p;
    public final /* synthetic */ w83 q;

    public /* synthetic */ uj(bg1 bg1Var, w83 w83Var, byte b) {
        this.o = b;
        this.p = bg1Var;
        this.q = w83Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        w83 w83Var = this.q;
        bg1 bg1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                bg1Var.k((String) w83Var.getValue());
                break;
            case 1:
                bg1Var.k((vy3) w83Var.getValue());
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                w83Var.setValue(Boolean.FALSE);
                bg1Var.k("");
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                bg1Var.k(ko4.S((String) w83Var.getValue()).toString());
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                bg1Var.k((String) w83Var.getValue());
                break;
            case 5:
                bg1Var.k((vy3) w83Var.getValue());
                break;
            case 6:
                bg1Var.k((vy3) w83Var.getValue());
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                bg1Var.k((vy3) w83Var.getValue());
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                bg1Var.k((vy3) w83Var.getValue());
                break;
            case 9:
                bg1Var.k((vy3) w83Var.getValue());
                break;
            case 10:
                bg1Var.k((vy3) w83Var.getValue());
                break;
            default:
                bg1Var.k((vy3) w83Var.getValue());
                break;
        }
        return t45Var;
    }
}
