package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class nb1 implements ha1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ha1 p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ lg1 r;

    public /* synthetic */ nb1(ha1 ha1Var, Object obj, lg1 lg1Var, byte b) {
        this.o = b;
        this.p = ha1Var;
        this.q = obj;
        this.r = lg1Var;
    }

    @Override // defpackage.ha1
    public final Object b(ia1 ia1Var, ne0 ne0Var) {
        byte b = this.o;
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        lg1 lg1Var = this.r;
        Object obj = this.q;
        ha1 ha1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                Object q = e44.q(ne0Var, ia1Var, new eb1(lg1Var, (ne0) null, (byte) 3), new ha1[]{ha1Var, (ha1) obj});
                return q == bi0Var ? q : t45Var;
            default:
                Object b2 = ha1Var.b(new bb1(ia1Var, (c44) obj, (bg1) lg1Var), ne0Var);
                return b2 == bi0Var ? b2 : t45Var;
        }
    }
}
