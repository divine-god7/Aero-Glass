package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class uq0 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ uq0(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj4 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                long j = ((b80) obj).a;
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 6) == 0) {
                    intValue |= ih1Var.e(j) ? 4 : 2;
                }
                if (!ih1Var.U(intValue & 1, (intValue & 19) != 18)) {
                    ih1Var.X();
                    break;
                } else {
                    vq0.b(((ot4) obj4).c, j, ih1Var, (intValue << 3) & 112);
                    break;
                }
            default:
                ((Number) obj3).intValue();
                ((ab0) obj4).f((ih1) obj2, 0);
                break;
        }
        return t45Var;
    }
}
