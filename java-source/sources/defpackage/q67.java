package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class q67 extends AbstractCollection implements List {
    public final Object o;
    public Collection p;
    public final q67 q;
    public final Collection r;
    public final /* synthetic */ t77 s;
    public final /* synthetic */ t77 t;

    public q67(t77 t77Var, Object obj, List list, q67 q67Var) {
        this.t = t77Var;
        this.s = t77Var;
        this.o = obj;
        this.p = list;
        this.q = q67Var;
        this.r = q67Var == null ? null : q67Var.p;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        zzb();
        boolean isEmpty = this.p.isEmpty();
        boolean add = this.p.add(obj);
        if (!add || !isEmpty) {
            return add;
        }
        b();
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = ((List) this.p).addAll(i, collection);
        if (addAll) {
            this.p.size();
            if (size == 0) {
                b();
                return true;
            }
        }
        return addAll;
    }

    public final void b() {
        q67 q67Var = this.q;
        if (q67Var != null) {
            q67Var.b();
            return;
        }
        this.s.q.put(this.o, this.p);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (size() == 0) {
            return;
        }
        this.p.clear();
        d();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        zzb();
        return this.p.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        zzb();
        return this.p.containsAll(collection);
    }

    public final void d() {
        q67 q67Var = this.q;
        if (q67Var != null) {
            q67Var.d();
        } else if (this.p.isEmpty()) {
            this.s.q.remove(this.o);
        }
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        zzb();
        return this.p.equals(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzb();
        return ((List) this.p).get(i);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        zzb();
        return this.p.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        zzb();
        return ((List) this.p).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        zzb();
        return new nv6(this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        zzb();
        return ((List) this.p).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        zzb();
        return new b67(this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        zzb();
        Object remove = ((List) this.p).remove(i);
        d();
        return remove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        size();
        boolean removeAll = this.p.removeAll(collection);
        if (removeAll) {
            this.p.size();
            d();
        }
        return removeAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        size();
        boolean retainAll = this.p.retainAll(collection);
        if (retainAll) {
            this.p.size();
            d();
        }
        return retainAll;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        zzb();
        return ((List) this.p).set(i, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        zzb();
        return this.p.size();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        zzb();
        List subList = ((List) this.p).subList(i, i2);
        q67 q67Var = this.q;
        if (q67Var == null) {
            q67Var = this;
        }
        boolean z = subList instanceof RandomAccess;
        Object obj = this.o;
        t77 t77Var = this.t;
        return z ? new s27(t77Var, obj, subList, q67Var) : new q67(t77Var, obj, subList, q67Var);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        zzb();
        return this.p.toString();
    }

    public final void zzb() {
        q67 q67Var = this.q;
        if (q67Var != null) {
            q67Var.zzb();
            if (q67Var.p == this.r) {
                return;
            }
            kp.d();
            return;
        }
        if (this.p.isEmpty()) {
            Collection collection = (Collection) this.s.q.get(this.o);
            if (collection != null) {
                this.p = collection;
            }
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        zzb();
        return new b67(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        zzb();
        boolean remove = this.p.remove(obj);
        if (remove) {
            d();
        }
        return remove;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        zzb();
        boolean isEmpty = this.p.isEmpty();
        ((List) this.p).add(i, obj);
        if (isEmpty) {
            b();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = this.p.addAll(collection);
        if (addAll) {
            this.p.size();
            if (size == 0) {
                b();
                return true;
            }
        }
        return addAll;
    }
}
