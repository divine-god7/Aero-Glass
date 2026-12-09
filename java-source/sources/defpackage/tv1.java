package defpackage;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class tv1 implements List, uc2 {
    public final h83 o = new h83(16);
    public final x73 p = new x73(16);
    public int q = -1;

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ void addFirst(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ void addLast(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final long b() {
        long a;
        a = i07.a(Float.POSITIVE_INFINITY, false, false);
        int i = this.q + 1;
        int i2 = this.o.b - 1;
        if (i > i2) {
            return a;
        }
        while (i >= 0) {
            x73 x73Var = this.p;
            if (i >= x73Var.b) {
                break;
            }
            long j = x73Var.a[i];
            if (fu6.a(j, a) < 0) {
                a = j;
            }
            if ((fu6.b(a) < 0.0f && fu6.d(a)) || i == i2) {
                return a;
            }
            i++;
        }
        u26.e("Index must be between 0 and size");
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.q = -1;
        this.o.d();
        this.p.b = 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof f53) && indexOf((f53) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((f53) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void d(int i, int i2) {
        x73 x73Var;
        int i3;
        if (i >= i2) {
            return;
        }
        this.o.m(i, i2);
        if (i < 0 || i > (i3 = (x73Var = this.p).b) || i2 < 0 || i2 > i3) {
            u26.e("Index must be between 0 and size");
            throw null;
        }
        if (i2 < i) {
            u26.c("The end index must be < start index");
            throw null;
        }
        if (i2 != i) {
            if (i2 < i3) {
                long[] jArr = x73Var.a;
                aq.o0(jArr, jArr, i, i2, i3);
            }
            x73Var.b -= i2 - i;
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        Object g = this.o.g(i);
        g.getClass();
        return (f53) g;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof f53)) {
            return -1;
        }
        f53 f53Var = (f53) obj;
        h83 h83Var = this.o;
        int i = h83Var.b - 1;
        if (i < 0) {
            return -1;
        }
        int i2 = 0;
        while (!x92.j(h83Var.g(i2), f53Var)) {
            if (i2 == i) {
                return -1;
            }
            i2++;
        }
        return i2;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.o.i();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new rv1(this, 0, 7);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj instanceof f53) {
            f53 f53Var = (f53) obj;
            h83 h83Var = this.o;
            for (int i = h83Var.b - 1; -1 < i; i--) {
                if (x92.j(h83Var.g(i), f53Var)) {
                    return i;
                }
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new rv1(this, 0, 7);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object removeFirst() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object removeLast() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.o.b;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        return new sv1(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return or4.h0(this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return or4.i0(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new rv1(this, i, 6);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
