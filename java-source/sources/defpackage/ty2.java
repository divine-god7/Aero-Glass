package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ty2 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ re u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ty2(re reVar, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = reVar;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((ty2) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new ty2(this.u, ne0Var, (byte) 0);
            case 1:
                return new ty2(this.u, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new ty2(this.u, ne0Var, (byte) 2);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new ty2(this.u, ne0Var, (byte) 3);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new ty2(this.u, ne0Var, (byte) 4);
            default:
                return new ty2(this.u, ne0Var, (byte) 5);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    Float f = new Float(0.0f);
                    lm4 b2 = to.b();
                    this.t = true;
                    if (re.a(this.u, f, b2, null, null, this, 12) == bi0Var) {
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
                    Float f2 = new Float(1.18f);
                    qk0 qk0Var = to.a;
                    lm4 c0 = or4.c0(0.74f, 259.0f, null, 4);
                    this.t = true;
                    if (re.a(this.u, f2, c0, null, null, this, 12) == bi0Var) {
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
                    Float f3 = new Float(1.0f);
                    qk0 qk0Var2 = to.a;
                    lm4 c02 = or4.c0(0.85f, 317.0f, null, 4);
                    this.t = true;
                    if (re.a(this.u, f3, c02, null, null, this, 12) == bi0Var) {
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
                    Float f4 = new Float(1.12f);
                    lm4 lm4Var = ng5.c;
                    this.t = true;
                    if (re.a(this.u, f4, lm4Var, null, null, this, 12) == bi0Var) {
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
                    Float f5 = new Float(1.12f);
                    lm4 lm4Var2 = ng5.c;
                    this.t = true;
                    if (re.a(this.u, f5, lm4Var2, null, null, this, 12) == bi0Var) {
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
            default:
                boolean z6 = this.t;
                if (!z6) {
                    u42.R(obj);
                    Float f6 = new Float(1.0f);
                    lm4 lm4Var3 = tg5.c;
                    this.t = true;
                    if (re.a(this.u, f6, lm4Var3, null, null, this, 12) == bi0Var) {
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
        }
        return bi0Var;
    }
}
