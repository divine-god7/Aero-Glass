package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class y92 extends i24 {
    public byte p;
    public final /* synthetic */ pg1 q;
    public final /* synthetic */ ne0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y92(ne0 ne0Var, ne0 ne0Var2, pg1 pg1Var) {
        super(ne0Var);
        this.q = pg1Var;
        this.r = ne0Var2;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.p;
        if (b != 0) {
            if (b != 1) {
                kp.w("This coroutine had already completed");
                return null;
            }
            this.p = (byte) 2;
            u42.R(obj);
            return obj;
        }
        this.p = (byte) 1;
        u42.R(obj);
        pg1 pg1Var = this.q;
        pg1Var.getClass();
        o35.l(2, pg1Var);
        return pg1Var.f(this.r, this);
    }
}
