package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class es1 implements ia1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ w83 p;

    public /* synthetic */ es1(w83 w83Var, byte b) {
        this.o = b;
        this.p = w83Var;
    }

    @Override // defpackage.ia1
    public final Object m(Object obj, ne0 ne0Var) {
        byte b = this.o;
        t45 t45Var = t45.a;
        w83 w83Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                w83Var.setValue((List) obj);
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                List list = re4.a;
                w83Var.setValue(bool);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                List list2 = re4.a;
                w83Var.setValue(bool2);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                List list3 = da5.a;
                w83Var.setValue(bool3);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                float floatValue = ((Number) obj).floatValue();
                lm4 lm4Var = li5.a;
                ((bg1) w83Var.getValue()).k(new Float(b33.x(floatValue, 0.0f, 1.0f)));
                break;
            default:
                int intValue = ((Number) obj).intValue();
                lm4 lm4Var2 = li5.a;
                ((bg1) w83Var.getValue()).k(new Integer(intValue));
                break;
        }
        return t45Var;
    }
}
