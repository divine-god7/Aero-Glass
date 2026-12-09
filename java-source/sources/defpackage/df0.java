package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class df0 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ int q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ df0(String str, boolean z, n32 n32Var, int i, zf1 zf1Var, int i2) {
        this.o = (byte) 1;
        this.r = str;
        this.p = z;
        this.s = n32Var;
        this.q = i;
        this.t = zf1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        int i = this.q;
        t45 t45Var = t45.a;
        Object obj3 = this.t;
        Object obj4 = this.s;
        Object obj5 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                int Z = e44.Z(i | 1);
                cg0.n((re0) obj5, this.p, (pg1) obj4, (ab0) obj3, (ih1) obj, Z);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int Z2 = e44.Z(1);
                wm0.e((String) obj5, this.p, (n32) obj4, this.q, (zf1) obj3, (ih1) obj, Z2);
                break;
            default:
                ((Integer) obj2).getClass();
                int Z3 = e44.Z(i | 1);
                rj1.a((String) obj5, this.p, (si1) obj4, (yf) obj3, (ih1) obj, Z3);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ df0(Object obj, Object obj2, Object obj3, boolean z, int i, byte b) {
        this.o = b;
        this.r = obj;
        this.p = z;
        this.s = obj2;
        this.t = obj3;
        this.q = i;
    }
}
