package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xp1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public byte t;
    public final /* synthetic */ re u;
    public final /* synthetic */ float v;
    public final /* synthetic */ w83 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xp1(re reVar, float f, w83 w83Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = reVar;
        this.v = f;
        this.w = w83Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((xp1) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new xp1(this.u, this.v, this.w, ne0Var, (byte) 0);
            default:
                return new xp1(this.u, this.v, this.w, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        w83 w83Var = this.w;
        bi0 bi0Var = bi0.o;
        float f = this.v;
        switch (b) {
            case u42.s /* 0 */:
                byte b2 = this.t;
                if (b2 == 0) {
                    u42.R(obj);
                    a32 a32Var = dq1.a;
                    boolean booleanValue = ((Boolean) w83Var.getValue()).booleanValue();
                    re reVar = this.u;
                    if (booleanValue) {
                        Float f2 = new Float(b33.x(f, 0.0f, 1.0f));
                        this.t = (byte) 1;
                        if (reVar.e(this, f2) != bi0Var) {
                        }
                    } else {
                        Float f3 = new Float(b33.x(f, 0.0f, 1.0f));
                        qk0 qk0Var = to.a;
                        lm4 c0 = or4.c0(1.0f, 441.0f, null, 4);
                        this.t = (byte) 2;
                        if (re.a(reVar, f3, c0, null, null, this, 12) != bi0Var) {
                        }
                    }
                    break;
                } else if (b2 != 1 && b2 != 2) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                    break;
                }
                break;
            default:
                byte b3 = this.t;
                if (b3 == 0) {
                    u42.R(obj);
                    boolean booleanValue2 = ((Boolean) w83Var.getValue()).booleanValue();
                    re reVar2 = this.u;
                    if (booleanValue2) {
                        Float f4 = new Float(b33.x(f, 0.0f, 1.0f));
                        this.t = (byte) 1;
                        if (reVar2.e(this, f4) != bi0Var) {
                        }
                    } else {
                        Float f5 = new Float(b33.x(f, 0.0f, 1.0f));
                        qk0 qk0Var2 = to.a;
                        lm4 c02 = or4.c0(1.0f, 441.0f, null, 4);
                        this.t = (byte) 2;
                        if (re.a(reVar2, f5, c02, null, null, this, 12) != bi0Var) {
                        }
                    }
                    break;
                } else if (b3 != 1 && b3 != 2) {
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
