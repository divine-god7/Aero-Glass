package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class wr1 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ zb3 p;
    public final /* synthetic */ x33 q;
    public final /* synthetic */ long r;
    public final /* synthetic */ byte s;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wr1(zb3 zb3Var, x33 x33Var, long j, int i, byte b) {
        this.o = b;
        this.p = zb3Var;
        this.q = x33Var;
        this.r = j;
        this.s = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        byte b2 = this.s;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                int Z = e44.Z(b2 | 1);
                ps1.q(this.p, this.q, this.r, (ih1) obj, Z);
                break;
            default:
                ((Integer) obj2).getClass();
                int Z2 = e44.Z(b2 | 1);
                ps1.K(this.p, this.q, this.r, (ih1) obj, Z2);
                break;
        }
        return t45Var;
    }
}
