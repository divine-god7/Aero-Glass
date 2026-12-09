package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ek5 extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 1;
    public boolean t;
    public /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek5(pg1 pg1Var, jk5 jk5Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = pg1Var;
        this.v = jk5Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((ek5) r((ne0) obj2, (gk2) obj)).t(t45Var);
            default:
                return ((ek5) r((ne0) obj2, (ai0) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.v;
        switch (b) {
            case u42.s /* 0 */:
                ek5 ek5Var = new ek5((ww4) obj2, ne0Var);
                ek5Var.u = obj;
                return ek5Var;
            default:
                return new ek5((pg1) this.u, (jk5) obj2, ne0Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        Object obj2 = this.v;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                gk2 gk2Var = (gk2) this.u;
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    this.u = null;
                    this.t = true;
                    if (gk2Var.z0((ww4) obj2, this) == bi0Var) {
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
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    pg1 pg1Var = (pg1) this.u;
                    gk2 gk2Var2 = ((jk5) obj2).c;
                    this.t = true;
                    if (pg1Var.f(gk2Var2, this) == bi0Var) {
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
    public ek5(ww4 ww4Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = ww4Var;
    }
}
