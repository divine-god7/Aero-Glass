package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class wq1 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ x33 p;

    public /* synthetic */ wq1(x33 x33Var, byte b) {
        this.o = b;
        this.p = x33Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        x33 x33Var = this.p;
        jr2 jr2Var = (jr2) obj;
        switch (b) {
            case u42.s /* 0 */:
                jr2Var.getClass();
                return new jw(jr2Var, x33Var.d(), (byte) 1);
            default:
                jr2Var.getClass();
                return new lb2(jr2Var, x33Var.d(), (byte) 1);
        }
    }
}
