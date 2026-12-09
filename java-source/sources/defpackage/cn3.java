package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class cn3 extends rq4 implements bg1 {
    public final /* synthetic */ dn3 s;
    public final /* synthetic */ String t;
    public final /* synthetic */ bg1 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cn3(dn3 dn3Var, String str, bg1 bg1Var, ne0 ne0Var) {
        super(1, ne0Var);
        this.s = dn3Var;
        this.t = str;
        this.u = bg1Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        String str = this.t;
        bg1 bg1Var = this.u;
        return new cn3(this.s, str, bg1Var, (ne0) obj).t(t45.a);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        u42.R(obj);
        i54 E = this.s.b.E(this.t);
        try {
            Object k = this.u.k(E);
            b33.u(E, null);
            return k;
        } finally {
        }
    }
}
