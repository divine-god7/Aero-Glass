package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class t extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ v u;
    public final /* synthetic */ dv3 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(v vVar, dv3 dv3Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = vVar;
        this.v = dv3Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((t) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        dv3 dv3Var = this.v;
        v vVar = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new t(vVar, dv3Var, ne0Var, (byte) 0);
            case 1:
                return new t(vVar, dv3Var, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new t(vVar, dv3Var, ne0Var, (byte) 2);
            default:
                return new t(vVar, dv3Var, ne0Var, (byte) 3);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        dv3 dv3Var = this.v;
        v vVar = this.u;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    u73 u73Var = vVar.E;
                    if (u73Var != null) {
                        cv3 cv3Var = new cv3(dv3Var);
                        this.t = true;
                        if (u73Var.a(cv3Var, this) == bi0Var) {
                            break;
                        }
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
                    u73 u73Var2 = vVar.E;
                    if (u73Var2 != null) {
                        cv3 cv3Var2 = new cv3(dv3Var);
                        this.t = true;
                        if (u73Var2.a(cv3Var2, this) == bi0Var) {
                            break;
                        }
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
                    u73 u73Var3 = vVar.E;
                    if (u73Var3 != null) {
                        this.t = true;
                        if (u73Var3.a(dv3Var, this) == bi0Var) {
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
            default:
                boolean z4 = this.t;
                if (!z4) {
                    u42.R(obj);
                    u73 u73Var4 = vVar.E;
                    if (u73Var4 != null) {
                        ev3 ev3Var = new ev3(dv3Var);
                        this.t = true;
                        if (u73Var4.a(ev3Var, this) == bi0Var) {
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
        }
        return bi0Var;
    }
}
