package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class mk implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ bk p;
    public final /* synthetic */ s32 q;
    public final /* synthetic */ g53 r;
    public final /* synthetic */ float s;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;

    public /* synthetic */ mk(Object obj, bk bkVar, s32 s32Var, g53 g53Var, float f, int i, byte b) {
        this.o = b;
        this.u = obj;
        this.p = bkVar;
        this.q = s32Var;
        this.r = g53Var;
        this.s = f;
        this.t = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.t;
        Object obj3 = this.u;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                int Z = e44.Z(i | 1);
                rk.e((xg4) obj3, this.p, this.q, this.r, this.s, (ih1) obj, Z);
                break;
            default:
                ((Integer) obj2).getClass();
                int Z2 = e44.Z(i | 1);
                rk.d((String) obj3, this.p, this.q, this.r, this.s, (ih1) obj, Z2);
                break;
        }
        return t45Var;
    }
}
