package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class j05 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ yy0 p;

    public /* synthetic */ j05(yy0 yy0Var, byte b) {
        this.o = b;
        this.p = yy0Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        yy0 yy0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return new qc3(yy0Var.a());
            case 1:
                return new qc3(yy0Var.a());
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return Boolean.valueOf((yy0Var.a() & 9223372034707292159L) != 9205357640488583168L);
            default:
                return new qc3(yy0Var.a());
        }
    }
}
