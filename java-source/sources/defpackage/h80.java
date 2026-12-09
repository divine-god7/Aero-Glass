package defpackage;

import java.time.LocalTime;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class h80 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ w83 p;
    public final /* synthetic */ w83 q;

    public /* synthetic */ h80(w83 w83Var, w83 w83Var2, byte b) {
        this.o = b;
        this.p = w83Var;
        this.q = w83Var2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        w83 w83Var = this.q;
        w83 w83Var2 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ok2 ok2Var = (ok2) obj;
                ok2Var.getClass();
                w83Var2.setValue(new qc3(ok2Var.j(0L)));
                float S = (int) (ok2Var.S() >> 32);
                w83Var.setValue(new rh4((Float.floatToRawIntBits((int) (ok2Var.S() & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits(S) << 32)));
                break;
            case 1:
                List list = cg0.a;
                if (!((Boolean) w83Var2.getValue()).booleanValue()) {
                    ((zf1) w83Var.getValue()).a();
                    break;
                } else {
                    w83Var2.setValue(Boolean.FALSE);
                    break;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                int intValue = ((Integer) obj).intValue();
                bg1 bg1Var = (bg1) w83Var2.getValue();
                LocalTime withHour = ((LocalTime) w83Var.getValue()).withHour((intValue * 12) + (((LocalTime) w83Var.getValue()).getHour() % 12));
                withHour.getClass();
                bg1Var.k(withHour);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                int intValue2 = ((Integer) obj).intValue();
                bg1 bg1Var2 = (bg1) w83Var2.getValue();
                LocalTime withHour2 = ((LocalTime) w83Var.getValue()).withHour(intValue2);
                withHour2.getClass();
                bg1Var2.k(withHour2);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                int intValue3 = ((Integer) obj).intValue();
                bg1 bg1Var3 = (bg1) w83Var2.getValue();
                LocalTime withMinute = ((LocalTime) w83Var.getValue()).withMinute(intValue3);
                withMinute.getClass();
                bg1Var3.k(withMinute);
                break;
            case 5:
                int intValue4 = ((Integer) obj).intValue();
                bg1 bg1Var4 = (bg1) w83Var2.getValue();
                LocalTime withHour3 = ((LocalTime) w83Var.getValue()).withHour(((intValue4 + 1) % 12) + (((LocalTime) w83Var.getValue()).getHour() < 12 ? 0 : 12));
                withHour3.getClass();
                bg1Var4.k(withHour3);
                break;
            case 6:
                int intValue5 = ((Integer) obj).intValue();
                bg1 bg1Var5 = (bg1) w83Var2.getValue();
                LocalTime withMinute2 = ((LocalTime) w83Var.getValue()).withMinute(intValue5);
                withMinute2.getClass();
                bg1Var5.k(withMinute2);
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                w83Var2.setValue(bool);
                ((bg1) w83Var.getValue()).k(bool);
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                w83Var2.setValue(bool2);
                w83Var.setValue(null);
                break;
            case 9:
                ok2 ok2Var2 = (ok2) obj;
                ok2Var2.getClass();
                long j = ok2Var2.j(0L);
                my4 my4Var = (my4) w83Var2.getValue();
                int i = (int) (j >> 32);
                my4 my4Var2 = new my4(Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat(i) + ((int) (ok2Var2.S() >> 32)));
                boolean booleanValue = ((Boolean) w83Var.getValue()).booleanValue();
                my4Var.getClass();
                if (booleanValue) {
                    my4Var = my4Var2;
                }
                w83Var2.setValue(my4Var);
                break;
            case 10:
                we4 we4Var = (we4) obj;
                we4Var.getClass();
                if (we4Var != we4.p || !((Boolean) w83Var2.getValue()).booleanValue()) {
                    w83Var2.setValue(Boolean.TRUE);
                    ((pg1) w83Var.getValue()).f(we4Var, Boolean.FALSE);
                    break;
                }
                break;
            case 11:
                ef4 ef4Var = (ef4) obj;
                ef4Var.getClass();
                w83Var2.setValue(ef4Var.getKey());
                if (!((List) w83Var.getValue()).contains(ef4Var.getKey())) {
                    w83Var.setValue(v70.G0((List) w83Var.getValue(), ef4Var.getKey()));
                    break;
                }
                break;
            case w17.c /* 12 */:
                lm4 lm4Var = s05.a;
                ((bg1) w83Var2.getValue()).k(new qc3(qc3.f(s05.d(w83Var), ((qc3) obj).a)));
                break;
            case 13:
                ok2 ok2Var3 = (ok2) obj;
                ok2Var3.getClass();
                w83Var2.setValue(w70.p(ok2Var3, true));
                ((bg1) w83Var.getValue()).k((vy3) w83Var2.getValue());
                break;
            default:
                qc3 qc3Var = (qc3) obj;
                if (!((Boolean) w83Var2.getValue()).booleanValue()) {
                    ((bg1) w83Var.getValue()).k(qc3Var);
                    break;
                }
                break;
        }
        return t45Var;
    }
}
