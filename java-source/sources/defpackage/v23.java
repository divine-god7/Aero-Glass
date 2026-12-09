package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class v23 extends u42 {
    public static Object X(Map map, Object obj) {
        map.getClass();
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static int Y(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map Z(dm3... dm3VarArr) {
        if (dm3VarArr.length <= 0) {
            return t31.o;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(Y(dm3VarArr.length));
        a0(linkedHashMap, dm3VarArr);
        return linkedHashMap;
    }

    public static final void a0(HashMap hashMap, dm3[] dm3VarArr) {
        for (dm3 dm3Var : dm3VarArr) {
            hashMap.put(dm3Var.o, dm3Var.p);
        }
    }

    public static Map b0(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return t31.o;
        }
        int i = 0;
        if (size == 1) {
            dm3 dm3Var = (dm3) arrayList.get(0);
            dm3Var.getClass();
            Map singletonMap = Collections.singletonMap(dm3Var.o, dm3Var.p);
            singletonMap.getClass();
            return singletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(Y(arrayList.size()));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            dm3 dm3Var2 = (dm3) obj;
            linkedHashMap.put(dm3Var2.o, dm3Var2.p);
        }
        return linkedHashMap;
    }

    public static Map c0(LinkedHashMap linkedHashMap) {
        int size = linkedHashMap.size();
        if (size == 0) {
            return t31.o;
        }
        if (size != 1) {
            return new LinkedHashMap(linkedHashMap);
        }
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        Map singletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        singletonMap.getClass();
        return singletonMap;
    }
}
