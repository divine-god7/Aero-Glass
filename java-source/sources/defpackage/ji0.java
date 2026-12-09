package defpackage;

import java.io.File;
import java.util.Comparator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ji0 implements Comparator {
    public final /* synthetic */ byte o;

    public /* synthetic */ ji0(byte b) {
        this.o = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.o) {
            case u42.s /* 0 */:
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
            case 1:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                String name = ((File) obj).getName();
                byte b = fk0.f;
                return name.substring(0, b).compareTo(((File) obj2).getName().substring(0, b));
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return x92.p(((tn2) obj).getIndex(), ((tn2) obj2).getIndex());
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return ((Number) ib4.b.f(obj, obj2)).intValue();
            default:
                return ((bt) ((bj0) obj)).a.compareTo(((bt) ((bj0) obj2)).a);
        }
    }
}
