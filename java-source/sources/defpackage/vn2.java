package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class vn2 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ tl3 p;

    public /* synthetic */ vn2(tl3 tl3Var, byte b) {
        this.o = b;
        this.p = tl3Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        int l;
        byte b = this.o;
        tl3 tl3Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                l = tl3Var.l();
                break;
            case 1:
                l = tl3Var.l();
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return Integer.valueOf(tl3Var.k.b() ? tl3Var.r.h() : tl3Var.d.b.h());
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                l = tl3Var.l();
                break;
            default:
                l = tl3Var.o();
                break;
        }
        return Integer.valueOf(l);
    }
}
