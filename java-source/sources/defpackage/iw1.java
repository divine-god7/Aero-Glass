package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class iw1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public /* synthetic */ boolean t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iw1(int i, ne0 ne0Var, byte b) {
        super(i, ne0Var);
        this.s = b;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((iw1) r(ne0Var, bool)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = 2;
        switch (this.s) {
            case u42.s /* 0 */:
                iw1 iw1Var = new iw1(b, ne0Var, (byte) 0);
                iw1Var.t = ((Boolean) obj).booleanValue();
                return iw1Var;
            case 1:
                iw1 iw1Var2 = new iw1(b, ne0Var, (byte) 1);
                iw1Var2.t = ((Boolean) obj).booleanValue();
                return iw1Var2;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                iw1 iw1Var3 = new iw1(b, ne0Var, b);
                iw1Var3.t = ((Boolean) obj).booleanValue();
                return iw1Var3;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                iw1 iw1Var4 = new iw1(b, ne0Var, (byte) 3);
                iw1Var4.t = ((Boolean) obj).booleanValue();
                return iw1Var4;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                iw1 iw1Var5 = new iw1(b, ne0Var, (byte) 4);
                iw1Var5.t = ((Boolean) obj).booleanValue();
                return iw1Var5;
            default:
                iw1 iw1Var6 = new iw1(b, ne0Var, (byte) 5);
                iw1Var6.t = ((Boolean) obj).booleanValue();
                return iw1Var6;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        boolean z = this.t;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                break;
            case 1:
                u42.R(obj);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                u42.R(obj);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                u42.R(obj);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                u42.R(obj);
                break;
            default:
                u42.R(obj);
                break;
        }
        return Boolean.valueOf(!z);
    }
}
