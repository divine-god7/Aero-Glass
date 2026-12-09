package defpackage;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ht6 extends AbstractSet {
    public final /* synthetic */ byte o = 0;
    public final Map p;

    public ht6(t77 t77Var, Map map) {
        map.getClass();
        this.p = map;
    }

    public final boolean b(Collection collection) {
        return yq6.c(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.o) {
            case u42.s /* 0 */:
                ((jx6) this.p).clear();
                break;
            default:
                Iterator it = iterator();
                while (true) {
                    pz6 pz6Var = (pz6) it;
                    if (!pz6Var.hasNext()) {
                        break;
                    } else {
                        pz6Var.next();
                        pz6Var.remove();
                    }
                }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.o;
        Map map = this.p;
        switch (b) {
            case u42.s /* 0 */:
                Set entrySet = ((jx6) map).q.entrySet();
                entrySet.getClass();
                try {
                    return entrySet.contains(obj);
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            default:
                return map.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.o) {
            case 1:
                return this.p.keySet().containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    public final boolean d(Collection collection) {
        collection.getClass();
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        switch (this.o) {
            case 1:
                return this == obj || this.p.keySet().equals(obj);
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public int hashCode() {
        switch (this.o) {
            case 1:
                return this.p.keySet().hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        byte b = this.o;
        Map map = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return ((jx6) map).isEmpty();
            default:
                return map.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.o;
        Map map = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return new nv6((jx6) map);
            default:
                return new pz6(this, map.entrySet().iterator());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Object obj2;
        byte b = this.o;
        Map map = this.p;
        switch (b) {
            case u42.s /* 0 */:
                if (contains(obj)) {
                    Map.Entry entry = (Map.Entry) obj;
                    entry.getClass();
                    Object key = entry.getKey();
                    zv5 zv5Var = ((jx6) map).r.q;
                    zv5Var.getClass();
                    try {
                        obj2 = zv5Var.remove(key);
                    } catch (ClassCastException | NullPointerException unused) {
                        obj2 = null;
                    }
                    Collection collection = (Collection) obj2;
                    if (collection != null) {
                        collection.size();
                        collection.clear();
                    }
                    break;
                }
                break;
            default:
                Collection collection2 = (Collection) map.remove(obj);
                if (collection2 != null) {
                    int size = collection2.size();
                    collection2.clear();
                    if (size > 0) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        switch (this.o) {
            case u42.s /* 0 */:
                try {
                    if (collection != null) {
                        return yq6.c(this, collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    Iterator it = collection.iterator();
                    boolean z = false;
                    while (it.hasNext()) {
                        z |= remove(it.next());
                    }
                    return z;
                }
            default:
                return b(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        int ceil;
        switch (this.o) {
            case u42.s /* 0 */:
                try {
                    if (collection != null) {
                        return d(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    int size = collection.size();
                    if (size >= 3) {
                        ceil = size < 1073741824 ? (int) Math.ceil(size / 0.75d) : Integer.MAX_VALUE;
                    } else {
                        if (size < 0) {
                            kp.q(ru3.j(size, "expectedSize cannot be negative but was: "));
                            return false;
                        }
                        ceil = size + 1;
                    }
                    HashSet hashSet = new HashSet(ceil);
                    for (Object obj : collection) {
                        if (contains(obj) && (obj instanceof Map.Entry)) {
                            hashSet.add(((Map.Entry) obj).getKey());
                        }
                    }
                    t77 t77Var = ((jx6) this.p).r;
                    ht6 ht6Var = t77Var.o;
                    if (ht6Var == null) {
                        ht6Var = new ht6(t77Var, t77Var.q);
                        t77Var.o = ht6Var;
                    }
                    return ht6Var.retainAll(hashSet);
                }
            default:
                return d(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.o;
        Map map = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return ((jx6) map).q.size();
            default:
                return map.size();
        }
    }

    public ht6(jx6 jx6Var) {
        this.p = jx6Var;
    }
}
