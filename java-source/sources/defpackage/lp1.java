package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class lp1 implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ float p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ int r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ lp1(yf yfVar, boolean z, float f, zf1 zf1Var, bg1 bg1Var, int i) {
        this.s = yfVar;
        this.q = z;
        this.p = f;
        this.t = zf1Var;
        this.u = bg1Var;
        this.r = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.r;
        Object obj3 = this.u;
        Object obj4 = this.t;
        Object obj5 = this.s;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                int Z = e44.Z(i | 1);
                dq1.f((yf) obj5, this.q, this.p, (zf1) obj4, (bg1) obj3, (ih1) obj, Z);
                break;
            default:
                ((Integer) obj2).getClass();
                int Z2 = e44.Z(i | 1);
                bf4.a((ym4) obj5, (xe4) obj4, this.p, this.q, (g53) obj3, (ih1) obj, Z2);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ lp1(ym4 ym4Var, xe4 xe4Var, float f, boolean z, g53 g53Var, int i) {
        this.s = ym4Var;
        this.t = xe4Var;
        this.p = f;
        this.q = z;
        this.u = g53Var;
        this.r = i;
    }
}
