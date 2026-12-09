package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pe extends rq4 implements bg1 {
    public final /* synthetic */ re s;
    public final /* synthetic */ Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pe(re reVar, Object obj, ne0 ne0Var) {
        super(1, ne0Var);
        this.s = reVar;
        this.t = obj;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        pe peVar = new pe(this.s, this.t, (ne0) obj);
        t45 t45Var = t45.a;
        peVar.t(t45Var);
        return t45Var;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        u42.R(obj);
        re reVar = this.s;
        reVar.c();
        Object b = reVar.b(this.t);
        reVar.c.p.setValue(b);
        reVar.e.setValue(b);
        return t45.a;
    }
}
