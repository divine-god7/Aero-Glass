package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class hk implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ar3 p;
    public final /* synthetic */ int q;

    public /* synthetic */ hk(ar3 ar3Var, int i, byte b) {
        this.o = b;
        this.p = ar3Var;
        this.q = i;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.q;
        ar3 ar3Var = this.p;
        zq3 zq3Var = (zq3) obj;
        switch (b) {
            case u42.s /* 0 */:
                zq3Var.getClass();
                zq3.i(zq3Var, ar3Var, 0, i);
                break;
            case 1:
                zq3Var.getClass();
                zq3.k(zq3Var, ar3Var, i, 0);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                zq3Var.getClass();
                zq3.i(zq3Var, ar3Var, 0, -i);
                break;
            default:
                zq3Var.getClass();
                int i2 = -i;
                zq3.i(zq3Var, ar3Var, i2, i2);
                break;
        }
        return t45Var;
    }
}
