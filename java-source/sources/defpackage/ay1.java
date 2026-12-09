package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ay1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ hn4 t;
    public final /* synthetic */ y4 u;
    public final /* synthetic */ ai0 v;
    public final /* synthetic */ w83 w;
    public final /* synthetic */ hn4 x;
    public final /* synthetic */ gk2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ay1(qm3 qm3Var, y4 y4Var, ai0 ai0Var, w83 w83Var, hn4 hn4Var, gk2 gk2Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 2;
        this.x = qm3Var;
        this.u = y4Var;
        this.v = ai0Var;
        this.w = w83Var;
        this.t = hn4Var;
        this.y = gk2Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                ((ay1) r(ne0Var, ai0Var)).t(t45Var);
                break;
            case 1:
                ((ay1) r(ne0Var, ai0Var)).t(t45Var);
                break;
            default:
                ((ay1) r(ne0Var, ai0Var)).t(t45Var);
                break;
        }
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new ay1(this.t, this.u, this.v, this.w, this.x, this.y, ne0Var, (byte) 0);
            case 1:
                return new ay1(this.t, this.u, this.v, this.w, this.x, this.y, ne0Var, (byte) 1);
            default:
                return new ay1((qm3) this.x, this.u, this.v, this.w, this.t, this.y, ne0Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        hn4 hn4Var = this.t;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                m35 m35Var = qy1.a;
                if (((Boolean) hn4Var.getValue()).booleanValue()) {
                    qy1.f(this.u, this.v, this.w, this.x, this.y, hi1.q);
                    break;
                }
                break;
            case 1:
                u42.R(obj);
                m35 m35Var2 = qy1.a;
                if (((Boolean) hn4Var.getValue()).booleanValue()) {
                    qy1.f(this.u, this.v, this.w, this.x, this.y, hi1.p);
                    break;
                }
                break;
            default:
                u42.R(obj);
                qm3 qm3Var = (qm3) this.x;
                m35 m35Var3 = qy1.a;
                if (qm3Var.h() == -1) {
                    qy1.f(this.u, this.v, this.w, this.t, this.y, hi1.o);
                    break;
                }
                break;
        }
        return t45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ay1(hn4 hn4Var, y4 y4Var, ai0 ai0Var, w83 w83Var, hn4 hn4Var2, gk2 gk2Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.t = hn4Var;
        this.u = y4Var;
        this.v = ai0Var;
        this.w = w83Var;
        this.x = hn4Var2;
        this.y = gk2Var;
    }
}
