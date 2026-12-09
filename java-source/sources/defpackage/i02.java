package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class i02 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ y02 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i02(y02 y02Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = y02Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((i02) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        y02 y02Var = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new i02(y02Var, ne0Var, (byte) 0);
            case 1:
                return new i02(y02Var, ne0Var, (byte) 1);
            default:
                return new i02(y02Var, ne0Var, (byte) 2);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        y02 y02Var = this.u;
        ne0 ne0Var = null;
        byte b2 = 1;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    nb1 nb1Var = (nb1) y02Var.a.q;
                    this.t = true;
                    Object A = e44.A(nb1Var, this);
                    if (A == bi0Var) {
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
                    ya1 ya1Var = new ya1(y02Var.p, (byte) 1);
                    byte b3 = 2;
                    ta1 ta1Var = new ta1(new fp(b3, ne0Var, b3), y02Var.e.b());
                    byte b4 = 3;
                    k02 k02Var = new k02(b4, ne0Var);
                    j02 j02Var = new j02(y02Var, b2);
                    this.t = true;
                    Object q = e44.q(this, j02Var, new eb1(k02Var, ne0Var, b4), new ha1[]{ya1Var, ta1Var});
                    if (q != bi0Var) {
                        q = t45Var;
                    }
                    if (q == bi0Var) {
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
                    ez3 ez3Var = new ez3();
                    ez3Var.o = t31.o;
                    ha1 z4 = w70.z(new p02(new ya1(y02Var.p, (byte) 1), y02Var, (byte) 1));
                    s02 s02Var = new s02(ez3Var, y02Var);
                    this.t = true;
                    if (z4.b(s02Var, this) == bi0Var) {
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
}
