package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class r42 extends rq4 implements rg1 {
    public /* synthetic */ xf2 s;
    public /* synthetic */ boolean t;
    public /* synthetic */ Integer u;
    public final /* synthetic */ s42 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r42(s42 s42Var, ne0 ne0Var) {
        super(4, ne0Var);
        this.v = s42Var;
    }

    @Override // defpackage.rg1
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean booleanValue = ((Boolean) obj2).booleanValue();
        r42 r42Var = new r42(this.v, (ne0) obj4);
        r42Var.s = (xf2) obj;
        r42Var.t = booleanValue;
        r42Var.u = (Integer) obj3;
        return r42Var.t(t45.a);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        xf2 xf2Var = this.s;
        boolean z = this.t;
        Integer num = this.u;
        u42.R(obj);
        return this.v.a(xf2Var, z, num);
    }
}
