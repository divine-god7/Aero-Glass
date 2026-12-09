package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ji1 implements pg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ String p;
    public final /* synthetic */ zf1 q;

    public /* synthetic */ ji1(zf1 zf1Var, String str, int i) {
        this.q = zf1Var;
        this.p = str;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                uy6.a(this.q, this.p, (ih1) obj, e44.Z(1));
                break;
            default:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    vl1.c(ho4.d(2131755631, ih1Var), kp0.V(d53.a, "settingsHomeApp"), this.p, this.q, true, (d52) uf2.d0.getValue(), re4.v, null, null, ih1Var, 1597488, 384);
                    break;
                }
        }
        return t45Var;
    }

    public /* synthetic */ ji1(String str, zf1 zf1Var) {
        this.p = str;
        this.q = zf1Var;
    }
}
