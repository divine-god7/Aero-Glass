package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class ej1 implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ ab0 p;

    public /* synthetic */ ej1(ab0 ab0Var) {
        this.p = ab0Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        ab0 ab0Var = this.p;
        ih1 ih1Var = (ih1) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case u42.s /* 0 */:
                int intValue = num.intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    ab0Var.f(ih1Var, 6);
                    break;
                }
            default:
                num.getClass();
                x92.e(ab0Var, ih1Var, e44.Z(7));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ ej1(ab0 ab0Var, int i) {
        this.p = ab0Var;
    }
}
