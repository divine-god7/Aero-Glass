package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class g41 extends td2 implements pg1 {
    public final /* synthetic */ a25 p;
    public final /* synthetic */ zf1 q;
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g41(a25 a25Var, zf1 zf1Var, int i) {
        super(2);
        this.p = a25Var;
        this.q = zf1Var;
        this.r = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int Z = e44.Z(this.r | 1);
        o41.a(this.p, this.q, (ih1) obj, Z);
        return t45.a;
    }
}
