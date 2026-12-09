package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class d30 implements pg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ int p;
    public final /* synthetic */ long q;

    public /* synthetic */ d30(int i, int i2, long j) {
        this.p = i;
        this.q = j;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        long j = this.q;
        int i = this.p;
        ih1 ih1Var = (ih1) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case u42.s /* 0 */:
                int intValue = num.intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    g30.c(i, j, ih1Var, 0);
                    break;
                }
            default:
                num.getClass();
                g30.c(i, j, ih1Var, e44.Z(1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ d30(int i, long j) {
        this.p = i;
        this.q = j;
    }
}
