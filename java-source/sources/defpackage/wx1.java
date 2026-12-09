package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wx1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ y4 t;
    public final /* synthetic */ hn4 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wx1(y4 y4Var, hn4 hn4Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.t = y4Var;
        this.u = hn4Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                ((wx1) r(ne0Var, ai0Var)).t(t45Var);
                break;
            default:
                ((wx1) r(ne0Var, ai0Var)).t(t45Var);
                break;
        }
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        hn4 hn4Var = this.u;
        y4 y4Var = this.t;
        switch (b) {
            case u42.s /* 0 */:
                return new wx1(y4Var, hn4Var, ne0Var, (byte) 0);
            default:
                return new wx1(y4Var, hn4Var, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        y4 y4Var = this.t;
        hn4 hn4Var = this.u;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                m35 m35Var = qy1.a;
                if (((Boolean) hn4Var.getValue()).booleanValue()) {
                    y4Var.a(t57.z(e74.r, null, null, 6));
                    break;
                }
                break;
            default:
                u42.R(obj);
                m35 m35Var2 = qy1.a;
                if (((Boolean) hn4Var.getValue()).booleanValue()) {
                    y4Var.a(t57.z(e74.u, null, null, 6));
                    break;
                }
                break;
        }
        return t45Var;
    }
}
