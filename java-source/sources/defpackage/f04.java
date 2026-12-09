package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class f04 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ g53 p;
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean r;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ f04(g53 g53Var, int i, int i2, byte b) {
        this.o = b;
        this.p = g53Var;
        this.q = i;
        this.r = i2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        boolean z = this.r;
        byte b2 = this.q;
        g53 g53Var = this.p;
        ih1 ih1Var = (ih1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case u42.s /* 0 */:
                j04.d(g53Var, ih1Var, e44.Z(b2 | 1), z ? 1 : 0);
                break;
            default:
                j04.c(g53Var, ih1Var, e44.Z(b2 | 1), z ? 1 : 0);
                break;
        }
        return t45Var;
    }
}
