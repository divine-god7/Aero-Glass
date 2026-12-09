package defpackage;

import java.util.Arrays;
import java.util.Comparator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qn implements Comparator {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    public /* synthetic */ qn(Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.o;
        Object obj3 = this.q;
        Object obj4 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                bg1 bg1Var = (bg1) obj3;
                int compare = ((cd1) obj4).compare(obj, obj2);
                return compare != 0 ? compare : or4.l((Comparable) bg1Var.k(((on) obj2).a), (Comparable) bg1Var.k(((on) obj).a));
            default:
                iw5 iw5Var = (iw5) obj;
                iw5 iw5Var2 = (iw5) obj2;
                if (iw5Var instanceof zw5) {
                    return !(iw5Var2 instanceof zw5) ? 1 : 0;
                }
                if (iw5Var2 instanceof zw5) {
                    return -1;
                }
                rt5 rt5Var = (rt5) obj4;
                return rt5Var == null ? iw5Var.a().compareTo(iw5Var2.a()) : (int) je6.h(rt5Var.c((m40) obj3, Arrays.asList(iw5Var, iw5Var2)).i().doubleValue());
        }
    }
}
