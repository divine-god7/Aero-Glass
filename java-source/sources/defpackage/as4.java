package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class as4 extends j24 implements pg1 {
    public boolean q;
    public /* synthetic */ Object r;
    public final /* synthetic */ ai0 s;
    public final /* synthetic */ bv3 t;
    public final /* synthetic */ bg1 u;
    public final /* synthetic */ bg1 v;
    public final /* synthetic */ qg1 w;
    public final /* synthetic */ bg1 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public as4(ai0 ai0Var, bv3 bv3Var, bg1 bg1Var, bg1 bg1Var2, qg1 qg1Var, bg1 bg1Var3, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = ai0Var;
        this.t = bv3Var;
        this.u = bg1Var;
        this.v = bg1Var2;
        this.w = qg1Var;
        this.x = bg1Var3;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((as4) r((ne0) obj2, (wq4) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        as4 as4Var = new as4(this.s, this.t, this.u, this.v, this.w, this.x, ne0Var);
        as4Var.r = obj;
        return as4Var;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z = this.q;
        if (!z) {
            u42.R(obj);
            wq4 wq4Var = (wq4) this.r;
            this.q = true;
            Object g = gs4.g(wq4Var, this.s, this.t, this.u, this.v, this.w, this.x, this);
            bi0 bi0Var = bi0.o;
            if (g == bi0Var) {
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
