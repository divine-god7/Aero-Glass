package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class h10 extends pe0 {
    public /* synthetic */ Object r;
    public final /* synthetic */ i10 s;
    public int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h10(i10 i10Var, pe0 pe0Var) {
        super(pe0Var);
        this.s = i10Var;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        this.r = obj;
        this.t |= Integer.MIN_VALUE;
        Object G = this.s.G(null, 0, 0L, this);
        return G == bi0.o ? G : new h50(G);
    }
}
