package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gm1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ dn1 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gm1(dn1 dn1Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = dn1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((gm1) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new gm1(this.u, ne0Var, (byte) 0);
            case 1:
                return new gm1(this.u, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new gm1(this.u, ne0Var, (byte) 2);
            default:
                return new gm1(this.u, ne0Var, (byte) 3);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        dn1 dn1Var = this.u;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    re reVar = dn1Var.b;
                    Float f = new Float(1.0f);
                    lm4 c0 = or4.c0(1.0f, 1400.0f, null, 4);
                    this.t = true;
                    if (re.a(reVar, f, c0, null, null, this, 12) == bi0Var) {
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
                    re reVar2 = dn1Var.b;
                    Float f2 = new Float(0.0f);
                    lm4 c02 = or4.c0(0.5f, 420.0f, null, 4);
                    this.t = true;
                    if (re.a(reVar2, f2, c02, null, null, this, 12) == bi0Var) {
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
                    re reVar3 = dn1Var.b;
                    Float f3 = new Float(1.0f);
                    lm4 c03 = or4.c0(1.0f, 1400.0f, null, 4);
                    this.t = true;
                    if (re.a(reVar3, f3, c03, null, null, this, 12) == bi0Var) {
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
                    re reVar4 = dn1Var.b;
                    Float f4 = new Float(0.0f);
                    lm4 c04 = or4.c0(0.5f, 420.0f, null, 4);
                    this.t = true;
                    if (re.a(reVar4, f4, c04, null, null, this, 12) == bi0Var) {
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
