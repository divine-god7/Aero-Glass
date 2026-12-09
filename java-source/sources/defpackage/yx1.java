package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yx1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ gk2 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yx1(gk2 gk2Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = gk2Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((yx1) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        gk2 gk2Var = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new yx1(gk2Var, ne0Var, (byte) 0);
            case 1:
                return new yx1(gk2Var, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new yx1(gk2Var, ne0Var, (byte) 2);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new yx1(gk2Var, ne0Var, (byte) 3);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new yx1(gk2Var, ne0Var, (byte) 4);
            case 5:
                return new yx1(gk2Var, ne0Var, (byte) 5);
            case 6:
                return new yx1(gk2Var, ne0Var, (byte) 6);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return new yx1(gk2Var, ne0Var, (byte) 7);
            default:
                return new yx1(gk2Var, ne0Var, (byte) 8);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        gk2 gk2Var = this.u;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    this.t = true;
                    if (gk2Var.h0(true, this) == bi0Var) {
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
                    if (gk2Var.i0(this) == bi0Var) {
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
                boolean z3 = this.t;
                if (!z3) {
                    u42.R(obj);
                    this.t = true;
                    if (gk2Var.n0(this) == bi0Var) {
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
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                boolean z4 = this.t;
                if (!z4) {
                    u42.R(obj);
                    this.t = true;
                    if (gk2Var.K(this) == bi0Var) {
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
            case su3.LONG_FIELD_NUMBER /* 4 */:
                boolean z5 = this.t;
                if (!z5) {
                    u42.R(obj);
                    this.t = true;
                    if (gk2Var.I(this) == bi0Var) {
                        break;
                    }
                } else if (!z5) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                    break;
                }
                break;
            case 5:
                boolean z6 = this.t;
                if (!z6) {
                    u42.R(obj);
                    long currentTimeMillis = System.currentTimeMillis() + 604800000;
                    this.t = true;
                    if (gk2Var.O0(currentTimeMillis, this) == bi0Var) {
                        break;
                    }
                } else if (!z6) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                    break;
                }
                break;
            case 6:
                boolean z7 = this.t;
                if (!z7) {
                    u42.R(obj);
                    this.t = true;
                    if (gk2Var.y(true, this) == bi0Var) {
                        break;
                    }
                } else if (!z7) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                    break;
                }
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                boolean z8 = this.t;
                if (!z8) {
                    u42.R(obj);
                    this.t = true;
                    if (gk2Var.i0(this) == bi0Var) {
                        break;
                    }
                } else if (!z8) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                    break;
                }
                break;
            default:
                boolean z9 = this.t;
                if (!z9) {
                    u42.R(obj);
                    this.t = true;
                    if (gk2Var.K0(9, this) == bi0Var) {
                        break;
                    }
                } else if (!z9) {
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
