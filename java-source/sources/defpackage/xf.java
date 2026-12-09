package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xf extends td2 implements qg1 {
    public final /* synthetic */ yf p;
    public final /* synthetic */ t41 q;
    public final /* synthetic */ u51 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xf(yf yfVar, t41 t41Var, u51 u51Var) {
        super(3);
        this.p = yfVar;
        this.q = t41Var;
        this.r = u51Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        ih1 ih1Var = (ih1) obj2;
        ((Number) obj3).intValue();
        ih1Var.d0(1840112047);
        g53 f = ((g53) obj).f(o41.b(this.p.c(), this.q, this.r, null, "animateEnterExit", ih1Var, 0, 28));
        ih1Var.q(false);
        return f;
    }
}
