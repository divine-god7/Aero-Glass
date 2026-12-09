package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class b84 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ d84 p;

    public /* synthetic */ b84(d84 d84Var, byte b) {
        this.o = b;
        this.p = d84Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        d84 d84Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return Boolean.valueOf(d84Var.a.h() < d84Var.f.h());
            case 1:
                return Boolean.valueOf(d84Var.a.h() > 0);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return Boolean.valueOf(d84Var.a.h() > 0);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return Boolean.valueOf(d84Var.a());
            default:
                return Boolean.valueOf(d84Var.a.h() > 0);
        }
    }
}
