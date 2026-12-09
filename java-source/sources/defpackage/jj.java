package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jj implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ List p;

    public jj(List list) {
        this.o = (byte) 9;
        tc5 tc5Var = tc5.v;
        this.p = list;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        List list = this.p;
        switch (b) {
            case u42.s /* 0 */:
                list.get(((Number) obj).intValue());
                return null;
            case 1:
                list.get(((Number) obj).intValue());
                return null;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                list.get(((Number) obj).intValue());
                return null;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                list.get(((Number) obj).intValue());
                return null;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                list.get(((Number) obj).intValue());
                return null;
            case 5:
                String str = (String) list.get(((Number) obj).intValue());
                str.getClass();
                return str;
            case 6:
                list.get(((Number) obj).intValue());
                return null;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                list.get(((Number) obj).intValue());
                return null;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                list.get(((Number) obj).intValue());
                return null;
            case 9:
                return tc5.v.k(list.get(((Number) obj).intValue()));
            default:
                list.get(((Number) obj).intValue());
                return null;
        }
    }

    public jj(mn mnVar, List list) {
        this.o = (byte) 5;
        this.p = list;
    }

    public /* synthetic */ jj(List list, byte b) {
        this.o = b;
        this.p = list;
    }
}
