package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class d47 {
    public static qu2 a(pu2 pu2Var) {
        pu2Var.getClass();
        switch (pu2Var.ordinal()) {
            case u42.s /* 0 */:
                return qu2.f;
            case 1:
                return qu2.h;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return qu2.i;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
            case 6:
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return qu2.g;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return qu2.j;
            case 5:
                return qu2.k;
            default:
                g24.c();
                return null;
        }
    }
}
