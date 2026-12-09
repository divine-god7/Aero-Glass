package defpackage;

import java.time.LocalDate;
import java.time.LocalTime;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class qq1 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ zf1 p;
    public final /* synthetic */ w83 q;

    public /* synthetic */ qq1(byte b, zf1 zf1Var, w83 w83Var) {
        this.o = b;
        this.p = zf1Var;
        this.q = w83Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        w83 w83Var = this.q;
        zf1 zf1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                String str = (String) obj;
                str.getClass();
                w83Var.setValue(str);
                zf1Var.a();
                return t45Var;
            case 1:
                w83Var.setValue(((Boolean) obj).booleanValue() ? sq1.a : null);
                zf1Var.a();
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                LocalTime localTime = (LocalTime) obj;
                localTime.getClass();
                w83Var.setValue(localTime);
                zf1Var.a();
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                LocalDate localDate = (LocalDate) obj;
                localDate.getClass();
                w83Var.setValue(localDate);
                zf1Var.a();
                return t45Var;
            default:
                ((ex0) obj).getClass();
                ((bg1) w83Var.getValue()).k(zf1Var);
                return new iu4(w83Var, (byte) 1);
        }
    }
}
