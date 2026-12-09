package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class n95 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ w83 p;

    public /* synthetic */ n95(w83 w83Var, byte b) {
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
                break;
            case 1:
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                w83Var.setValue(null);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                break;
            case 5:
                qc3 qc3Var = (qc3) w83Var.getValue();
                long j = qc3Var.a;
                break;
            case 6:
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                qc3 qc3Var2 = (qc3) w83Var.getValue();
                long j2 = qc3Var2.a;
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                Boolean bool = (Boolean) w83Var.getValue();
                bool.getClass();
                break;
            case 9:
                zf1 zf1Var = (zf1) w83Var.getValue();
                if (zf1Var != null) {
                    zf1Var.a();
                    break;
                }
                break;
            case 10:
                qc3 qc3Var3 = (qc3) w83Var.getValue();
                long j3 = qc3Var3.a;
                break;
            case 11:
                ((zf1) w83Var.getValue()).a();
                break;
            case w17.c /* 12 */:
                zf1 zf1Var2 = (zf1) w83Var.getValue();
                if (zf1Var2 != null) {
                    zf1Var2.a();
                    break;
                }
                break;
            case 13:
                w83Var.setValue(null);
                break;
            case 14:
                w83Var.setValue(null);
                break;
            case ho4.e /* 15 */:
                w83Var.setValue(Boolean.FALSE);
                break;
            case 16:
                w83Var.setValue(Boolean.FALSE);
                break;
            case 17:
                w83Var.setValue(Boolean.FALSE);
                break;
            case 18:
                w83Var.setValue(null);
                break;
            case 19:
                w83Var.setValue(Boolean.FALSE);
                break;
            case 20:
                w83Var.setValue(Boolean.FALSE);
                break;
            case 21:
                w83Var.setValue(null);
                break;
            case 22:
                w83Var.setValue(Boolean.FALSE);
                break;
            case 23:
                w83Var.setValue(null);
                break;
            case 24:
                w83Var.setValue(Boolean.FALSE);
                break;
            case 25:
                w83Var.setValue(Boolean.FALSE);
                break;
            case 26:
                w83Var.setValue(null);
                break;
            case 27:
                w83Var.setValue(null);
                break;
            default:
                t11 t11Var = fl5.a;
                w83Var.setValue(null);
                break;
        }
        return t45Var;
    }
}
