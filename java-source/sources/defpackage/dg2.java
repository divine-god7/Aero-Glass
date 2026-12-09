package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dg2 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public /* synthetic */ Object t;
    public final /* synthetic */ long u;
    public final /* synthetic */ Object v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dg2(Object obj, long j, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = obj;
        this.u = j;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        m83 m83Var = (m83) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                ((dg2) r(ne0Var, m83Var)).t(t45Var);
                break;
            case 1:
                ((dg2) r(ne0Var, m83Var)).t(t45Var);
                break;
            default:
                ((dg2) r(ne0Var, m83Var)).t(t45Var);
                break;
        }
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.v;
        switch (b) {
            case u42.s /* 0 */:
                dg2 dg2Var = new dg2((gk2) obj2, this.u, ne0Var, (byte) 0);
                dg2Var.t = obj;
                return dg2Var;
            case 1:
                dg2 dg2Var2 = new dg2((ku1) obj2, this.u, ne0Var, (byte) 1);
                dg2Var2.t = obj;
                return dg2Var2;
            default:
                dg2 dg2Var3 = new dg2((hi1) obj2, this.u, ne0Var, (byte) 2);
                dg2Var3.t = obj;
                return dg2Var3;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        Object obj2 = this.v;
        t45 t45Var = t45.a;
        long j = this.u;
        m83 m83Var = (m83) this.t;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                gk2.d(m83Var, j);
                break;
            case 1:
                u42.R(obj);
                iu3 iu3Var = gk2.g;
                iu3 iu3Var2 = gk2.U0;
                Integer num = (Integer) m83Var.c(iu3Var2);
                m83Var.e(iu3Var2, new Integer((num != null ? num.intValue() : 0) | ((ku1) obj2).a()));
                iu3 iu3Var3 = gk2.Y0;
                Integer num2 = (Integer) m83Var.c(iu3Var3);
                m83Var.e(iu3Var3, new Integer((num2 != null ? num2.intValue() : 0) + 1));
                m83Var.e(gk2.S0, new Long(j));
                break;
            default:
                u42.R(obj);
                iu3 iu3Var4 = gk2.Q0;
                Integer num3 = (Integer) m83Var.c(iu3Var4);
                m83Var.f(iu3Var4, new Integer((1 << ((hi1) obj2).ordinal()) | (num3 != null ? num3.intValue() : 0)));
                m83Var.e(gk2.S0, new Long(j));
                break;
        }
        return t45Var;
    }
}
