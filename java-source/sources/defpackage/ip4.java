package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ip4 implements Collection, uc2 {
    public final i83 o;

    public ip4() {
        int i = ji3.a;
        this.o = new i83(6);
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        return this.o.a(obj);
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        this.o.b();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.o.c(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.o.c(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.o.g == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new l83(this.o).iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        return this.o.g(obj);
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.o.g(collection);
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        return this.o.i(collection);
    }

    @Override // java.util.Collection
    public final int size() {
        return this.o.g;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return or4.h0(this);
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return or4.i0(this, objArr);
    }
}
