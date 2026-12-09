package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sm extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ y4 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sm(boolean z, y4 y4Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.t = z;
        this.u = y4Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                ((sm) r(ne0Var, ai0Var)).t(t45Var);
                break;
            case 1:
                ((sm) r(ne0Var, ai0Var)).t(t45Var);
                break;
            default:
                ((sm) r(ne0Var, ai0Var)).t(t45Var);
                break;
        }
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new sm(this.t, this.u, ne0Var, (byte) 0);
            case 1:
                return new sm(this.t, this.u, ne0Var, (byte) 1);
            default:
                return new sm(this.t, this.u, ne0Var, (byte) 2);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        y4 y4Var = this.u;
        boolean z = this.t;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                if (z) {
                    y4Var.a(t57.z(e74.s, null, null, 6));
                    break;
                }
                break;
            case 1:
                u42.R(obj);
                if (z) {
                    y4Var.a(t57.z(e74.q, null, null, 6));
                    break;
                }
                break;
            default:
                u42.R(obj);
                if (z) {
                    y4Var.a(new c5("update_offer"));
                    break;
                }
                break;
        }
        return t45Var;
    }
}
