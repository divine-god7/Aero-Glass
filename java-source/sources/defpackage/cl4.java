package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class cl4 implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ short q;
    public final /* synthetic */ byte r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cl4(os0 os0Var, g53 g53Var, boolean z, int i, int i2) {
        this.s = os0Var;
        this.t = g53Var;
        this.p = z;
        this.q = i;
        this.r = i2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        short s = this.q;
        Object obj3 = this.t;
        Object obj4 = this.s;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                int Z = e44.Z(s | 1);
                xf6.k((String) obj4, this.p, (ab0) obj3, (ih1) obj, Z, this.r);
                break;
            default:
                ((Integer) obj2).getClass();
                int Z2 = e44.Z(s | 1);
                ez4.b((os0) obj4, (g53) obj3, this.p, (ih1) obj, Z2, this.r);
                break;
        }
        return t45Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cl4(String str, boolean z, ab0 ab0Var, int i, int i2) {
        this.s = str;
        this.p = z;
        this.t = ab0Var;
        this.q = i;
        this.r = i2;
    }
}
