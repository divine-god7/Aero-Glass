package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class by1 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ w83 p;

    public /* synthetic */ by1(w83 w83Var, byte b) {
        this.o = b;
        this.p = w83Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        w83 w83Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                m35 m35Var = qy1.a;
                Boolean bool = (Boolean) w83Var.getValue();
                bool.booleanValue();
                return bool;
            case 1:
                return new gm2((bg1) w83Var.getValue());
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new ro2((bg1) w83Var.getValue());
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return Boolean.valueOf(((Float) w83Var.getValue()) != null);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                w83Var.setValue(m21.a);
                return t45Var;
            case 5:
                w83Var.setValue(n21.a);
                return t45Var;
            case 6:
                w83Var.setValue(null);
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                w83Var.setValue(null);
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                w83Var.setValue(null);
                return t45Var;
            case 9:
                ((zf1) w83Var.getValue()).a();
                return Boolean.TRUE;
            case 10:
                ((zf1) w83Var.getValue()).a();
                return Boolean.TRUE;
            case 11:
                w83Var.setValue(Boolean.FALSE);
                return t45Var;
            case w17.c /* 12 */:
                bg1 bg1Var = (bg1) w83Var.getValue();
                Boolean bool2 = Boolean.TRUE;
                bg1Var.k(bool2);
                return bool2;
            case 13:
                bg1 bg1Var2 = (bg1) w83Var.getValue();
                Boolean bool3 = Boolean.TRUE;
                bg1Var2.k(bool3);
                return bool3;
            case 14:
                ((zf1) w83Var.getValue()).a();
                return t45Var;
            case ho4.e /* 15 */:
                ((zf1) w83Var.getValue()).a();
                return t45Var;
            case 16:
                return (bg1) w83Var.getValue();
            case 17:
                ((zf1) w83Var.getValue()).a();
                return t45Var;
            case 18:
                ((zf1) w83Var.getValue()).a();
                return t45Var;
            case 19:
                ((zf1) w83Var.getValue()).a();
                return t45Var;
            case 20:
                ((zf1) w83Var.getValue()).a();
                return t45Var;
            case 21:
                jp jpVar = rf3.a;
                ((zf1) w83Var.getValue()).a();
                return t45Var;
            case 22:
                w83Var.setValue(Boolean.TRUE);
                return t45Var;
            case 23:
                ok2 ok2Var = (ok2) w83Var.getValue();
                if (ok2Var != null) {
                    return ok2Var;
                }
                k72.d("Required value was null.");
                kp.o();
                return null;
            case 24:
                w83Var.setValue(null);
                return t45Var;
            case 25:
                w83Var.setValue(null);
                return t45Var;
            case 26:
                w83Var.setValue(z61.o);
                return t45Var;
            case 27:
                w83Var.setValue(Boolean.TRUE);
                return t45Var;
            case 28:
                w83Var.setValue(null);
                return t45Var;
            default:
                return new qc3(s05.d(w83Var));
        }
    }
}
