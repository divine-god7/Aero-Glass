package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class qk5 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ vq1 p;
    public final /* synthetic */ si1 q;
    public final /* synthetic */ dn1 r;

    public /* synthetic */ qk5(vq1 vq1Var, si1 si1Var, dn1 dn1Var, byte b) {
        this.o = b;
        this.p = vq1Var;
        this.q = si1Var;
        this.r = dn1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        vq1 vq1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    ps1.r(vq1Var.b, this.q, th4.c, null, null, vq1Var.c, this.r, ih1Var, 384, 0);
                    break;
                }
            default:
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    ih1Var2.X();
                    break;
                } else {
                    ps1.r(vq1Var.b, this.q, th4.c, null, null, vq1Var.c, this.r, ih1Var2, 384, 0);
                    break;
                }
        }
        return t45Var;
    }
}
