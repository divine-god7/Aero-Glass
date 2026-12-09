package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class qn1 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ bg1 p;
    public final /* synthetic */ int q;

    public /* synthetic */ qn1(bg1 bg1Var, int i, byte b) {
        this.o = b;
        this.p = bg1Var;
        this.q = i;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.q;
        bg1 bg1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                bg1Var.k(Integer.valueOf(i));
                break;
            case 1:
                bg1Var.k(Integer.valueOf(i));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                bg1Var.k(Integer.valueOf(i));
                break;
            default:
                bg1Var.k(Integer.valueOf(i));
                break;
        }
        return t45Var;
    }
}
