package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class uz implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ uz(Object obj, int i, byte b) {
        this.o = b;
        this.q = obj;
        this.p = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.p;
        Object obj3 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).intValue();
                wz.a((g53) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case 1:
                o01 o01Var = (o01) obj3;
                float floatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                if (o01Var.e.h() == i) {
                    o01Var.a.i(floatValue);
                    break;
                }
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).intValue();
                or4.c((r12) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            default:
                fl3 fl3Var = (fl3) obj3;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    n92 b2 = fl3Var.b.J().b(i);
                    ((yk3) b2.c).b.n(jl3.a, Integer.valueOf(i - b2.a), ih1Var, 0);
                    break;
                }
        }
        return t45Var;
    }
}
