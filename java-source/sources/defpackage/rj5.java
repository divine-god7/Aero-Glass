package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rj5 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public yv3 t;
    public boolean u;
    public /* synthetic */ Object v;
    public final /* synthetic */ jk5 w;
    public final /* synthetic */ w83 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rj5(jk5 jk5Var, w83 w83Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.w = jk5Var;
        this.x = w83Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        yv3 yv3Var = (yv3) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((rj5) r(ne0Var, yv3Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        w83 w83Var = this.x;
        jk5 jk5Var = this.w;
        switch (b) {
            case u42.s /* 0 */:
                rj5 rj5Var = new rj5(jk5Var, w83Var, ne0Var, (byte) 0);
                rj5Var.v = obj;
                return rj5Var;
            default:
                rj5 rj5Var2 = new rj5(jk5Var, w83Var, ne0Var, (byte) 1);
                rj5Var2.v = obj;
                return rj5Var2;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        jk5 jk5Var = this.w;
        w83 w83Var = this.x;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                yv3 yv3Var = (yv3) this.v;
                boolean z = this.u;
                if (!z) {
                    u42.R(obj);
                    lm4 lm4Var = tj5.a;
                    if (((Boolean) w83Var.getValue()).booleanValue()) {
                        l14 l14Var = jk5Var.e;
                        this.v = null;
                        this.t = yv3Var;
                        this.u = true;
                        obj = l14Var.a(this);
                        if (obj == bi0Var) {
                            break;
                        }
                    }
                } else if (!z) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    yv3Var = this.t;
                    u42.R(obj);
                }
                yv3Var.setValue(obj);
                break;
            default:
                yv3 yv3Var2 = (yv3) this.v;
                boolean z2 = this.u;
                if (!z2) {
                    u42.R(obj);
                    lm4 lm4Var2 = tj5.a;
                    if (((Boolean) w83Var.getValue()).booleanValue()) {
                        l14 l14Var2 = jk5Var.e;
                        this.v = null;
                        this.t = yv3Var2;
                        this.u = true;
                        obj = l14Var2.a(this);
                        if (obj == bi0Var) {
                            break;
                        }
                    }
                } else if (!z2) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    yv3Var2 = this.t;
                    u42.R(obj);
                }
                yv3Var2.setValue(obj);
                break;
        }
        return t45Var;
    }
}
