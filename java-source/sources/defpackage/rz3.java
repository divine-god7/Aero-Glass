package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rz3 extends y52 {
    public static final rz3 v;
    public final transient t52 u;

    static {
        n52 n52Var = t52.p;
        v = new rz3(kz3.s, n93.o);
    }

    public rz3(t52 t52Var, Comparator comparator) {
        super(comparator);
        this.u = t52Var;
    }

    @Override // defpackage.v52, defpackage.m52
    public final t52 b() {
        return this.u;
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        int v2 = v(obj, true);
        t52 t52Var = this.u;
        if (v2 == t52Var.size()) {
            return null;
        }
        return t52Var.get(v2);
    }

    @Override // defpackage.m52, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.u, obj, this.r) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (collection instanceof k73) {
            collection = ((k73) collection).g();
        }
        Comparator comparator = this.r;
        if (!m56.a(comparator, collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        z45 it = iterator();
        Iterator it2 = collection.iterator();
        n52 n52Var = (n52) it;
        if (!n52Var.hasNext()) {
            return false;
        }
        Object next = it2.next();
        Object next2 = n52Var.next();
        while (true) {
            try {
                int compare = comparator.compare(next2, next);
                if (compare < 0) {
                    if (!n52Var.hasNext()) {
                        return false;
                    }
                    next2 = n52Var.next();
                } else if (compare == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (compare > 0) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }
    }

    @Override // defpackage.m52
    public final int d(Object[] objArr) {
        return this.u.d(objArr);
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return this.u.q().listIterator(0);
    }

    @Override // defpackage.m52
    public final Object[] e() {
        return this.u.e();
    }

    @Override // defpackage.v52, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        Object next;
        Object next2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (this.u.size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        Comparator comparator = this.r;
        if (!m56.a(comparator, set)) {
            return containsAll(set);
        }
        Iterator it = set.iterator();
        try {
            z45 it2 = iterator();
            do {
                n52 n52Var = (n52) it2;
                if (!n52Var.hasNext()) {
                    return true;
                }
                next = n52Var.next();
                next2 = it.next();
                if (next2 == null) {
                    return false;
                }
            } while (comparator.compare(next, next2) == 0);
            return false;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // defpackage.m52
    public final int f() {
        return this.u.f();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        if (!isEmpty()) {
            return this.u.get(0);
        }
        kp.u();
        return null;
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        int u = u(obj, true) - 1;
        if (u == -1) {
            return null;
        }
        return this.u.get(u);
    }

    @Override // defpackage.m52
    public final int h() {
        return this.u.h();
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        int v2 = v(obj, false);
        t52 t52Var = this.u;
        if (v2 == t52Var.size()) {
            return null;
        }
        return t52Var.get(v2);
    }

    @Override // defpackage.m52
    public final boolean i() {
        return this.u.i();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* renamed from: j */
    public final z45 iterator() {
        return this.u.listIterator(0);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            kp.u();
            return null;
        }
        return this.u.get(r1.size() - 1);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        int u = u(obj, false) - 1;
        if (u == -1) {
            return null;
        }
        return this.u.get(u);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.u.size();
    }

    public final rz3 t(int i, int i2) {
        t52 t52Var = this.u;
        if (i == 0 && i2 == t52Var.size()) {
            return this;
        }
        Comparator comparator = this.r;
        return i < i2 ? new rz3(t52Var.subList(i, i2), comparator) : y52.r(comparator);
    }

    public final int u(Object obj, boolean z) {
        obj.getClass();
        int binarySearch = Collections.binarySearch(this.u, obj, this.r);
        return binarySearch >= 0 ? z ? binarySearch + 1 : binarySearch : ~binarySearch;
    }

    public final int v(Object obj, boolean z) {
        obj.getClass();
        int binarySearch = Collections.binarySearch(this.u, obj, this.r);
        return binarySearch >= 0 ? z ? binarySearch : binarySearch + 1 : ~binarySearch;
    }
}
