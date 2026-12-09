package defpackage;

import com.siddastic.launcher.HomeActivity;
import java.time.YearMonth;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class tc implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ w83 p;

    public /* synthetic */ tc(w83 w83Var, byte b) {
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
                ok2 ok2Var = (ok2) w83Var.getValue();
                if (ok2Var == null) {
                    k72.d("Required value was null.");
                    kp.o();
                    break;
                } else {
                    break;
                }
            case 1:
                w83Var.setValue(Boolean.TRUE);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                w83Var.setValue(null);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                w83Var.setValue(null);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ok2 ok2Var2 = (ok2) w83Var.getValue();
                if (ok2Var2 == null) {
                    k72.d("Required value was null.");
                    kp.o();
                    break;
                } else {
                    break;
                }
            case 5:
                if (w83Var != null) {
                    break;
                }
                break;
            case 6:
                ((zf1) w83Var.getValue()).a();
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                w83Var.setValue(Boolean.FALSE);
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                w83Var.setValue(Boolean.TRUE);
                break;
            case 9:
                Boolean bool = (Boolean) w83Var.getValue();
                bool.booleanValue();
                break;
            case 10:
                ((bg1) w83Var.getValue()).k(-7434605);
                break;
            case 11:
                ((bg1) w83Var.getValue()).k(null);
                break;
            case w17.c /* 12 */:
                w83Var.setValue(((YearMonth) w83Var.getValue()).minusMonths(1L));
                break;
            case 13:
                w83Var.setValue(((YearMonth) w83Var.getValue()).plusMonths(1L));
                break;
            case 14:
                ((bg1) w83Var.getValue()).k(w85.o);
                break;
            case ho4.e /* 15 */:
                w83Var.setValue(null);
                break;
            case 16:
                w83Var.setValue(Boolean.FALSE);
                break;
            case 17:
                w83Var.setValue(Boolean.TRUE);
                break;
            case 18:
                w83Var.setValue(null);
                break;
            case 19:
                t11 t11Var = ps1.a;
                w83Var.setValue(null);
                break;
            case 20:
                int i = HomeActivity.J0;
                w83Var.setValue(Boolean.TRUE);
                break;
            case 21:
                int i2 = HomeActivity.J0;
                w83Var.setValue(Boolean.TRUE);
                break;
            case 22:
                w83Var.setValue(null);
                break;
            case 23:
                w83Var.setValue(Boolean.TRUE);
                break;
            case 24:
                w83Var.setValue(Boolean.FALSE);
                break;
            case 25:
                w83Var.setValue(null);
                break;
            case 26:
                w83Var.setValue(null);
                break;
            case 27:
                w83Var.setValue(Boolean.TRUE);
                break;
            case 28:
                w83Var.setValue(null);
                break;
            default:
                w83Var.setValue(Boolean.FALSE);
                break;
        }
        return t45Var;
    }
}
