package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class iv2 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ bv2 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iv2(bv2 bv2Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = bv2Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((iv2) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        bv2 bv2Var = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new iv2(bv2Var, ne0Var, (byte) 0);
            case 1:
                return new iv2(bv2Var, ne0Var, (byte) 1);
            default:
                return new iv2(bv2Var, ne0Var, (byte) 2);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        bv2 bv2Var = this.u;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    po0 W = o35.W(new gv2(bv2Var, (byte) 2));
                    m9 m9Var = new m9(bv2Var, (byte) 5);
                    this.t = true;
                    if (W.b(m9Var, this) == bi0Var) {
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
            case 1:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    this.t = true;
                    if (bv2Var.c(this) == bi0Var) {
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
            default:
                boolean z3 = this.t;
                if (!z3) {
                    u42.R(obj);
                    this.t = true;
                    if (bv2Var.e(this) == bi0Var) {
                        break;
                    }
                } else if (!z3) {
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
}
