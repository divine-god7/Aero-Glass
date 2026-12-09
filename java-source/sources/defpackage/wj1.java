package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wj1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ gk2 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj1(boolean z, gk2 gk2Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 1;
        this.u = z;
        this.v = gk2Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((wj1) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        boolean z = this.u;
        gk2 gk2Var = this.v;
        switch (b) {
            case u42.s /* 0 */:
                return new wj1(gk2Var, z, ne0Var, (byte) 0);
            case 1:
                return new wj1(z, gk2Var, ne0Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new wj1(gk2Var, z, ne0Var, (byte) 2);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new wj1(gk2Var, z, ne0Var, (byte) 3);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new wj1(gk2Var, z, ne0Var, (byte) 4);
            case 5:
                return new wj1(gk2Var, z, ne0Var, (byte) 5);
            case 6:
                return new wj1(gk2Var, z, ne0Var, (byte) 6);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return new wj1(gk2Var, z, ne0Var, (byte) 7);
            default:
                return new wj1(gk2Var, z, ne0Var, (byte) 8);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        boolean z = this.u;
        gk2 gk2Var = this.v;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    this.t = true;
                    if (gk2Var.q0(z, this) == bi0Var) {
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
            case 1:
                boolean z3 = this.t;
                if (!z3) {
                    u42.R(obj);
                    if (z) {
                        this.t = true;
                        if (gk2Var.x(false, this) == bi0Var) {
                            break;
                        }
                    }
                } else if (!z3) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                    break;
                }
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                boolean z4 = this.t;
                if (!z4) {
                    u42.R(obj);
                    this.t = true;
                    if (gk2Var.z(z, this) == bi0Var) {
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
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                boolean z5 = this.t;
                if (!z5) {
                    u42.R(obj);
                    this.t = true;
                    if (gk2Var.H0(z, this) == bi0Var) {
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
            case su3.LONG_FIELD_NUMBER /* 4 */:
                boolean z6 = this.t;
                if (!z6) {
                    u42.R(obj);
                    this.t = true;
                    if (gk2Var.f0(z, this) == bi0Var) {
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
            case 5:
                boolean z7 = this.t;
                if (!z7) {
                    u42.R(obj);
                    this.t = true;
                    if (gk2Var.e0(z, this) == bi0Var) {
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
            case 6:
                boolean z8 = this.t;
                if (!z8) {
                    u42.R(obj);
                    this.t = true;
                    if (gk2Var.y(z, this) == bi0Var) {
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
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                boolean z9 = this.t;
                if (!z9) {
                    u42.R(obj);
                    this.t = true;
                    if (gk2Var.s0(z, this) == bi0Var) {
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
            default:
                boolean z10 = this.t;
                if (!z10) {
                    u42.R(obj);
                    this.t = true;
                    if (gk2Var.h0(z, this) == bi0Var) {
                        break;
                    }
                } else if (!z10) {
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
    public /* synthetic */ wj1(gk2 gk2Var, boolean z, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = gk2Var;
        this.u = z;
    }
}
