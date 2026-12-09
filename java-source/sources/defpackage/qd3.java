package defpackage;

import java.util.Comparator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class qd3 implements Comparator {
    public static final qd3 p = new qd3(0);
    public final /* synthetic */ byte o;

    public /* synthetic */ qd3(byte b) {
        this.o = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        long timestamp;
        long timestamp2;
        switch (this.o) {
            case u42.s /* 0 */:
                gl2 gl2Var = (gl2) obj;
                gl2 gl2Var2 = (gl2) obj2;
                int p2 = x92.p(gl2Var2.D, gl2Var.D);
                return p2 != 0 ? p2 : x92.p(gl2Var.hashCode(), gl2Var2.hashCode());
            case 1:
                return Integer.valueOf(((aw3) obj).b.ordinal()).compareTo(Integer.valueOf(((aw3) obj2).b.ordinal()));
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return String.CASE_INSENSITIVE_ORDER.compare(((bk) obj).b, ((bk) obj2).b);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                timestamp = f3.d(obj).getTimestamp();
                Long valueOf = Long.valueOf(timestamp);
                timestamp2 = f3.d(obj2).getTimestamp();
                return valueOf.compareTo(Long.valueOf(timestamp2));
            case su3.LONG_FIELD_NUMBER /* 4 */:
                gl2 gl2Var3 = (gl2) obj;
                gl2 gl2Var4 = (gl2) obj2;
                int p3 = x92.p(gl2Var3.D, gl2Var4.D);
                return p3 != 0 ? p3 : x92.p(gl2Var3.hashCode(), gl2Var4.hashCode());
            case 5:
                return Integer.valueOf(((qz1) obj).b).compareTo(Integer.valueOf(((qz1) obj2).b));
            default:
                return Integer.valueOf(((hz1) obj).d).compareTo(Integer.valueOf(((hz1) obj2).d));
        }
    }
}
