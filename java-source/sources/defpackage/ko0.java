package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ko0 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ Object u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ko0(boolean z, pm3 pm3Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 4;
        this.t = z;
        this.u = pm3Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((ko0) r((ne0) obj2, (ia1) obj)).t(t45Var);
            case 1:
                return ((ko0) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ((ko0) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return ((ko0) r((ne0) obj2, (ai0) obj)).t(t45Var);
            default:
                ((ko0) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return t45Var;
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new ko0(obj2, ne0Var, (byte) 0);
            case 1:
                return new ko0(obj2, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new ko0(obj2, ne0Var, (byte) 2);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new ko0(obj2, ne0Var, (byte) 3);
            default:
                return new ko0(this.t, (pm3) obj2, ne0Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        Object obj2 = this.u;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    this.t = true;
                    if (((ep0) obj2).f(this) == bi0Var) {
                        break;
                    }
                } else if (!z) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                }
                break;
            case 1:
                tm3 tm3Var = ((b32) obj2).a;
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    if (((String) tm3Var.getValue()) != null) {
                        this.t = true;
                        if (w70.y(2000L, this) == bi0Var) {
                            break;
                        }
                    }
                    break;
                } else if (!z2) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                }
                tm3Var.setValue(null);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                boolean z3 = this.t;
                if (!z3) {
                    u42.R(obj);
                    this.t = true;
                    if (((h35) obj2).e(this) == bi0Var) {
                        break;
                    }
                } else if (!z3) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                }
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ya5 ya5Var = (ya5) obj2;
                boolean z4 = this.t;
                if (!z4) {
                    u42.R(obj);
                    ha1 z5 = w70.z(new ya1(ya5Var.b.b, (byte) 4));
                    uo0 uo0Var = new uo0(ya5Var, (byte) 6);
                    this.t = true;
                    if (z5.b(uo0Var, this) == bi0Var) {
                        break;
                    }
                } else if (!z4) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                }
                break;
            default:
                u42.R(obj);
                if (!this.t) {
                    ((pm3) obj2).i(0.0f);
                    break;
                }
                break;
        }
        return t45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ko0(Object obj, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = obj;
    }
}
