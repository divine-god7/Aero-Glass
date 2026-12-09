package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zj5 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ jk5 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zj5(jk5 jk5Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = jk5Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((zj5) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        jk5 jk5Var = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new zj5(jk5Var, ne0Var, (byte) 0);
            default:
                return new zj5(jk5Var, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        jk5 jk5Var = this.u;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    ha1 z2 = w70.z(new fd(jk5Var.n, (byte) 15));
                    re2 re2Var = new re2(jk5Var.b, (byte) 3);
                    this.t = true;
                    if (z2.b(re2Var, this) == bi0Var) {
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
            default:
                ay3 ay3Var = jk5Var.s;
                boolean z3 = this.t;
                if (!z3) {
                    u42.R(obj);
                    y02 y02Var = jk5Var.b;
                    mi5 mi5Var = (mi5) v70.x0(((vj5) ay3Var.o.getValue()).j, ((vj5) ay3Var.o.getValue()).b);
                    Long l = mi5Var != null ? new Long(mi5Var.a) : null;
                    this.t = true;
                    if (y02.a(y02Var, null, l, this, 1) == bi0Var) {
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
