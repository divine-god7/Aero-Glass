package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class xz6 {
    public static Map a(iu1 iu1Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator b = iu1Var.b();
        while (b.hasNext()) {
            Object a = iu1Var.a(b.next());
            Object obj = linkedHashMap.get(a);
            if (obj == null && !linkedHashMap.containsKey(a)) {
                obj = new cz3();
            }
            cz3 cz3Var = (cz3) obj;
            cz3Var.o++;
            linkedHashMap.put(a, cz3Var);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            entry.getClass();
            if ((entry instanceof uc2) && !(entry instanceof wc2)) {
                o35.X(entry, "kotlin.collections.MutableMap.MutableEntry");
                throw null;
            }
            entry.setValue(Integer.valueOf(((cz3) entry.getValue()).o));
        }
        return o35.k(linkedHashMap);
    }
}
