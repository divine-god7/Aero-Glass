package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class eq implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ar3 p;

    public /* synthetic */ eq(ar3 ar3Var, byte b) {
        this.o = b;
        this.p = ar3Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        ar3 ar3Var = this.p;
        zq3 zq3Var = (zq3) obj;
        switch (b) {
            case u42.s /* 0 */:
                zq3.k(zq3Var, ar3Var, 0, 0);
                break;
            case 1:
                zq3Var.getClass();
                zq3.i(zq3Var, ar3Var, 0, 0);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                zq3Var.getClass();
                zq3.i(zq3Var, ar3Var, 0, 0);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                zq3.k(zq3Var, ar3Var, 0, 0);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                if (zq3Var.e() != pk2.o && zq3Var.g() != 0) {
                    zq3Var.h(ar3Var);
                    ar3Var.u0(t82.c((zq3Var.g() - ar3Var.o) << 32, ar3Var.s), 0.0f, null);
                    break;
                } else {
                    zq3Var.h(ar3Var);
                    ar3Var.u0(t82.c(0L, ar3Var.s), 0.0f, null);
                    break;
                }
                break;
            case 5:
                zq3Var.getClass();
                zq3.i(zq3Var, ar3Var, 0, 0);
                break;
            case 6:
                zq3Var.getClass();
                zq3.i(zq3Var, ar3Var, 0, 0);
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                zq3.i(zq3Var, ar3Var, 0, 0);
                break;
            default:
                zq3.k(zq3Var, ar3Var, 0, 0);
                break;
        }
        return t45Var;
    }
}
