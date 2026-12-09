package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ld1 {
    public final LinkedHashMap a;
    public final String b;

    public ld1(String str, LinkedHashMap linkedHashMap) {
        str.getClass();
        this.a = linkedHashMap;
        this.b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String a(List list) {
        String str;
        list.getClass();
        ph.o.getClass();
        ArrayList t0 = v70.t0(list);
        ph phVar = null;
        if (!t0.isEmpty()) {
            Map a = xz6.a(new oh(t0));
            Collection values = a.values();
            values.getClass();
            Iterator it = values.iterator();
            if (!it.hasNext()) {
                kp.u();
                return null;
            }
            Comparable comparable = (Comparable) it.next();
            while (it.hasNext()) {
                Comparable comparable2 = (Comparable) it.next();
                if (comparable.compareTo(comparable2) < 0) {
                    comparable = comparable2;
                }
            }
            int intValue = ((Number) comparable).intValue();
            int size = t0.size();
            int i = 0;
            while (i < size) {
                Object obj = t0.get(i);
                i++;
                ph phVar2 = (ph) obj;
                if (((Number) v23.X(a, phVar2)).intValue() == intValue) {
                    phVar = phVar2;
                }
            }
            kp.g("Collection contains no element matching the predicate.");
            return null;
        }
        return (phVar == null || (str = (String) v23.X(this.a, phVar)) == null) ? this.b : str;
    }
}
