package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class bl4 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ bm4 p;
    public final /* synthetic */ s32 q;

    public /* synthetic */ bl4(bm4 bm4Var, s32 s32Var, byte b) {
        this.o = b;
        this.p = bm4Var;
        this.q = s32Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        bm4 bm4Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    xf6.b(bm4Var.g, (d52) uf2.b0.getValue(), this.q, 0.0f, ih1Var, 0, 8);
                    break;
                }
            default:
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    ih1Var2.X();
                    break;
                } else {
                    bk bkVar = bm4Var.f;
                    d52 d52Var = (d52) uf2.X.getValue();
                    float f = ip1.a;
                    xf6.b(bkVar, d52Var, this.q, 64.0f, ih1Var2, 0, 0);
                    break;
                }
        }
        return t45Var;
    }
}
