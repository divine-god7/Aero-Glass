package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class xe0 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ float p;
    public final /* synthetic */ int q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ xe0(Object obj, si1 si1Var, s32 s32Var, float f, int i, byte b) {
        this.o = b;
        this.r = obj;
        this.s = si1Var;
        this.t = s32Var;
        this.p = f;
        this.q = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.q;
        Object obj3 = this.t;
        Object obj4 = this.s;
        Object obj5 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).intValue();
                int Z = e44.Z(i | 1);
                cg0.i((d52) obj5, (String) obj4, this.p, (zf1) obj3, (ih1) obj, Z);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int Z2 = e44.Z(i | 1);
                bf4.c((ym4) obj5, (xe4) obj4, this.p, (g53) obj3, (ih1) obj, Z2);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                int Z3 = e44.Z(i | 1);
                li5.b((md1) obj5, (si1) obj4, (s32) obj3, this.p, (ih1) obj, Z3);
                break;
            default:
                ((Integer) obj2).getClass();
                int Z4 = e44.Z(i | 1);
                fl5.l((bk) obj5, (si1) obj4, (s32) obj3, this.p, (ih1) obj, Z4);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ xe0(Object obj, Object obj2, float f, Object obj3, int i, byte b) {
        this.o = b;
        this.r = obj;
        this.s = obj2;
        this.p = f;
        this.t = obj3;
        this.q = i;
    }
}
