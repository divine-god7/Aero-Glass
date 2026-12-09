package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class f83 implements List, vc2 {
    public final h83 o;

    public f83(h83 h83Var) {
        this.o = h83Var;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        h83 h83Var = this.o;
        if (i < 0 || i > (i2 = h83Var.b)) {
            u26.e("Index " + i + " must be in 0.." + h83Var.b);
            throw null;
        }
        int i3 = i2 + 1;
        Object[] objArr = h83Var.a;
        if (objArr.length < i3) {
            h83Var.n(i3, objArr);
        }
        Object[] objArr2 = h83Var.a;
        int i4 = h83Var.b;
        if (i != i4) {
            aq.m0(i + 1, i, i4, objArr2, objArr2);
        }
        objArr2[i] = obj;
        h83Var.b++;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        h83 h83Var = this.o;
        if (i < 0 || i > h83Var.b) {
            u26.e("Index " + i + " must be in 0.." + h83Var.b);
            throw null;
        }
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size() + h83Var.b;
        Object[] objArr = h83Var.a;
        if (objArr.length < size) {
            h83Var.n(size, objArr);
        }
        Object[] objArr2 = h83Var.a;
        if (i != h83Var.b) {
            aq.m0(collection.size() + i, i, h83Var.b, objArr2, objArr2);
        }
        for (Object obj : collection) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                w70.g0();
                throw null;
            }
            objArr2[i2 + i] = obj;
            i2 = i3;
        }
        h83Var.b = collection.size() + h83Var.b;
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.o.d();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.o.e(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.o.e(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        hc3.a(i, this);
        return this.o.g(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.o.h(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.o.i();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new e83(this, 0, (byte) 0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        h83 h83Var = this.o;
        Object[] objArr = h83Var.a;
        int i = h83Var.b;
        if (obj == null) {
            for (int i2 = i - 1; -1 < i2; i2--) {
                if (objArr[i2] == null) {
                    return i2;
                }
            }
        } else {
            for (int i3 = i - 1; -1 < i3; i3--) {
                if (obj.equals(objArr[i3])) {
                    return i3;
                }
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new e83(this, 0, (byte) 0);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        hc3.a(i, this);
        return this.o.l(i);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        h83 h83Var = this.o;
        int i = h83Var.b;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            h83Var.k(it.next());
        }
        return i != h83Var.b;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        h83 h83Var = this.o;
        int i = h83Var.b;
        Object[] objArr = h83Var.a;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!collection.contains(objArr[i2])) {
                h83Var.l(i2);
            }
        }
        return i != h83Var.b;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        hc3.a(i, this);
        return this.o.o(i, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.o.b;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        hc3.b(this, i, i2);
        return new g83(this, i, i2, (byte) 0);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        return or4.i0(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new e83(this, i, (byte) 0);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return or4.h0(this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.o.k(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.o.a(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        collection.getClass();
        h83 h83Var = this.o;
        int i = h83Var.b;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            h83Var.a(it.next());
        }
        return i != h83Var.b;
    }
}
