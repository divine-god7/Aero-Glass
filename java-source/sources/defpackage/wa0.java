package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class wa0 implements pg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ ab0 p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Boolean r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ int v;

    public /* synthetic */ wa0(ab0 ab0Var, Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, int i) {
        this.p = ab0Var;
        this.q = obj;
        this.r = bool;
        this.s = obj2;
        this.t = obj3;
        this.u = obj4;
        this.v = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.v;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                int Z = e44.Z(i) | 1;
                this.p.m(this.q, this.s, this.r, this.t, this.u, (ih1) obj, Z);
                break;
            default:
                ((Integer) obj2).getClass();
                int Z2 = e44.Z(i) | 1;
                this.p.h(this.q, this.r, this.s, this.t, this.u, (ih1) obj, Z2);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ wa0(ab0 ab0Var, Object obj, Object obj2, Boolean bool, Object obj3, Object obj4, int i) {
        this.p = ab0Var;
        this.q = obj;
        this.s = obj2;
        this.r = bool;
        this.t = obj3;
        this.u = obj4;
        this.v = i;
    }
}
