package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class tf1 {
    public final Map a;
    public final long b;

    static {
        new tf1(t31.o, 0L);
    }

    public tf1(Map map, long j) {
        map.getClass();
        this.a = map;
        this.b = j;
    }

    public final double a(String str) {
        Iterable iterable = (List) this.a.get(str);
        if (iterable == null) {
            iterable = s31.o;
        }
        Iterator it = iterable.iterator();
        double d = 0.0d;
        while (it.hasNext()) {
            long longValue = this.b - ((Number) it.next()).longValue();
            if (longValue < 0) {
                longValue = 0;
            }
            d += Math.pow(0.5d, (longValue / 8.64E7d) / 7.0d);
        }
        return d;
    }
}
