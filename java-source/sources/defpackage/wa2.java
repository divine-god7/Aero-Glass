package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class wa2 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ int p;
    public final /* synthetic */ long q;
    public final /* synthetic */ byte r;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wa2(int i, long j, int i2, byte b) {
        this.o = b;
        this.p = i;
        this.q = j;
        this.r = i2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        byte b2 = this.r;
        long j = this.q;
        int i = this.p;
        ih1 ih1Var = (ih1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case u42.s /* 0 */:
                eb2.g(i, j, ih1Var, e44.Z(b2 | 1));
                break;
            default:
                eb2.j(i, j, ih1Var, e44.Z(b2 | 1));
                break;
        }
        return t45Var;
    }
}
