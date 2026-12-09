package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class nj4 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public /* synthetic */ Object u;
    public final /* synthetic */ pg1 v;
    public final /* synthetic */ w83 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nj4(pg1 pg1Var, w83 w83Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = pg1Var;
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
        return ((nj4) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                nj4 nj4Var = new nj4(this.v, this.w, ne0Var, (byte) 0);
                nj4Var.u = obj;
                return nj4Var;
            case 1:
                nj4 nj4Var2 = new nj4(this.v, this.w, ne0Var, (byte) 1);
                nj4Var2.u = obj;
                return nj4Var2;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                nj4 nj4Var3 = new nj4(this.v, this.w, ne0Var, (byte) 2);
                nj4Var3.u = obj;
                return nj4Var3;
            default:
                nj4 nj4Var4 = new nj4(this.v, this.w, ne0Var, (byte) 3);
                nj4Var4.u = obj;
                return nj4Var4;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        w83 w83Var = this.w;
        pg1 pg1Var = this.v;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    yv3 yv3Var = new yv3(w83Var, ((ai0) this.u).j());
                    this.t = true;
                    if (pg1Var.f(yv3Var, this) == bi0Var) {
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
                    yv3 yv3Var2 = new yv3(w83Var, ((ai0) this.u).j());
                    this.t = true;
                    if (pg1Var.f(yv3Var2, this) == bi0Var) {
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
                    yv3 yv3Var3 = new yv3(w83Var, ((ai0) this.u).j());
                    this.t = true;
                    if (pg1Var.f(yv3Var3, this) == bi0Var) {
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
                    yv3 yv3Var4 = new yv3(w83Var, ((ai0) this.u).j());
                    this.t = true;
                    if (pg1Var.f(yv3Var4, this) == bi0Var) {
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
