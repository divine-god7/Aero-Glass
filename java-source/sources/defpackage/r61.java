package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class r61 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ a00 p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ int r;

    public /* synthetic */ r61(a00 a00Var, boolean z, int i, byte b) {
        this.o = b;
        this.p = a00Var;
        this.q = z;
        this.r = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.r;
        boolean z = this.q;
        a00 a00Var = this.p;
        ih1 ih1Var = (ih1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case u42.s /* 0 */:
                t61.j(a00Var, z, ih1Var, e44.Z(i | 1));
                break;
            case 1:
                t61.g(a00Var, z, ih1Var, e44.Z(i | 1));
                break;
            default:
                t61.k(a00Var, z, ih1Var, e44.Z(i | 1));
                break;
        }
        return t45Var;
    }
}
