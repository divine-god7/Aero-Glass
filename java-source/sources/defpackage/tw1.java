package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class tw1 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ai0 p;
    public final /* synthetic */ w83 q;
    public final /* synthetic */ fz1 r;

    public /* synthetic */ tw1(w83 w83Var, ai0 ai0Var, fz1 fz1Var) {
        this.o = (byte) 2;
        this.q = w83Var;
        this.p = ai0Var;
        this.r = fz1Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        fz1 fz1Var = this.r;
        w83 w83Var = this.q;
        ai0 ai0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                qy1.e(ai0Var, w83Var, fz1Var, ku1.p, false);
                break;
            case 1:
                qy1.e(ai0Var, w83Var, fz1Var, ku1.q, false);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ku1 ku1Var = (ku1) w83Var.getValue();
                if (ku1Var != null) {
                    qy1.e(ai0Var, w83Var, fz1Var, ku1Var, true);
                    break;
                }
                break;
            default:
                qy1.e(ai0Var, w83Var, fz1Var, ku1.o, false);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ tw1(ai0 ai0Var, w83 w83Var, fz1 fz1Var, byte b) {
        this.o = b;
        this.p = ai0Var;
        this.q = w83Var;
        this.r = fz1Var;
    }
}
