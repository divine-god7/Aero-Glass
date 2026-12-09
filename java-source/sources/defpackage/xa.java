package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xa implements bg1 {
    public static final xa p = new xa(0);
    public static final xa q = new xa(1);
    public static final xa r = new xa(2);
    public static final xa s = new xa(3);
    public static final xa t = new xa(4);
    public static final xa u = new xa(5);
    public static final xa v = new xa(6);
    public static final xa w = new xa(7);
    public static final xa x = new xa(8);
    public final /* synthetic */ byte o;

    public /* synthetic */ xa(byte b) {
        this.o = b;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                break;
            case 1:
                ((hb4) obj).getClass();
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                float[] fArr = ((c33) obj).a;
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                if (((Number) obj).intValue() == 6) {
                    break;
                }
                break;
            case 5:
                ((Number) obj).intValue();
                break;
            case 6:
                ((Number) obj).intValue();
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Number) obj).intValue();
                break;
            default:
                ((Number) obj).intValue();
                break;
        }
        return null;
    }
}
