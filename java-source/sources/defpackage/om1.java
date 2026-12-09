package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class om1 implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ zf1 q;
    public final /* synthetic */ int r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ om1(d52 d52Var, String str, zf1 zf1Var, boolean z, g53 g53Var, int i) {
        this.s = d52Var;
        this.t = str;
        this.q = zf1Var;
        this.p = z;
        this.u = g53Var;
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
                rm1.g((d52) obj5, (String) obj4, this.q, this.p, (g53) obj3, (ih1) obj, Z);
                break;
            default:
                ((Integer) obj2).getClass();
                int Z2 = e44.Z(i | 1);
                li5.d(this.p, this.q, (bg1) obj5, (zf1) obj4, (ab0) obj3, (ih1) obj, Z2);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ om1(boolean z, zf1 zf1Var, bg1 bg1Var, zf1 zf1Var2, ab0 ab0Var, int i) {
        this.p = z;
        this.q = zf1Var;
        this.s = bg1Var;
        this.t = zf1Var2;
        this.u = ab0Var;
        this.r = i;
    }
}
