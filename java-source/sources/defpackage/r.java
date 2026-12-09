package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class r extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ u73 u;
    public final /* synthetic */ dv3 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(dv3 dv3Var, u73 u73Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 0;
        this.v = dv3Var;
        this.u = u73Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((r) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        dv3 dv3Var = this.v;
        u73 u73Var = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new r(dv3Var, u73Var, ne0Var);
            case 1:
                return new r(u73Var, dv3Var, ne0Var, (byte) 1);
            default:
                return new r(u73Var, dv3Var, ne0Var, (byte) 2);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        dv3 dv3Var = this.v;
        u73 u73Var = this.u;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    ev3 ev3Var = new ev3(dv3Var);
                    this.t = true;
                    if (u73Var.a(ev3Var, this) == bi0Var) {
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
                    if (u73Var.a(dv3Var, this) == bi0Var) {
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
                    if (u73Var.a(dv3Var, this) == bi0Var) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(u73 u73Var, dv3 dv3Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = u73Var;
        this.v = dv3Var;
    }
}
