package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yr4 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ bv3 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yr4(bv3 bv3Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.t = bv3Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                ((yr4) r(ne0Var, ai0Var)).t(t45Var);
                break;
            case 1:
                ((yr4) r(ne0Var, ai0Var)).t(t45Var);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((yr4) r(ne0Var, ai0Var)).t(t45Var);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((yr4) r(ne0Var, ai0Var)).t(t45Var);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((yr4) r(ne0Var, ai0Var)).t(t45Var);
                break;
            case 5:
                ((yr4) r(ne0Var, ai0Var)).t(t45Var);
                break;
            case 6:
                ((yr4) r(ne0Var, ai0Var)).t(t45Var);
                break;
            default:
                ((yr4) r(ne0Var, ai0Var)).t(t45Var);
                break;
        }
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        bv3 bv3Var = this.t;
        switch (b) {
            case u42.s /* 0 */:
                return new yr4(bv3Var, ne0Var, (byte) 0);
            case 1:
                return new yr4(bv3Var, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new yr4(bv3Var, ne0Var, (byte) 2);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new yr4(bv3Var, ne0Var, (byte) 3);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new yr4(bv3Var, ne0Var, (byte) 4);
            case 5:
                return new yr4(bv3Var, ne0Var, (byte) 5);
            case 6:
                return new yr4(bv3Var, ne0Var, (byte) 6);
            default:
                return new yr4(bv3Var, ne0Var, (byte) 7);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        bv3 bv3Var = this.t;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                bv3Var.a();
                break;
            case 1:
                u42.R(obj);
                bv3Var.c();
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                u42.R(obj);
                bv3Var.c();
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                u42.R(obj);
                bv3Var.a();
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                u42.R(obj);
                bv3Var.c();
                break;
            case 5:
                u42.R(obj);
                bv3Var.c();
                break;
            case 6:
                u42.R(obj);
                bv3Var.a();
                break;
            default:
                u42.R(obj);
                bv3Var.c();
                break;
        }
        return t45Var;
    }
}
