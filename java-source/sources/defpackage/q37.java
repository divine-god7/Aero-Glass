package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class q37 {
    public static final LinkedHashMap a(ArrayList arrayList, long j, long j2, Set set) {
        long longValue;
        HashMap hashMap = new HashMap();
        HashSet hashSet = new HashSet();
        HashMap hashMap2 = new HashMap();
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            i35 i35Var = (i35) obj;
            String str = (String) i35Var.o;
            boolean booleanValue = ((Boolean) i35Var.p).booleanValue();
            long longValue2 = ((Number) i35Var.q).longValue();
            if (!set.contains(str)) {
                long z = b33.z(longValue2, j, j2);
                boolean add = hashSet.add(str);
                if (booleanValue) {
                    hashMap.putIfAbsent(str, Long.valueOf(z));
                } else {
                    Long l = (Long) hashMap.remove(str);
                    if (l != null) {
                        longValue = l.longValue();
                    } else if (add) {
                        longValue = j;
                    }
                    Long l2 = (Long) hashMap2.get(str);
                    long j3 = z - longValue;
                    hashMap2.put(str, Long.valueOf((l2 != null ? l2.longValue() : 0L) + (j3 >= 0 ? j3 : 0L)));
                }
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            long longValue3 = ((Number) entry.getValue()).longValue();
            Long l3 = (Long) hashMap2.get(str2);
            long longValue4 = l3 != null ? l3.longValue() : 0L;
            long j4 = j2 - longValue3;
            if (j4 < 0) {
                j4 = 0;
            }
            hashMap2.put(str2, Long.valueOf(longValue4 + j4));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (((Number) entry2.getValue()).longValue() > 0) {
                linkedHashMap.put(entry2.getKey(), entry2.getValue());
            }
        }
        return linkedHashMap;
    }
}
