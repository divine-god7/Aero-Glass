package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class n10 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ s10 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n10(s10 s10Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = s10Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((n10) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        s10 s10Var = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new n10(s10Var, ne0Var, (byte) 0);
            case 1:
                return new n10(s10Var, ne0Var, (byte) 1);
            default:
                return new n10(s10Var, ne0Var, (byte) 2);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        byte b2 = 0;
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        s10 s10Var = this.u;
        byte b3 = 1;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (z) {
                    if (z) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                ez3 ez3Var = new ez3();
                ay3 ay3Var = s10Var.c.c;
                m10 m10Var = new m10(ez3Var, s10Var, b2);
                this.t = true;
                Object b4 = ay3Var.o.b(new oo0(m10Var, b3), this);
                if (b4 != bi0Var) {
                    b4 = t45Var;
                }
                return b4 == bi0Var ? bi0Var : t45Var;
            case 1:
                boolean z2 = this.t;
                if (z2) {
                    if (z2) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                ya1 ya1Var = new ya1(s10Var.f.l, (byte) 0);
                m9 m9Var = new m9(s10Var, (byte) 1);
                this.t = true;
                Object b5 = ya1Var.b(new oo0(m9Var, b3), this);
                if (b5 != bi0Var) {
                    b5 = t45Var;
                }
                return b5 == bi0Var ? bi0Var : t45Var;
            default:
                boolean z3 = this.t;
                if (!z3) {
                    u42.R(obj);
                    ha1 ha1Var = s10Var.c.b;
                    this.t = true;
                    obj = e44.A(ha1Var, this);
                    if (obj == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z3) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                s10Var.b.d("Battery saver changed: ".concat(v70.A0(s10Var.a((xf2) obj), null, null, null, null, 63)), null);
                return t45Var;
        }
    }
}
