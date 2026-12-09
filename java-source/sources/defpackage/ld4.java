package defpackage;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class ld4 extends ux5 {
    public static LinkedHashSet N(Object obj, Set set) {
        set.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet(v23.Y(set.size()));
        boolean z = false;
        for (Object obj2 : set) {
            boolean z2 = true;
            if (!z && x92.j(obj2, obj)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                linkedHashSet.add(obj2);
            }
        }
        return linkedHashSet;
    }

    public static Set O(Set set, HashSet hashSet) {
        set.getClass();
        if (hashSet.isEmpty()) {
            return v70.Q0(set);
        }
        if (!(hashSet instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(hashSet);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Object obj : set) {
            if (!hashSet.contains(obj)) {
                linkedHashSet2.add(obj);
            }
        }
        return linkedHashSet2;
    }

    public static LinkedHashSet P(Object obj, Set set) {
        set.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet(v23.Y(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(obj);
        return linkedHashSet;
    }

    public static LinkedHashSet Q(Set set, Iterable iterable) {
        set.getClass();
        iterable.getClass();
        Integer valueOf = iterable instanceof Collection ? Integer.valueOf(((Collection) iterable).size()) : null;
        LinkedHashSet linkedHashSet = new LinkedHashSet(v23.Y(valueOf != null ? set.size() + valueOf.intValue() : set.size() * 2));
        linkedHashSet.addAll(set);
        a80.k0(linkedHashSet, iterable);
        return linkedHashSet;
    }
}
