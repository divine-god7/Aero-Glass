package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class yg5 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ bg1 q;
    public final /* synthetic */ bg1 r;

    public /* synthetic */ yg5(boolean z, bg1 bg1Var, bg1 bg1Var2, byte b) {
        this.o = b;
        this.p = z;
        this.q = bg1Var;
        this.r = bg1Var2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        bg1 bg1Var = this.r;
        bg1 bg1Var2 = this.q;
        boolean z = this.p;
        qc3 qc3Var = (qc3) obj;
        switch (b) {
            case u42.s /* 0 */:
                if (!z) {
                    bg1Var2.k(i21.r);
                    bg1Var.k(qc3Var);
                    break;
                }
                break;
            default:
                if (!z) {
                    bg1Var2.k(i21.p);
                    bg1Var.k(qc3Var);
                    break;
                }
                break;
        }
        return t45Var;
    }
}
