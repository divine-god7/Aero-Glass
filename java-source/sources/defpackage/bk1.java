package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class bk1 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ bg1 p;
    public final /* synthetic */ x41 q;

    public /* synthetic */ bk1(bg1 bg1Var, x41 x41Var, byte b) {
        this.o = b;
        this.p = bg1Var;
        this.q = x41Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        x41 x41Var = this.q;
        bg1 bg1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                bg1Var.k(x41Var.get(((Integer) obj).intValue()));
                return t45.a;
            default:
                bg1Var.k(Integer.valueOf(b33.y(b33.W(((Float) obj).floatValue()), 0, x41Var.size() - 1)));
                return Boolean.TRUE;
        }
    }
}
