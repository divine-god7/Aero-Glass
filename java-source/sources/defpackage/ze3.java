package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ze3 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ ym4 u;
    public final /* synthetic */ boolean v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze3(boolean z, ym4 ym4Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 2;
        this.v = z;
        this.u = ym4Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((ze3) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new ze3(this.u, this.v, ne0Var, (byte) 0);
            case 1:
                return new ze3(this.u, this.v, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new ze3(this.v, this.u, ne0Var);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new ze3(this.u, this.v, ne0Var, (byte) 3);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new ze3(this.u, this.v, ne0Var, (byte) 4);
            case 5:
                return new ze3(this.u, this.v, ne0Var, (byte) 5);
            default:
                return new ze3(this.u, this.v, ne0Var, (byte) 6);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        boolean z = this.v;
        ym4 ym4Var = this.u;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    re reVar = ym4Var.k;
                    Float f = new Float(1.0f);
                    m35 y = rf3.y(200, z);
                    this.t = true;
                    if (re.a(reVar, f, y, null, null, this, 12) == bi0Var) {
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
                    re reVar2 = ym4Var.o;
                    Float f2 = new Float(0.0f);
                    m35 y2 = rf3.y(1200, z);
                    this.t = true;
                    if (re.a(reVar2, f2, y2, null, null, this, 12) == bi0Var) {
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
                    if (z) {
                        this.t = true;
                        jp jpVar = rf3.a;
                        Object o = n63.o(new ee2(ym4Var, null), this);
                        if (o != bi0Var) {
                            o = t45Var;
                        }
                        if (o == bi0Var) {
                            break;
                        }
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
                    re reVar3 = ym4Var.i;
                    Float f3 = new Float(0.0f);
                    m35 y3 = rf3.y(300, z);
                    this.t = true;
                    if (re.a(reVar3, f3, y3, null, null, this, 12) == bi0Var) {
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
                    re reVar4 = ym4Var.d;
                    Float f4 = new Float(1.0f);
                    m35 y4 = rf3.y(1000, z);
                    this.t = true;
                    if (re.a(reVar4, f4, y4, null, null, this, 12) == bi0Var) {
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
                    re reVar5 = ym4Var.d;
                    Float f5 = new Float(1.0f);
                    m35 y5 = rf3.y(1000, z);
                    this.t = true;
                    if (re.a(reVar5, f5, y5, null, null, this, 12) == bi0Var) {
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
            default:
                boolean z8 = this.t;
                if (!z8) {
                    u42.R(obj);
                    re reVar6 = ym4Var.d;
                    Float f6 = new Float(1.0f);
                    m35 y6 = rf3.y(1000, z);
                    this.t = true;
                    if (re.a(reVar6, f6, y6, null, null, this, 12) == bi0Var) {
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
        }
        return bi0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ze3(ym4 ym4Var, boolean z, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = ym4Var;
        this.v = z;
    }
}
