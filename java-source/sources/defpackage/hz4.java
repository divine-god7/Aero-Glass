package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class hz4 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ int p;
    public final /* synthetic */ int q;
    public final /* synthetic */ long r;
    public final /* synthetic */ Object s;

    public /* synthetic */ hz4(d52 d52Var, int i, int i2, long j, int i3) {
        this.o = (byte) 2;
        this.s = d52Var;
        this.p = i;
        this.q = i2;
        this.r = j;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj3 = this.s;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                int Z = e44.Z(1);
                ih6.e(this.p, this.q, this.r, (uz4) obj3, (ih1) obj, Z);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int Z2 = e44.Z(1);
                ih6.e(this.p, this.q, this.r, (uz4) obj3, (ih1) obj, Z2);
                break;
            default:
                ((Integer) obj2).getClass();
                int Z3 = e44.Z(1);
                ac5.a((d52) obj3, this.p, this.q, this.r, (ih1) obj, Z3);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ hz4(int i, int i2, long j, uz4 uz4Var, int i3, byte b) {
        this.o = b;
        this.p = i;
        this.q = i2;
        this.r = j;
        this.s = uz4Var;
    }
}
