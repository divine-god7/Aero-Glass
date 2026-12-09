package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class f13 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ g13 p;

    public /* synthetic */ f13(g13 g13Var, byte b) {
        this.o = b;
        this.p = g13Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        g13 g13Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                g13Var.g1();
                return t45.a;
            case 1:
                return new qc3(g13Var.Q);
            default:
                ok2 ok2Var = (ok2) g13Var.O.getValue();
                return new qc3(ok2Var != null ? ok2Var.U(0L) : 9205357640488583168L);
        }
    }
}
