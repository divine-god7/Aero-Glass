package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hh0 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh0(Boolean bool, y4 y4Var, xf2 xf2Var, w83 w83Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 2;
        this.t = bool;
        this.u = y4Var;
        this.v = xf2Var;
        this.w = w83Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                ((hh0) r(ne0Var, ai0Var)).t(t45Var);
                return t45Var;
            case 1:
                ((hh0) r(ne0Var, ai0Var)).t(t45Var);
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((hh0) r(ne0Var, ai0Var)).t(t45Var);
                return t45Var;
            default:
                return ((hh0) r(ne0Var, ai0Var)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.w;
        Object obj3 = this.v;
        Object obj4 = this.u;
        switch (b) {
            case u42.s /* 0 */:
                hh0 hh0Var = new hh0(obj4, obj3, obj2, ne0Var, (byte) 0);
                hh0Var.t = obj;
                return hh0Var;
            case 1:
                hh0 hh0Var2 = new hh0(obj4, obj3, obj2, ne0Var, (byte) 1);
                hh0Var2.t = obj;
                return hh0Var2;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new hh0((Boolean) this.t, (y4) obj4, (xf2) obj3, (w83) obj2, ne0Var);
            default:
                hh0 hh0Var3 = new hh0(obj4, obj3, obj2, ne0Var, (byte) 3);
                hh0Var3.t = obj;
                return hh0Var3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x012a  */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hh0.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hh0(Object obj, Object obj2, Object obj3, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
    }
}
