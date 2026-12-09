package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xe extends td2 implements pg1 {
    public final /* synthetic */ byte p = 1;
    public final /* synthetic */ a25 q;
    public final /* synthetic */ bg1 r;
    public final /* synthetic */ g53 s;
    public final /* synthetic */ ab0 t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xe(a25 a25Var, bg1 bg1Var, g53 g53Var, t41 t41Var, u51 u51Var, ab0 ab0Var, int i) {
        super(2);
        this.q = a25Var;
        this.r = bg1Var;
        this.s = g53Var;
        this.v = t41Var;
        this.w = u51Var;
        this.t = ab0Var;
        this.u = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.p;
        t45 t45Var = t45.a;
        int i = this.u;
        Object obj3 = this.w;
        Object obj4 = this.v;
        switch (b) {
            case u42.s /* 0 */:
                ((Number) obj2).intValue();
                int Z = e44.Z(i | 1);
                a25 a25Var = this.q;
                g53 g53Var = this.s;
                bg1 bg1Var = this.r;
                gj0.c(a25Var, g53Var, bg1Var, (bg1) obj4, (bg1) obj3, this.t, (ih1) obj, Z);
                break;
            default:
                ((Number) obj2).intValue();
                int Z2 = e44.Z(i | 1);
                a25 a25Var2 = this.q;
                bg1 bg1Var2 = this.r;
                g53 g53Var2 = this.s;
                e44.d(a25Var2, bg1Var2, g53Var2, (t41) obj4, (u51) obj3, this.t, (ih1) obj, Z2);
                break;
        }
        return t45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xe(a25 a25Var, g53 g53Var, bg1 bg1Var, bg1 bg1Var2, bg1 bg1Var3, ab0 ab0Var, int i) {
        super(2);
        this.q = a25Var;
        this.s = g53Var;
        this.r = bg1Var;
        this.v = bg1Var2;
        this.w = bg1Var3;
        this.t = ab0Var;
        this.u = i;
    }
}
