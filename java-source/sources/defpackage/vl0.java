package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class vl0 implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ int p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ vl0(a00 a00Var, xu1 xu1Var, boolean z, int i) {
        this.r = a00Var;
        this.s = xu1Var;
        this.q = z;
        this.p = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.p;
        Object obj3 = this.s;
        Object obj4 = this.r;
        boolean z = this.q;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                hm0.g((a00) obj4, (xu1) obj3, z, (ih1) obj, e44.Z(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                mt0.b((fu0) obj4, (g53) obj3, (ih1) obj, e44.Z(i | 1), z ? 1 : 0);
                break;
            default:
                ((Integer) obj2).getClass();
                hi6.a(z, (u14) obj4, (tu4) obj3, (ih1) obj, e44.Z(i | 1));
                break;
        }
        return t45Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vl0(fu0 fu0Var, g53 g53Var, int i, int i2) {
        this.r = fu0Var;
        this.s = g53Var;
        this.p = i;
        this.q = i2;
    }

    public /* synthetic */ vl0(boolean z, u14 u14Var, tu4 tu4Var, int i) {
        this.q = z;
        this.r = u14Var;
        this.s = tu4Var;
        this.p = i;
    }
}
