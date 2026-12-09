package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class b50 extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 0;
    public boolean t;
    public /* synthetic */ Object u;
    public final /* synthetic */ e50 v;
    public final /* synthetic */ ia1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b50(e50 e50Var, ia1 ia1Var, Object obj, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = e50Var;
        this.w = ia1Var;
        this.u = obj;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((b50) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        ia1 ia1Var = this.w;
        e50 e50Var = this.v;
        switch (b) {
            case u42.s /* 0 */:
                return new b50(e50Var, ia1Var, this.u, ne0Var);
            default:
                b50 b50Var = new b50(e50Var, ia1Var, ne0Var);
                b50Var.u = obj;
                return b50Var;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ia1 ia1Var = this.w;
        e50 e50Var = this.v;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    qg1 qg1Var = e50Var.s;
                    Object obj2 = this.u;
                    this.t = true;
                    if (qg1Var.e(ia1Var, obj2, this) == bi0Var) {
                        break;
                    }
                } else if (!z) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                    break;
                }
                break;
            default:
                ai0 ai0Var = (ai0) this.u;
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    ez3 ez3Var = new ez3();
                    ha1 ha1Var = e50Var.r;
                    d50 d50Var = new d50(ez3Var, ai0Var, e50Var, ia1Var);
                    this.u = null;
                    this.t = true;
                    if (ha1Var.b(d50Var, this) == bi0Var) {
                        break;
                    }
                } else if (!z2) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                    break;
                }
                break;
        }
        return bi0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b50(e50 e50Var, ia1 ia1Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = e50Var;
        this.w = ia1Var;
    }
}
