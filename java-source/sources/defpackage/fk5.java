package defpackage;

import java.util.Comparator;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fk5 implements Comparator {
    public final /* synthetic */ byte o;

    public /* synthetic */ fk5(byte b) {
        this.o = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.o) {
            case u42.s /* 0 */:
                String str = ((bk) obj).b;
                Locale locale = Locale.ROOT;
                String lowerCase = str.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = ((bk) obj2).b.toLowerCase(locale);
                lowerCase2.getClass();
                return lowerCase.compareTo(lowerCase2);
            case 1:
                int a = yk2.a(obj);
                int a2 = yk2.a(obj2);
                if (a != a2) {
                    if (a == 0) {
                        throw null;
                    }
                    if (a2 != 0) {
                        return a - a2;
                    }
                    throw null;
                }
                int D = ru3.D(a);
                if (D == 0) {
                    return ((Boolean) obj).compareTo((Boolean) obj2);
                }
                if (D == 1) {
                    return ((String) obj).compareTo((String) obj2);
                }
                if (D == 2) {
                    return ((Long) obj).compareTo((Long) obj2);
                }
                if (D == 3) {
                    return ((Double) obj).compareTo((Double) obj2);
                }
                throw null;
            default:
                return ((String) ((Map.Entry) obj).getKey()).compareTo((String) ((Map.Entry) obj2).getKey());
        }
    }
}
