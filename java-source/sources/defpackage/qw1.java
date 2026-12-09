package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class qw1 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ w83 p;
    public final /* synthetic */ w83 q;
    public final /* synthetic */ w83 r;

    public /* synthetic */ qw1(w83 w83Var, w83 w83Var2, w83 w83Var3, byte b) {
        this.o = b;
        this.p = w83Var;
        this.q = w83Var2;
        this.r = w83Var3;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        w83 w83Var = this.r;
        w83 w83Var2 = this.q;
        w83 w83Var3 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                w83Var3.setValue(null);
                w83Var2.setValue(null);
                w83Var.setValue(Boolean.TRUE);
                break;
            case 1:
                bg1 bg1Var = (bg1) w83Var3.getValue();
                if (bg1Var == null) {
                    ((zf1) w83Var.getValue()).a();
                    break;
                } else {
                    bg1Var.k((vy3) w83Var2.getValue());
                    break;
                }
            default:
                ((pg1) w83Var3.getValue()).f((p12) w83Var2.getValue(), (vy3) w83Var.getValue());
                break;
        }
        return t45Var;
    }
}
