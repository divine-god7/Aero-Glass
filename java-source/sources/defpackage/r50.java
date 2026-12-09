package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class r50 implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ si1 p;
    public final /* synthetic */ g53 q;
    public final /* synthetic */ int r;
    public final /* synthetic */ byte s;
    public final /* synthetic */ Object t;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ r50(o50 o50Var, si1 si1Var, g53 g53Var, int i, int i2) {
        this.t = o50Var;
        this.p = si1Var;
        this.q = g53Var;
        this.s = i;
        this.r = i2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.r;
        Object obj3 = this.t;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                int Z = e44.Z(i | 1);
                y50.e((o50) obj3, this.p, this.q, this.s, (ih1) obj, Z);
                break;
            default:
                ((Integer) obj2).getClass();
                int Z2 = e44.Z(i | 1);
                rf3.d(this.p, this.q, (ab0) obj3, (ih1) obj, Z2, this.s);
                break;
        }
        return t45Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ r50(si1 si1Var, g53 g53Var, ab0 ab0Var, int i, int i2) {
        this.p = si1Var;
        this.q = g53Var;
        this.t = ab0Var;
        this.r = i;
        this.s = i2;
    }
}
