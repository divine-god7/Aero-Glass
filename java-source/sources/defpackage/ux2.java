package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ux2 implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ si1 p;
    public final /* synthetic */ List q;

    public /* synthetic */ ux2(si1 si1Var, List list) {
        this.p = si1Var;
        this.q = list;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        List list = this.q;
        si1 si1Var = this.p;
        ih1 ih1Var = (ih1) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case u42.s /* 0 */:
                int intValue = num.intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    bz2.m(si1Var, v70.r0(list, 2), ih1Var, 0);
                    break;
                }
            default:
                num.getClass();
                bz2.m(si1Var, list, ih1Var, e44.Z(1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ ux2(si1 si1Var, List list, int i) {
        this.p = si1Var;
        this.q = list;
    }
}
