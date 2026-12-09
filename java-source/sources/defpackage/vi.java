package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class vi implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ vi(bk bkVar, fw3 fw3Var, boolean z, s32 s32Var, pg1 pg1Var, pg1 pg1Var2, int i) {
        this.o = (byte) 0;
        this.t = bkVar;
        this.u = fw3Var;
        this.s = z;
        this.p = s32Var;
        this.q = pg1Var;
        this.r = pg1Var2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj3 = this.r;
        Object obj4 = this.q;
        Object obj5 = this.p;
        Object obj6 = this.u;
        Object obj7 = this.t;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                int Z = e44.Z(1);
                mj.d((bk) obj7, (fw3) obj6, this.s, (s32) obj5, (pg1) obj4, (pg1) obj3, (ih1) obj, Z);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int Z2 = e44.Z(196609);
                mj.h((s52) obj7, (rp3) obj6, (s32) obj5, (pg1) obj4, (pg1) obj3, this.s, (ih1) obj, Z2);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                int Z3 = e44.Z(1);
                cg0.f((kg0) obj7, (da1) obj6, (si1) obj5, (te0) obj4, this.s, (zf1) obj3, (ih1) obj, Z3);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((Integer) obj2).getClass();
                int Z4 = e44.Z(65);
                rf3.k((ym4) obj7, (ve4) obj6, (x42) obj5, this.s, (pg1) obj4, (zf1) obj3, (ih1) obj, Z4);
                break;
            default:
                ((Integer) obj2).getClass();
                int Z5 = e44.Z(196615);
                xf6.f((String) obj7, (bg1) obj6, (zf1) obj5, (String) obj4, (qc1) obj3, this.s, (ih1) obj, Z5);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ vi(kg0 kg0Var, da1 da1Var, si1 si1Var, te0 te0Var, boolean z, zf1 zf1Var, int i) {
        this.o = (byte) 2;
        this.t = kg0Var;
        this.u = da1Var;
        this.p = si1Var;
        this.q = te0Var;
        this.s = z;
        this.r = zf1Var;
    }

    public /* synthetic */ vi(ym4 ym4Var, ve4 ve4Var, x42 x42Var, boolean z, pg1 pg1Var, zf1 zf1Var, int i) {
        this.o = (byte) 3;
        this.t = ym4Var;
        this.u = ve4Var;
        this.p = x42Var;
        this.s = z;
        this.q = pg1Var;
        this.r = zf1Var;
    }

    public /* synthetic */ vi(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z, int i, byte b) {
        this.o = b;
        this.t = obj;
        this.u = obj2;
        this.p = obj3;
        this.q = obj4;
        this.r = obj5;
        this.s = z;
    }
}
