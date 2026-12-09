package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zl4 extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 1;
    public final /* synthetic */ hm4 t;
    public final /* synthetic */ String u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zl4(hm4 hm4Var, String str, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = hm4Var;
        this.u = str;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                ((zl4) r(ne0Var, ai0Var)).t(t45Var);
                break;
            default:
                ((zl4) r(ne0Var, ai0Var)).t(t45Var);
                break;
        }
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        String str = this.u;
        hm4 hm4Var = this.t;
        switch (b) {
            case u42.s /* 0 */:
                return new zl4(str, hm4Var, ne0Var);
            default:
                return new zl4(hm4Var, str, ne0Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        String str = this.u;
        hm4 hm4Var = this.t;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                if (str.length() > 0) {
                    hm4Var.Y(str);
                    break;
                }
                break;
            default:
                u42.R(obj);
                hm4Var.Y(str);
                break;
        }
        return t45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zl4(String str, hm4 hm4Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = str;
        this.t = hm4Var;
    }
}
