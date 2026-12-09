package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class fm2 implements rg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ab0 p;

    public /* synthetic */ fm2(ab0 ab0Var, byte b) {
        this.o = b;
        this.p = ab0Var;
    }

    @Override // defpackage.rg1
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.o;
        t45 t45Var = t45.a;
        ab0 ab0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                jm2 jm2Var = (jm2) obj;
                ((Integer) obj2).getClass();
                ih1 ih1Var = (ih1) obj3;
                int intValue = ((Integer) obj4).intValue();
                if ((intValue & 6) == 0) {
                    intValue |= ih1Var.f(jm2Var) ? 4 : 2;
                }
                if (!ih1Var.U(intValue & 1, (intValue & 131) != 130)) {
                    ih1Var.X();
                    break;
                } else {
                    ab0Var.e(jm2Var, ih1Var, Integer.valueOf(intValue & 14));
                    break;
                }
            case 1:
                cn2 cn2Var = (cn2) obj;
                ((Integer) obj2).getClass();
                ih1 ih1Var2 = (ih1) obj3;
                int intValue2 = ((Integer) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= ih1Var2.f(cn2Var) ? 4 : 2;
                }
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 131) != 130)) {
                    ih1Var2.X();
                    break;
                } else {
                    ab0Var.e(cn2Var, ih1Var2, Integer.valueOf(intValue2 & 14));
                    break;
                }
            default:
                ih1 ih1Var3 = (ih1) obj3;
                int intValue3 = ((Integer) obj4).intValue();
                ((ff) obj).getClass();
                if ((intValue3 & 48) == 0) {
                    intValue3 |= (intValue3 & 64) == 0 ? ih1Var3.f(obj2) : ih1Var3.h(obj2) ? 32 : 16;
                }
                if (!ih1Var3.U(intValue3 & 1, (intValue3 & 145) != 144)) {
                    ih1Var3.X();
                    break;
                } else {
                    ab0Var.e(obj2, ih1Var3, Integer.valueOf((intValue3 >> 3) & 14));
                    break;
                }
        }
        return t45Var;
    }
}
