package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mo extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ re u;
    public final /* synthetic */ boolean v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo(boolean z, re reVar, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 4;
        this.v = z;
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
        return ((mo) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new mo(this.u, this.v, ne0Var, (byte) 0);
            case 1:
                return new mo(this.u, this.v, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new mo(this.u, this.v, ne0Var, (byte) 2);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new mo(this.u, this.v, ne0Var, (byte) 3);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new mo(this.v, this.u, ne0Var);
            default:
                return new mo(this.u, this.v, ne0Var, (byte) 5);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        boolean z = this.v;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    Float f = new Float(1.0f);
                    fg fgVar = z ? po.d : po.a;
                    this.t = true;
                    Object a = re.a(this.u, f, fgVar, null, null, this, 12);
                    if (a == bi0Var) {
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
                    Float f2 = new Float(1.0f);
                    fg fgVar2 = z ? po.d : po.b;
                    this.t = true;
                    Object a2 = re.a(this.u, f2, fgVar2, null, null, this, 12);
                    if (a2 == bi0Var) {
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
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                boolean z4 = this.t;
                if (!z4) {
                    u42.R(obj);
                    Float f3 = new Float(0.0f);
                    fg fgVar3 = z ? po.d : po.c;
                    this.t = true;
                    Object a3 = re.a(this.u, f3, fgVar3, null, null, this, 12);
                    if (a3 == bi0Var) {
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
                    Float f4 = new Float(0.0f);
                    fg fgVar4 = z ? po.d : po.c;
                    this.t = true;
                    Object a4 = re.a(this.u, f4, fgVar4, null, null, this, 12);
                    if (a4 == bi0Var) {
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
                    if (i47.g(z, this.u, 0.0f, 0.0f, this) == bi0Var) {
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
            default:
                boolean z7 = this.t;
                if (!z7) {
                    u42.R(obj);
                    Float f5 = new Float(z ? 1.0f : 0.0f);
                    lm4 lm4Var = tj5.a;
                    this.t = true;
                    if (re.a(this.u, f5, lm4Var, null, null, this, 12) == bi0Var) {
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
        }
        return bi0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mo(re reVar, boolean z, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = reVar;
        this.v = z;
    }
}
