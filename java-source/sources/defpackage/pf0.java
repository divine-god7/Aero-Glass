package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class pf0 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ w83 p;
    public final /* synthetic */ w83 q;

    public /* synthetic */ pf0(w83 w83Var, w83 w83Var2, byte b) {
        this.o = b;
        this.p = w83Var;
        this.q = w83Var2;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        wd4 wd4Var = wd4.o;
        t45 t45Var = t45.a;
        w83 w83Var = this.q;
        w83 w83Var2 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                if (!((Boolean) w83Var2.getValue()).booleanValue()) {
                    w83Var.setValue(Boolean.FALSE);
                    break;
                } else {
                    w83Var2.setValue(Boolean.FALSE);
                    break;
                }
            case 1:
                if (((Integer) w83Var2.getValue()) == null) {
                    List s0 = v70.s0((List) w83Var.getValue());
                    if (s0.isEmpty()) {
                        s0 = w70.Q(wd4Var);
                    }
                    w83Var.setValue(s0);
                    break;
                } else {
                    w83Var2.setValue(null);
                    break;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                if (((Boolean) w83Var2.getValue()).booleanValue()) {
                    ((zf1) w83Var.getValue()).a();
                    break;
                }
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                w83Var2.setValue(Boolean.FALSE);
                w83Var.setValue(Boolean.TRUE);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                w83Var2.setValue(Boolean.FALSE);
                w83Var.setValue(null);
                break;
            case 5:
                w83Var2.setValue(Boolean.FALSE);
                w83Var.setValue(wd4Var);
                break;
            default:
                w83Var2.setValue(Boolean.FALSE);
                w83Var.setValue(Boolean.TRUE);
                break;
        }
        return t45Var;
    }
}
