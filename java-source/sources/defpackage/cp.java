package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class cp extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ gp u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cp(gp gpVar, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = gpVar;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((cp) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new cp(this.u, ne0Var, (byte) 0);
            case 1:
                return new cp(this.u, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new cp(this.u, ne0Var, (byte) 2);
            default:
                return new cp(this.u, ne0Var, (byte) 3);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        int i = 2;
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        gp gpVar = this.u;
        byte b2 = 0;
        ne0 ne0Var = null;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    n13 n13Var = gpVar.b;
                    this.t = true;
                    Object l = n13Var.l(this);
                    if (l == bi0Var) {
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
                    th0 th0Var = gpVar.c;
                    cp cpVar = new cp(gpVar, ne0Var, b2);
                    this.t = true;
                    obj = kp0.Z(th0Var, cpVar, this);
                    if (obj == bi0Var) {
                        break;
                    }
                } else if (!z2) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                }
                nh nhVar = (nh) obj;
                if (nhVar != null) {
                    gpVar.e.i(null, nhVar);
                    break;
                }
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                boolean z3 = this.t;
                if (!z3) {
                    u42.R(obj);
                    kn4 kn4Var = gpVar.e;
                    ie2 ie2Var = (ie2) gpVar.d.q;
                    dp dpVar = new dp(3, null, (byte) 0);
                    ep epVar = new ep(gpVar, (byte) 0);
                    this.t = true;
                    Object q = e44.q(this, epVar, new eb1((lg1) dpVar, ne0Var, (byte) 3), new ha1[]{kn4Var, ie2Var});
                    if (q != bi0Var) {
                        q = t45Var;
                    }
                    if (q == bi0Var) {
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
            default:
                boolean z4 = this.t;
                if (!z4) {
                    u42.R(obj);
                    oa1 oa1Var = new oa1(new j1((byte) 21), new ta1(new fp(i, ne0Var, b2), (l30) gpVar.a.d), null);
                    ep epVar2 = new ep(gpVar, (byte) 1);
                    this.t = true;
                    Object A = kp0.A(new s4((Object) oa1Var, (Object) epVar2, ne0Var, (byte) 4), this);
                    if (A != bi0Var) {
                        A = t45Var;
                    }
                    if (A == bi0Var) {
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
        }
        return bi0Var;
    }
}
