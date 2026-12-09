package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class y83 implements List, vc2 {
    public final z83 o;

    public y83(z83 z83Var) {
        this.o = z83Var;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.o.b(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        z83 z83Var = this.o;
        return z83Var.e(z83Var.q, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.o.g();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.o.h(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.o.h(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        a93.a(i, this);
        return this.o.o[i];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.o.i(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.o.q == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new e83(this, 0, (byte) 1);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        z83 z83Var = this.o;
        Object[] objArr = z83Var.o;
        for (int i = z83Var.q - 1; i >= 0; i--) {
            if (x92.j(obj, objArr[i])) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new e83(this, 0, (byte) 1);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        a93.a(i, this);
        return this.o.k(i);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        z83 z83Var = this.o;
        int i = z83Var.q;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            z83Var.j(it.next());
        }
        return i != z83Var.q;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        z83 z83Var = this.o;
        int i = z83Var.q;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!collection.contains(z83Var.o[i2])) {
                z83Var.k(i2);
            }
        }
        return i != z83Var.q;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        a93.a(i, this);
        Object[] objArr = this.o.o;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.o.q;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        a93.b(this, i, i2);
        return new g83(this, i, i2, (byte) 1);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return or4.h0(this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return or4.i0(this, objArr);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        this.o.a(i, obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new e83(this, i, (byte) 1);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return this.o.e(i, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.o.j(obj);
    }
}
