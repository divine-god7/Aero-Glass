package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class je0 implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ g53 p;
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ je0(g53 g53Var, ge0 ge0Var, bg1 bg1Var, int i, int i2) {
        this.p = g53Var;
        this.r = ge0Var;
        this.s = bg1Var;
        this.q = i2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        Object obj3 = this.r;
        t45 t45Var = t45.a;
        Object obj4 = this.s;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                int Z = e44.Z(1);
                le0.b(this.p, (ge0) obj3, (bg1) obj4, (ih1) obj, Z, this.q);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int Z2 = e44.Z(this.q | 1);
                ps1.O((zb3) obj3, (x33) obj4, this.p, (ih1) obj, Z2);
                break;
            default:
                ((Integer) obj2).getClass();
                int Z3 = e44.Z(385);
                cr4.a(this.r, this.p, (ab0) obj4, (ih1) obj, Z3, this.q);
                break;
        }
        return t45Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ je0(zb3 zb3Var, x33 x33Var, g53 g53Var, int i) {
        this.r = zb3Var;
        this.s = x33Var;
        this.p = g53Var;
        this.q = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ je0(Object obj, g53 g53Var, ab0 ab0Var, int i, int i2) {
        this.r = obj;
        this.p = g53Var;
        this.s = ab0Var;
        this.q = i2;
    }
}
