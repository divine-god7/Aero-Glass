package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class iu4 implements dx0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w83 b;

    public /* synthetic */ iu4(w83 w83Var, byte b) {
        this.a = b;
        this.b = w83Var;
    }

    @Override // defpackage.dx0
    public final void a() {
        byte b = this.a;
        w83 w83Var = this.b;
        switch (b) {
            case u42.s /* 0 */:
                if (((dv3) w83Var.getValue()) != null) {
                    w83Var.setValue(null);
                    break;
                }
                break;
            case 1:
                ((bg1) w83Var.getValue()).k(null);
                break;
            default:
                ((bg1) w83Var.getValue()).k(null);
                break;
        }
    }
}
