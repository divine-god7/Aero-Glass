package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class zk4 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ af1 p;
    public final /* synthetic */ s32 q;

    public /* synthetic */ zk4(af1 af1Var, s32 s32Var, byte b) {
        this.o = b;
        this.p = af1Var;
        this.q = s32Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        af1 af1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                uk ukVar = af1Var.b;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    xg4 xg4Var = new xg4(ukVar.c, ukVar.a, af1Var.a);
                    bk bkVar = new bk(ukVar, af1Var.d, null, 0.0f, 0L, null, 0L, 1020);
                    float f = ip1.a;
                    rk.e(xg4Var, bkVar, this.q, null, 64.0f, ih1Var, 0);
                    break;
                }
            default:
                uk ukVar2 = af1Var.b;
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    ih1Var2.X();
                    break;
                } else {
                    xg4 xg4Var2 = new xg4(ukVar2.c, ukVar2.a, af1Var.a);
                    bk bkVar2 = new bk(ukVar2, af1Var.d, null, 0.0f, 0L, null, 0L, 1020);
                    float f2 = ip1.a;
                    rk.e(xg4Var2, bkVar2, this.q, null, 64.0f, ih1Var2, 0);
                    break;
                }
        }
        return t45Var;
    }
}
