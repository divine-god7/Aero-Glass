package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fe2 extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 1;
    public boolean t;
    public final /* synthetic */ long u;
    public Object v;
    public final /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe2(le2 le2Var, String str, long j, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = le2Var;
        this.w = str;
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
        return ((fe2) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.w;
        switch (b) {
            case u42.s /* 0 */:
                return new fe2((le2) this.v, (String) obj2, this.u, ne0Var);
            default:
                return new fe2(this.u, (dd2) obj2, ne0Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        dd2 dd2Var;
        switch (this.s) {
            case u42.s /* 0 */:
                bi0 bi0Var = bi0.o;
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    le2 le2Var = (le2) this.v;
                    th0 th0Var = le2Var.c;
                    ee2 ee2Var = new ee2(le2Var, (String) this.w, this.u, null);
                    this.t = true;
                    if (kp0.Z(th0Var, ee2Var, this) == bi0Var) {
                        break;
                    }
                } else if (!z) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                }
                break;
            default:
                bi0 bi0Var2 = bi0.o;
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    long j = this.u;
                    if (((int) (j >> 32)) > 0 && ((int) (4294967295L & j)) > 0) {
                        dd2 dd2Var2 = (dd2) this.w;
                        lq0 lq0Var = vw0.a;
                        ze4 ze4Var = new ze4(j, (ne0) null);
                        this.v = dd2Var2;
                        this.t = true;
                        Object Z = kp0.Z(lq0Var, ze4Var, this);
                        if (Z == bi0Var2) {
                            break;
                        } else {
                            obj = Z;
                            dd2Var = dd2Var2;
                        }
                    }
                    break;
                } else if (!z2) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    dd2Var = (dd2) this.v;
                    u42.R(obj);
                }
                dd2Var.a = (u24) obj;
                break;
        }
        return t45.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe2(long j, dd2 dd2Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = j;
        this.w = dd2Var;
    }
}
