package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ls0 implements qg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ fu0 p;
    public final /* synthetic */ d52 q;

    public /* synthetic */ ls0(fu0 fu0Var, d52 d52Var) {
        this.p = fu0Var;
        this.q = d52Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (!ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                    ih1Var.X();
                    break;
                } else {
                    r32.a(this.q, null, th4.k(d53.a, 24.0f * this.p.a), 0L, ih1Var, 48, 8);
                    break;
                }
            default:
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 17) != 16)) {
                    ih1Var2.X();
                    break;
                } else {
                    mt0.d(this.p, this.q, 0.0f, 0.0f, 18.0f, null, 0L, ih1Var2, 28032, 48);
                    break;
                }
        }
        return t45Var;
    }

    public /* synthetic */ ls0(d52 d52Var, fu0 fu0Var) {
        this.q = d52Var;
        this.p = fu0Var;
    }
}
