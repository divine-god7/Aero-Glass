package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class kz0 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ bz3 p;

    public /* synthetic */ kz0(bz3 bz3Var, byte b) {
        this.o = b;
        this.p = bz3Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        bz3 bz3Var = this.p;
        xs3 xs3Var = (xs3) obj;
        float floatValue = ((Float) obj2).floatValue();
        switch (b) {
            case u42.s /* 0 */:
                xs3Var.a();
                bz3Var.o = floatValue;
                break;
            case 1:
                xs3Var.a();
                bz3Var.o = floatValue;
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                xs3Var.getClass();
                xs3Var.a();
                bz3Var.o += floatValue;
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                xs3Var.getClass();
                bz3Var.o += floatValue;
                break;
            default:
                xs3Var.getClass();
                bz3Var.o += floatValue;
                break;
        }
        return t45Var;
    }
}
