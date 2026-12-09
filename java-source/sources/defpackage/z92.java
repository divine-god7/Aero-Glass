package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class z92 extends pe0 {
    public byte r;
    public final /* synthetic */ pg1 s;
    public final /* synthetic */ ne0 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z92(ne0 ne0Var, rh0 rh0Var, pg1 pg1Var, ne0 ne0Var2) {
        super(ne0Var, rh0Var);
        this.s = pg1Var;
        this.t = ne0Var2;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.r;
        if (b != 0) {
            if (b != 1) {
                kp.w("This coroutine had already completed");
                return null;
            }
            this.r = (byte) 2;
            u42.R(obj);
            return obj;
        }
        this.r = (byte) 1;
        u42.R(obj);
        pg1 pg1Var = this.s;
        pg1Var.getClass();
        o35.l(2, pg1Var);
        return pg1Var.f(this.t, this);
    }
}
