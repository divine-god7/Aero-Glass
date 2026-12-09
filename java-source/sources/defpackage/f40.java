package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class f40 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ f40(int i, nn2 nn2Var, Object obj) {
        this.o = (byte) 4;
        this.q = nn2Var;
        this.p = i;
        this.r = obj;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.p;
        Object obj3 = this.r;
        Object obj4 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).intValue();
                n63.b((g53) obj4, (bg1) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((ab0) obj4).g(obj3, (ih1) obj, e44.Z(i) | 1);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                b33.a((yw3) obj4, (ab0) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((Integer) obj2).getClass();
                b33.b((yw3[]) obj4, (ab0) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                nn2 nn2Var = (nn2) obj4;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    nn2Var.d(i, obj3, ih1Var, 0);
                    break;
                }
            case 5:
                ((Integer) obj2).getClass();
                ((fl3) obj4).d(i, obj3, (ih1) obj, e44.Z(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                ux5.c((g53) obj4, (pg1) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                ((a25) obj4).a(obj3, (ih1) obj, e44.Z(i | 1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ f40(fl3 fl3Var, int i, Object obj, int i2) {
        this.o = (byte) 5;
        this.q = fl3Var;
        this.p = i;
        this.r = obj;
    }

    public /* synthetic */ f40(Object obj, Object obj2, int i, byte b) {
        this.o = b;
        this.q = obj;
        this.r = obj2;
        this.p = i;
    }
}
