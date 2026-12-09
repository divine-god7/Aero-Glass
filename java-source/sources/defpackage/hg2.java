package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hg2 extends rq4 implements pg1 {
    public /* synthetic */ Object s;
    public final /* synthetic */ byte t;
    public final /* synthetic */ byte u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ long w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public hg2(int i, int i2, boolean z, long j, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = i;
        this.u = i2;
        this.v = z;
        this.w = j;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        hg2 hg2Var = (hg2) r((ne0) obj2, (m83) obj);
        t45 t45Var = t45.a;
        hg2Var.t(t45Var);
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        hg2 hg2Var = new hg2(this.t, this.u, this.v, this.w, ne0Var);
        hg2Var.s = obj;
        return hg2Var;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        m83 m83Var = (m83) this.s;
        u42.R(obj);
        iu3 iu3Var = gk2.v;
        Boolean bool = Boolean.TRUE;
        m83Var.e(iu3Var, bool);
        m83Var.e(gk2.w, Boolean.FALSE);
        m83Var.e(gk2.N0, new Integer(this.t));
        iu3 iu3Var2 = gk2.z;
        Integer num = (Integer) m83Var.c(iu3Var2);
        m83Var.f(iu3Var2, new Integer(Math.max(num != null ? num.intValue() : 0, (int) this.u)));
        if (this.v) {
            m83Var.e(gk2.O0, bool);
            m83Var.e(gk2.T0, bool);
            m83Var.e(gk2.Z0, new Long(this.w));
        }
        m83Var.d(gk2.x);
        m83Var.d(gk2.y);
        return t45.a;
    }
}
