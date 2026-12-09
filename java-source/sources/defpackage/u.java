package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class u extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ v t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(v vVar, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.t = vVar;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                ((u) r(ne0Var, ai0Var)).t(t45Var);
                break;
            default:
                ((u) r(ne0Var, ai0Var)).t(t45Var);
                break;
        }
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        v vVar = this.t;
        switch (b) {
            case u42.s /* 0 */:
                return new u(vVar, ne0Var, (byte) 0);
            default:
                return new u(vVar, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ne0 ne0Var = null;
        v vVar = this.t;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                if (vVar.Q == null) {
                    s22 s22Var = new s22();
                    u73 u73Var = vVar.E;
                    if (u73Var != null) {
                        kp0.M(vVar.S0(), null, new n((Object) u73Var, (Object) s22Var, ne0Var, (byte) 0), 3);
                    }
                    vVar.Q = s22Var;
                    break;
                }
                break;
            default:
                u42.R(obj);
                s22 s22Var2 = vVar.Q;
                if (s22Var2 != null) {
                    t22 t22Var = new t22(s22Var2);
                    u73 u73Var2 = vVar.E;
                    if (u73Var2 != null) {
                        kp0.M(vVar.S0(), null, new n((Object) u73Var2, (Object) t22Var, ne0Var, (byte) 1), 3);
                    }
                    vVar.Q = null;
                    break;
                }
                break;
        }
        return t45Var;
    }
}
