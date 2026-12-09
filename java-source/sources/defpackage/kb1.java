package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kb1 extends rq4 implements pg1 {
    public /* synthetic */ int s;

    public kb1() {
        super(2, null);
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((kb1) r((ne0) obj2, Integer.valueOf(((Number) obj).intValue()))).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        kb1 kb1Var = new kb1(2, ne0Var);
        kb1Var.s = ((Number) obj).intValue();
        return kb1Var;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        int i = this.s;
        u42.R(obj);
        return Boolean.valueOf(i > 0);
    }
}
