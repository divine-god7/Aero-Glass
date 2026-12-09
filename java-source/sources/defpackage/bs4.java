package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bs4 extends rq4 implements pg1 {
    public boolean s;
    public /* synthetic */ Object t;
    public final /* synthetic */ ct3 u;
    public final /* synthetic */ bg1 v;
    public final /* synthetic */ bg1 w;
    public final /* synthetic */ qg1 x;
    public final /* synthetic */ bg1 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs4(ct3 ct3Var, bg1 bg1Var, bg1 bg1Var2, qg1 qg1Var, bg1 bg1Var3, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = ct3Var;
        this.v = bg1Var;
        this.w = bg1Var2;
        this.x = qg1Var;
        this.y = bg1Var3;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((bs4) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        bs4 bs4Var = new bs4(this.u, this.v, this.w, this.x, this.y, ne0Var);
        bs4Var.t = obj;
        return bs4Var;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z = this.s;
        if (!z) {
            u42.R(obj);
            ai0 ai0Var = (ai0) this.t;
            ct3 ct3Var = this.u;
            as4 as4Var = new as4(ai0Var, new bv3(ct3Var), this.v, this.w, this.x, this.y, null);
            this.s = true;
            Object b = jy6.b(ct3Var, as4Var, this);
            bi0 bi0Var = bi0.o;
            if (b == bi0Var) {
                return bi0Var;
            }
        } else {
            if (!z) {
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            u42.R(obj);
        }
        return t45.a;
    }
}
