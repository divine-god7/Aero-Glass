package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class h05 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ed5 p;

    public /* synthetic */ h05(ed5 ed5Var, byte b) {
        this.o = b;
        this.p = ed5Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        ed5 ed5Var = this.p;
        h01 h01Var = (h01) obj;
        switch (b) {
            case u42.s /* 0 */:
                h01Var.getClass();
                if (ed5Var != null) {
                    u42.p(h01Var, ed5Var.b);
                    break;
                }
                break;
            default:
                h01Var.getClass();
                u42.p(h01Var, ed5Var.b);
                break;
        }
        return t45Var;
    }
}
