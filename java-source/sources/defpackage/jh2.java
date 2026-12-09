package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jh2 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public /* synthetic */ Object t;
    public final /* synthetic */ yy1 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jh2(yy1 yy1Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = yy1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        m83 m83Var = (m83) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                ((jh2) r(ne0Var, m83Var)).t(t45Var);
                break;
            case 1:
                ((jh2) r(ne0Var, m83Var)).t(t45Var);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((jh2) r(ne0Var, m83Var)).t(t45Var);
                break;
            default:
                ((jh2) r(ne0Var, m83Var)).t(t45Var);
                break;
        }
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                jh2 jh2Var = new jh2(this.u, ne0Var, (byte) 0);
                jh2Var.t = obj;
                return jh2Var;
            case 1:
                jh2 jh2Var2 = new jh2(this.u, ne0Var, (byte) 1);
                jh2Var2.t = obj;
                return jh2Var2;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                jh2 jh2Var3 = new jh2(this.u, ne0Var, (byte) 2);
                jh2Var3.t = obj;
                return jh2Var3;
            default:
                jh2 jh2Var4 = new jh2(this.u, ne0Var, (byte) 3);
                jh2Var4.t = obj;
                return jh2Var4;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        yy1 yy1Var = this.u;
        m83 m83Var = (m83) this.t;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                iu3 iu3Var = gk2.g;
                m83Var.e(gk2.t, yy1Var.name());
                break;
            case 1:
                u42.R(obj);
                iu3 iu3Var2 = gk2.g;
                m83Var.e(gk2.u, yy1Var.name());
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                u42.R(obj);
                iu3 iu3Var3 = gk2.g;
                m83Var.e(gk2.r, yy1Var.name());
                break;
            default:
                u42.R(obj);
                iu3 iu3Var4 = gk2.g;
                m83Var.e(gk2.s, yy1Var.name());
                break;
        }
        return t45Var;
    }
}
