package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class sc implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ g53 p;
    public final /* synthetic */ ab0 q;
    public final /* synthetic */ int r;

    public /* synthetic */ sc(g53 g53Var, ab0 ab0Var, int i, byte b) {
        this.o = b;
        this.p = g53Var;
        this.q = ab0Var;
        this.r = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.r;
        ab0 ab0Var = this.q;
        g53 g53Var = this.p;
        ih1 ih1Var = (ih1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case u42.s /* 0 */:
                nm6.a(g53Var, ab0Var, ih1Var, e44.Z(i | 1));
                break;
            case 1:
                nm6.b(g53Var, ab0Var, ih1Var, e44.Z(i | 1));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                vq0.d(g53Var, ab0Var, ih1Var, e44.Z(i | 1));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                vl1.h(g53Var, ab0Var, ih1Var, e44.Z(i | 1));
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                dy5.b(g53Var, ab0Var, ih1Var, e44.Z(i | 1));
                break;
            default:
                dy5.a(g53Var, ab0Var, ih1Var, e44.Z(i | 1));
                break;
        }
        return t45Var;
    }
}
