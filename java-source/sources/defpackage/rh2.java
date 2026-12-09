package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rh2 extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 0;
    public /* synthetic */ float t;
    public /* synthetic */ Object u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh2(float f, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = f;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ((rh2) r((ne0) obj2, (m83) obj)).t(t45Var);
                return t45Var;
            default:
                return ((rh2) r((ne0) obj2, Float.valueOf(((Number) obj).floatValue()))).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                rh2 rh2Var = new rh2(this.t, ne0Var);
                rh2Var.u = obj;
                return rh2Var;
            default:
                rh2 rh2Var2 = new rh2((pm3) this.u, ne0Var);
                rh2Var2.t = ((Number) obj).floatValue();
                return rh2Var2;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                m83 m83Var = (m83) this.u;
                u42.R(obj);
                iu3 iu3Var = gk2.g;
                m83Var.e(gk2.Q, new Float(b33.x(this.t, 0.0f, 1.0f)));
                return t45.a;
            default:
                float f = this.t;
                u42.R(obj);
                return Boolean.valueOf(f <= (-((pm3) this.u).h()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh2(pm3 pm3Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = pm3Var;
    }
}
