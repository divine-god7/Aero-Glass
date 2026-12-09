package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class p4 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ p4(nn2 nn2Var, Object obj, int i, Object obj2, int i2) {
        this.o = (byte) 2;
        this.q = nn2Var;
        this.r = obj;
        this.p = i;
        this.s = obj2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        int i = this.p;
        Object obj3 = this.s;
        Object obj4 = this.r;
        t45 t45Var = t45.a;
        Object obj5 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                b33.m((el1) obj5, (or2) obj4, (mo1) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((ab0) obj5).i(obj4, obj3, (ih1) obj, e44.Z(i) | 1);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                int Z = e44.Z(1);
                ux5.b((nn2) obj5, this.r, this.p, this.s, (ih1) obj, Z);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((Integer) obj2).getClass();
                ((fp2) obj5).b(obj4, (ab0) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((Integer) obj2).intValue();
                b33.h((br2) obj5, (fr2) obj4, (bg1) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case 5:
                ((Integer) obj2).intValue();
                b33.k((br2) obj5, (jr2) obj4, (bg1) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                ((u54) obj5).b(obj4, (ab0) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                ux5.d((gp4) obj5, (g53) obj4, (pg1) obj3, (ih1) obj, e44.Z(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                fl5.d((nm4) obj5, (tl3) obj4, (bg1) obj3, (ih1) obj, e44.Z(i | 1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ p4(byte b, int i, Object obj, Object obj2, Object obj3) {
        this.o = b;
        this.q = obj;
        this.r = obj2;
        this.s = obj3;
        this.p = i;
    }
}
