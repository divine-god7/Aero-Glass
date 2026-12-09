package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class tk4 implements qg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ nu p;
    public final /* synthetic */ bm4 q;
    public final /* synthetic */ s32 r;

    public /* synthetic */ tk4(nu nuVar, bm4 bm4Var, s32 s32Var) {
        this.p = nuVar;
        this.q = bm4Var;
        this.r = s32Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        t45 t45Var = t45.a;
        s32 s32Var = this.r;
        bm4 bm4Var = this.q;
        nu nuVar = this.p;
        cn2 cn2Var = (cn2) obj;
        ih1 ih1Var = (ih1) obj2;
        switch (b) {
            case u42.s /* 0 */:
                int intValue = ((Integer) obj3).intValue();
                cn2Var.getClass();
                if (!ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                    ih1Var.X();
                    break;
                } else {
                    xf6.k(ho4.d(2131756072, ih1Var), false, d7.I(-706225326, new xk4(bm4Var, nuVar, s32Var), ih1Var), ih1Var, 384, 2);
                    break;
                }
            default:
                int intValue2 = ((Integer) obj3).intValue();
                cn2Var.getClass();
                if (!ih1Var.U(intValue2 & 1, (intValue2 & 17) != 16)) {
                    ih1Var.X();
                    break;
                } else {
                    xf6.k(ho4.d(2131756061, ih1Var), false, d7.I(-1087687315, new xk4(nuVar, bm4Var, s32Var), ih1Var), ih1Var, 384, 2);
                    break;
                }
        }
        return t45Var;
    }

    public /* synthetic */ tk4(bm4 bm4Var, nu nuVar, s32 s32Var) {
        this.q = bm4Var;
        this.p = nuVar;
        this.r = s32Var;
    }
}
