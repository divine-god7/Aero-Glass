package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yd extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ long u;
    public final /* synthetic */ Object v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yd(Object obj, long j, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = obj;
        this.u = j;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((yd) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.v;
        switch (b) {
            case u42.s /* 0 */:
                return new yd((zd) obj2, this.u, ne0Var, (byte) 0);
            case 1:
                return new yd((gk2) obj2, this.u, ne0Var, (byte) 1);
            default:
                return new yd((re) obj2, this.u, ne0Var, (byte) 2);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        long j = this.u;
        Object obj2 = this.v;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    da3 da3Var = ((zd) obj2).o;
                    this.t = true;
                    if (da3Var.b(j, this) == bi0Var) {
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
                    if (((gk2) obj2).a(j, this) == bi0Var) {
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
                    re reVar = (re) obj2;
                    qc3 qc3Var = new qc3(j);
                    lm4 lm4Var = qa4.d;
                    this.t = true;
                    if (re.a(reVar, qc3Var, lm4Var, null, null, this, 12) == bi0Var) {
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
