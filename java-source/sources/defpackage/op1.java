package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class op1 implements pg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ int p;
    public final /* synthetic */ float q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ lg1 v;
    public final /* synthetic */ Object w;

    public /* synthetic */ op1(yf yfVar, z22 z22Var, float f, String str, String str2, bg1 bg1Var, bg1 bg1Var2, int i) {
        this.r = yfVar;
        this.s = z22Var;
        this.q = f;
        this.t = str;
        this.u = str2;
        this.v = bg1Var;
        this.w = bg1Var2;
        this.p = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj3 = this.w;
        lg1 lg1Var = this.v;
        Object obj4 = this.u;
        Object obj5 = this.t;
        Object obj6 = this.s;
        Object obj7 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                int Z = e44.Z(this.p | 1);
                dq1.b((yf) obj7, (z22) obj6, this.q, (String) obj5, (String) obj4, (bg1) lg1Var, (bg1) obj3, (ih1) obj, Z);
                break;
            default:
                ((Integer) obj2).getClass();
                int Z2 = e44.Z(1);
                ng3.c((md1) obj7, this.p, (si1) obj6, (s32) obj5, this.q, (pg1) obj4, (pg1) lg1Var, (g53) obj3, (ih1) obj, Z2);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ op1(md1 md1Var, int i, si1 si1Var, s32 s32Var, float f, pg1 pg1Var, pg1 pg1Var2, g53 g53Var, int i2) {
        this.r = md1Var;
        this.p = i;
        this.s = si1Var;
        this.t = s32Var;
        this.q = f;
        this.u = pg1Var;
        this.v = pg1Var2;
        this.w = g53Var;
    }
}
