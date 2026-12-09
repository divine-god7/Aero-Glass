package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class il5 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ jl5 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ il5(jl5 jl5Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = jl5Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((il5) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        jl5 jl5Var = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new il5(jl5Var, ne0Var, (byte) 0);
            default:
                return new il5(jl5Var, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        jl5 jl5Var = this.u;
        bi0 bi0Var = bi0.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    n6 n6Var = jl5Var.o;
                    this.t = true;
                    Object e = n6Var.K.e(this);
                    if (e != bi0Var) {
                        e = t45Var;
                    }
                    if (e == bi0Var) {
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
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    n6 n6Var2 = jl5Var.o;
                    this.t = true;
                    Object a = n6Var2.L.a(this);
                    if (a != bi0Var) {
                        a = t45Var;
                    }
                    if (a == bi0Var) {
                        break;
                    }
                } else if (!z2) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                }
                break;
        }
        return bi0Var;
    }
}
