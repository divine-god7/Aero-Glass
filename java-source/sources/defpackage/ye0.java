package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ye0 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ vu1 p;
    public final /* synthetic */ bg1 q;

    public /* synthetic */ ye0(vu1 vu1Var, bg1 bg1Var, byte b) {
        this.o = b;
        this.p = vu1Var;
        this.q = bg1Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        bg1 bg1Var = this.q;
        vu1 vu1Var = this.p;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case u42.s /* 0 */:
                vu1Var.a(bool.booleanValue() ? 21 : 22);
                bg1Var.k(re0.y);
                break;
            default:
                vu1Var.a(bool.booleanValue() ? 21 : 22);
                bg1Var.k(bool);
                break;
        }
        return t45Var;
    }
}
