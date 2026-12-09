package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class qs0 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ fu0 p;
    public final /* synthetic */ g53 q;
    public final /* synthetic */ int r;

    public /* synthetic */ qs0(fu0 fu0Var, g53 g53Var, int i, byte b) {
        this.o = b;
        this.p = fu0Var;
        this.q = g53Var;
        this.r = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.r;
        g53 g53Var = this.q;
        fu0 fu0Var = this.p;
        ih1 ih1Var = (ih1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case u42.s /* 0 */:
                et0.n(fu0Var, g53Var, ih1Var, e44.Z(i | 1));
                break;
            case 1:
                et0.d(fu0Var, g53Var, ih1Var, e44.Z(i | 1));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                et0.g(fu0Var, g53Var, ih1Var, e44.Z(i | 1));
                break;
            default:
                eu0.a(fu0Var, g53Var, ih1Var, e44.Z(i | 1));
                break;
        }
        return t45Var;
    }
}
