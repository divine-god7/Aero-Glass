package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class bn0 extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 1;
    public boolean t;
    public /* synthetic */ Object u;
    public final /* synthetic */ bg1 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn0(ne0 ne0Var, bg1 bg1Var) {
        super(2, ne0Var);
        this.v = bg1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((bn0) r((ne0) obj2, (j15) obj)).t(t45Var);
            default:
                return ((bn0) r((ne0) obj2, (ai0) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                bn0 bn0Var = new bn0(ne0Var, this.v);
                bn0Var.u = obj;
                return bn0Var;
            default:
                bn0 bn0Var2 = new bn0(this.v, ne0Var);
                bn0Var2.u = obj;
                return bn0Var2;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        bg1 bg1Var = this.v;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (z) {
                    if (z) {
                        u42.R(obj);
                        return obj;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                this.t = true;
                Object k = bg1Var.k(this);
                return k == bi0Var ? bi0Var : k;
            default:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    if (((ai0) this.u).j().q(h15.p) != null) {
                        this.t = true;
                        Object k2 = bg1Var.k(this);
                        return k2 == bi0Var ? bi0Var : k2;
                    }
                    kp.w("Expected a TransactionElement in the CoroutineContext but none was found.");
                } else {
                    if (z2) {
                        u42.R(obj);
                        return obj;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn0(bg1 bg1Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = bg1Var;
    }
}
