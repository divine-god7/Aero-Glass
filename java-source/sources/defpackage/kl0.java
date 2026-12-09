package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class kl0 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ j12 p;
    public final /* synthetic */ boolean q;

    public /* synthetic */ kl0(j12 j12Var, boolean z, byte b) {
        this.o = b;
        this.p = j12Var;
        this.q = z;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        t45 t45Var = t45.a;
        boolean z = this.q;
        j12 j12Var = this.p;
        a00 a00Var = (a00) obj;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                a00Var.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= ih1Var.f(a00Var) ? 4 : 2;
                }
                if (!ih1Var.U(intValue & 1, (intValue & 19) != 18)) {
                    ih1Var.X();
                    break;
                } else {
                    hm0.i(a00Var, j12Var.q, j12Var.r && z, j12Var.s, ih1Var, intValue & 14);
                    break;
                }
            default:
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                a00Var.getClass();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= ih1Var2.f(a00Var) ? 4 : 2;
                }
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 19) != 18)) {
                    ih1Var2.X();
                    break;
                } else {
                    hm0.c(a00Var, j12Var.g && z, j12Var.h, ih1Var2, intValue2 & 14);
                    break;
                }
        }
        return t45Var;
    }
}
