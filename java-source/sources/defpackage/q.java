package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class q extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 1;
    public byte t;
    public final /* synthetic */ long u;
    public Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(lt4 lt4Var, long j, rt4 rt4Var, kt4 kt4Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = lt4Var;
        this.u = j;
        this.w = rt4Var;
        this.x = kt4Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((q) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.x;
        Object obj3 = this.w;
        switch (b) {
            case u42.s /* 0 */:
                return new q((yb2) obj3, this.u, (u73) obj2, ne0Var);
            default:
                return new q((lt4) this.v, this.u, (rt4) obj3, (kt4) obj2, ne0Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        ev3 ev3Var;
        byte b = this.s;
        Object obj2 = this.x;
        Object obj3 = this.w;
        bi0 bi0Var = bi0.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                u73 u73Var = (u73) obj2;
                byte b2 = this.t;
                if (b2 == 0) {
                    u42.R(obj);
                    this.t = (byte) 1;
                    if (((yb2) obj3).D(this) == bi0Var) {
                    }
                } else if (b2 == 1) {
                    u42.R(obj);
                } else if (b2 == 2) {
                    ev3Var = (ev3) this.v;
                    u42.R(obj);
                    this.v = null;
                    this.t = (byte) 3;
                    if (u73Var.a(ev3Var, this) == bi0Var) {
                    }
                } else if (b2 != 3) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                    break;
                }
                dv3 dv3Var = new dv3(this.u);
                ev3Var = new ev3(dv3Var);
                this.v = ev3Var;
                this.t = (byte) 2;
                if (u73Var.a(dv3Var, this) == bi0Var) {
                }
                this.v = null;
                this.t = (byte) 3;
                if (u73Var.a(ev3Var, this) == bi0Var) {
                }
                break;
            default:
                byte b3 = this.t;
                if (b3 == 0) {
                    u42.R(obj);
                    mu4 mu4Var = ((lt4) this.v).E;
                    if (mu4Var != null) {
                        this.t = (byte) 1;
                        if (new mu4(mu4Var.u, this, (byte) 0).t(t45Var) == bi0Var) {
                        }
                    }
                } else if (b3 == 1) {
                    u42.R(obj);
                } else if (b3 != 2) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                    break;
                }
                this.t = (byte) 2;
                if (((rt4) obj3).a((kt4) obj2, this) == bi0Var) {
                }
                break;
        }
        return t45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(yb2 yb2Var, long j, u73 u73Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.w = yb2Var;
        this.u = j;
        this.x = u73Var;
    }
}
