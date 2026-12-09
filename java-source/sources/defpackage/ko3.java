package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ko3 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ pg1 p;
    public final /* synthetic */ w83 q;

    public /* synthetic */ ko3(pg1 pg1Var, w83 w83Var, byte b) {
        this.o = b;
        this.p = pg1Var;
        this.q = w83Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        w83 w83Var = this.q;
        pg1 pg1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                pg1Var.f("open", (zf1) w83Var.getValue());
                break;
            default:
                pg1Var.f("pinch", (yy1) w83Var.getValue());
                break;
        }
        return t45Var;
    }
}
