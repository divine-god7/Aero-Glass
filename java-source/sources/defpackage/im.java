package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class im extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ qc1 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ im(boolean z, qc1 qc1Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.t = z;
        this.u = qc1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                ((im) r(ne0Var, ai0Var)).t(t45Var);
                break;
            default:
                ((im) r(ne0Var, ai0Var)).t(t45Var);
                break;
        }
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new im(this.t, this.u, ne0Var, (byte) 0);
            default:
                return new im(this.t, this.u, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        qc1 qc1Var = this.u;
        boolean z = this.t;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                if (z) {
                    qc1.b(qc1Var);
                    break;
                }
                break;
            default:
                u42.R(obj);
                if (z) {
                    qc1.b(qc1Var);
                    break;
                }
                break;
        }
        return t45Var;
    }
}
