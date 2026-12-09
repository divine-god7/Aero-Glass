package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class pl0 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ rd4 p;

    public /* synthetic */ pl0(rd4 rd4Var, byte b) {
        this.o = b;
        this.p = rd4Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        rd4 rd4Var = this.p;
        int intValue = ((Integer) obj).intValue();
        switch (b) {
            case u42.s /* 0 */:
                rd4Var.H((m42) m42.r.get(intValue));
                break;
            default:
                rd4Var.a((cz1) cz1.s.get(intValue));
                break;
        }
        return t45Var;
    }
}
