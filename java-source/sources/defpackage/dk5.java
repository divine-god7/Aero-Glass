package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dk5 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public /* synthetic */ Object u;
    public final /* synthetic */ yy1 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dk5(yy1 yy1Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = yy1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        gk2 gk2Var = (gk2) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((dk5) r(ne0Var, gk2Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        yy1 yy1Var = this.v;
        switch (b) {
            case u42.s /* 0 */:
                dk5 dk5Var = new dk5(yy1Var, ne0Var, (byte) 0);
                dk5Var.u = obj;
                return dk5Var;
            case 1:
                dk5 dk5Var2 = new dk5(yy1Var, ne0Var, (byte) 1);
                dk5Var2.u = obj;
                return dk5Var2;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                dk5 dk5Var3 = new dk5(yy1Var, ne0Var, (byte) 2);
                dk5Var3.u = obj;
                return dk5Var3;
            default:
                dk5 dk5Var4 = new dk5(yy1Var, ne0Var, (byte) 3);
                dk5Var4.u = obj;
                return dk5Var4;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        yy1 yy1Var = this.v;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                gk2 gk2Var = (gk2) this.u;
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    this.u = null;
                    this.t = true;
                    if (gk2Var.E(yy1Var, this) == bi0Var) {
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
                gk2 gk2Var2 = (gk2) this.u;
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    this.u = null;
                    this.t = true;
                    if (gk2Var2.o0(yy1Var, this) == bi0Var) {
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
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                gk2 gk2Var3 = (gk2) this.u;
                boolean z3 = this.t;
                if (!z3) {
                    u42.R(obj);
                    this.u = null;
                    this.t = true;
                    if (gk2Var3.w0(yy1Var, this) == bi0Var) {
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
            default:
                gk2 gk2Var4 = (gk2) this.u;
                boolean z4 = this.t;
                if (!z4) {
                    u42.R(obj);
                    this.u = null;
                    this.t = true;
                    if (gk2Var4.x0(yy1Var, this) == bi0Var) {
                        break;
                    }
                } else if (!z4) {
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
