package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class q61 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ g53 p;

    public /* synthetic */ q61(g53 g53Var, int i, byte b) {
        this.o = b;
        this.p = g53Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        g53 g53Var = this.p;
        ih1 ih1Var = (ih1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case u42.s /* 0 */:
                t61.i(g53Var, ih1Var, e44.Z(1));
                break;
            case 1:
                rm1.e(g53Var, ih1Var, e44.Z(1));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                bz2.c(g53Var, ih1Var, e44.Z(1));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                xf6.h(g53Var, ih1Var, e44.Z(7));
                break;
            default:
                pp4.a(g53Var, ih1Var, e44.Z(1));
                break;
        }
        return t45Var;
    }
}
