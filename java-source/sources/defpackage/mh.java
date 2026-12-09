package defpackage;

import java.util.Comparator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class mh implements Comparator {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Comparator p;

    public /* synthetic */ mh(Comparator comparator, byte b) {
        this.o = b;
        this.p = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.o;
        Comparator comparator = this.p;
        switch (b) {
            case u42.s /* 0 */:
                int compare = ((qd3) comparator).compare(obj, obj2);
                return compare != 0 ? compare : Long.valueOf(((bk) obj).a.c).compareTo(Long.valueOf(((bk) obj2).a.c));
            case 1:
                int compare2 = ((mh) comparator).compare(obj, obj2);
                return compare2 != 0 ? compare2 : or4.l(((bk) obj).a.a, ((bk) obj2).a.a);
            default:
                int compare3 = ((mh) comparator).compare(obj, obj2);
                return compare3 != 0 ? compare3 : or4.l(((bk) obj).a.b, ((bk) obj2).a.b);
        }
    }
}
