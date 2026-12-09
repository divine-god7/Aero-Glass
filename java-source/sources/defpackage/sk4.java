package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class sk4 implements pg1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ sk4(byte b) {
        this.o = b;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ((af1) obj).getClass();
                ((vy3) obj2).getClass();
                break;
            case 1:
                lu4 lu4Var = (lu4) obj2;
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                s05.a(e44.Z(1), (ih1) obj);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((p12) obj).getClass();
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((Integer) obj2).getClass();
                zl6.a(e44.Z(1), (ih1) obj);
                break;
            default:
                ((Integer) obj2).getClass();
                yb5.a(e44.Z(1), (ih1) obj);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ sk4(int i, byte b) {
        this.o = b;
    }
}
