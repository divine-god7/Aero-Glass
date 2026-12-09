package defpackage;

import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class o37 {
    public static List a(List list) {
        return list instanceof t52 ? ((t52) list).q() : list instanceof it2 ? ((it2) list).o : list instanceof RandomAccess ? new gt2(list) : new it2(list);
    }
}
