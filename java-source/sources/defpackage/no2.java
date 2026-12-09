package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class no2 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ oo2 p;

    public /* synthetic */ no2(oo2 oo2Var, byte b) {
        this.o = b;
        this.p = oo2Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        oo2 oo2Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return Float.valueOf(oo2Var.D.b());
            case 1:
                return Float.valueOf(oo2Var.D.f());
            default:
                return Float.valueOf(oo2Var.D.a() - oo2Var.D.e());
        }
    }
}
