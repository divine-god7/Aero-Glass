package defpackage;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jx6 extends AbstractMap {
    public transient ht6 o;
    public transient o23 p;
    public final transient Map q;
    public final /* synthetic */ t77 r;

    public jx6(t77 t77Var, Map map) {
        this.r = t77Var;
        this.q = map;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        zv5 zv5Var = this.r.q;
        if (this.q == zv5Var) {
            Iterator it = zv5Var.values().iterator();
            while (it.hasNext()) {
                ((Collection) it.next()).clear();
            }
            zv5Var.clear();
            return;
        }
        nv6 nv6Var = new nv6(this);
        while (nv6Var.hasNext()) {
            nv6Var.next();
            nv6Var.remove();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.q;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        ht6 ht6Var = this.o;
        if (ht6Var != null) {
            return ht6Var;
        }
        ht6 ht6Var2 = new ht6(this);
        this.o = ht6Var2;
        return ht6Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.q.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Map map = this.q;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        List list = (List) collection;
        boolean z = list instanceof RandomAccess;
        t77 t77Var = this.r;
        return z ? new s27(t77Var, obj, list, null) : new q67(t77Var, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.q.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        t77 t77Var = this.r;
        ht6 ht6Var = t77Var.o;
        if (ht6Var != null) {
            return ht6Var;
        }
        ht6 ht6Var2 = new ht6(t77Var, t77Var.q);
        t77Var.o = ht6Var2;
        return ht6Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        Collection collection = (Collection) this.q.remove(obj);
        if (collection == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(3);
        arrayList.addAll(collection);
        collection.size();
        collection.clear();
        return arrayList;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.q.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.q.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        o23 o23Var = this.p;
        if (o23Var != null) {
            return o23Var;
        }
        o23 o23Var2 = new o23(this);
        this.p = o23Var2;
        return o23Var2;
    }
}
