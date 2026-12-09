package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class zr1 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ x33 p;

    public /* synthetic */ zr1(x33 x33Var, byte b) {
        this.o = b;
        this.p = x33Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        x33 x33Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                if (x33Var != null) {
                    x33Var.next();
                    break;
                }
                break;
            case 1:
                if (x33Var != null) {
                    x33Var.previous();
                    break;
                }
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                if (x33Var != null) {
                    x33Var.next();
                    break;
                }
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                if (x33Var != null) {
                    x33Var.e();
                    break;
                }
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                if (x33Var != null) {
                    x33Var.previous();
                    break;
                }
                break;
            case 5:
                if (x33Var != null) {
                    x33Var.next();
                    break;
                }
                break;
            case 6:
                if (x33Var != null) {
                    x33Var.b();
                    break;
                }
                break;
            default:
                if (x33Var != null) {
                    x33Var.c();
                    break;
                }
                break;
        }
        return t45Var;
    }
}
