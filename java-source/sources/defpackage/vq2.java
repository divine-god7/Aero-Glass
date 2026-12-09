package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class vq2 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ br2 q;
    public final /* synthetic */ bg1 r;
    public final /* synthetic */ int s;

    public /* synthetic */ vq2(Object obj, br2 br2Var, bg1 bg1Var, int i, byte b) {
        this.o = b;
        this.p = obj;
        this.q = br2Var;
        this.r = bg1Var;
        this.s = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.s;
        bg1 bg1Var = this.r;
        br2 br2Var = this.q;
        Object obj3 = this.p;
        ih1 ih1Var = (ih1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case u42.s /* 0 */:
                b33.g(obj3, br2Var, bg1Var, ih1Var, e44.Z(i | 1));
                break;
            default:
                b33.j(obj3, br2Var, bg1Var, ih1Var, e44.Z(i | 1));
                break;
        }
        return t45Var;
    }
}
