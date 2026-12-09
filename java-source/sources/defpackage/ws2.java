package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ws2 extends q0 implements RandomAccess, Serializable {
    public static final ws2 r;
    public Object[] o;
    public int p;
    public boolean q;

    static {
        ws2 ws2Var = new ws2(0);
        ws2Var.q = true;
        r = ws2Var;
    }

    public ws2(int i) {
        if (i >= 0) {
            this.o = new Object[i];
        } else {
            kp.q("capacity must be non-negative.");
            throw null;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        i();
        int i2 = this.p;
        if (i < 0 || i > i2) {
            kp.m(ru3.i(i, i2, "index: ", ", size: "));
            return;
        }
        ((AbstractList) this).modCount++;
        j(i, 1);
        this.o[i] = obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        i();
        int i2 = this.p;
        if (i < 0 || i > i2) {
            kp.m(ru3.i(i, i2, "index: ", ", size: "));
            return false;
        }
        int size = collection.size();
        f(i, collection, size);
        return size > 0;
    }

    @Override // defpackage.q0
    public final int b() {
        return this.p;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        i();
        o(0, this.p);
    }

    @Override // defpackage.q0
    public final Object d(int i) {
        i();
        int i2 = this.p;
        if (i >= 0 && i < i2) {
            return l(i);
        }
        kp.m(ru3.i(i, i2, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.o;
            int i = this.p;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (x92.j(objArr[i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        j(i, i2);
        Iterator it = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            this.o[i + i3] = it.next();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int i2 = this.p;
        if (i >= 0 && i < i2) {
            return this.o[i];
        }
        kp.m(ru3.i(i, i2, "index: ", ", size: "));
        return null;
    }

    public final void h(int i, Object obj) {
        ((AbstractList) this).modCount++;
        j(i, 1);
        this.o[i] = obj;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.o;
        int i = this.p;
        int i2 = 1;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            i2 = (i2 * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return i2;
    }

    public final void i() {
        if (this.q) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i = 0; i < this.p; i++) {
            if (x92.j(this.o[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.p == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j(int i, int i2) {
        int i3 = this.p + i2;
        if (i3 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.o;
        if (i3 > objArr.length) {
            int length = objArr.length;
            int i4 = length + (length >> 1);
            if (i4 - i3 < 0) {
                i4 = i3;
            }
            if (i4 - 2147483639 > 0) {
                i4 = i3 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            objArr = Arrays.copyOf(objArr, i4);
            this.o = objArr;
        }
        aq.m0(i + i2, i, this.p, objArr, objArr);
        this.p += i2;
    }

    public final Object l(int i) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.o;
        Object obj = objArr[i];
        aq.m0(i, i + 1, this.p, objArr, objArr);
        Object[] objArr2 = this.o;
        int i2 = this.p - 1;
        objArr2.getClass();
        objArr2[i2] = null;
        this.p--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i = this.p - 1; i >= 0; i--) {
            if (x92.j(this.o[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        int i2 = this.p;
        if (i >= 0 && i <= i2) {
            return new vs2(this, i);
        }
        kp.m(ru3.i(i, i2, "index: ", ", size: "));
        return null;
    }

    public final void o(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.o;
        aq.m0(i, i + i2, this.p, objArr, objArr);
        Object[] objArr2 = this.o;
        int i3 = this.p;
        or4.X(objArr2, i3 - i2, i3);
        this.p -= i2;
    }

    public final int p(int i, int i2, Collection collection, boolean z) {
        Object[] objArr;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            objArr = this.o;
            if (i3 >= i2) {
                break;
            }
            int i5 = i + i3;
            if (collection.contains(objArr[i5]) == z) {
                Object[] objArr2 = this.o;
                i3++;
                objArr2[i4 + i] = objArr2[i5];
                i4++;
            } else {
                i3++;
            }
        }
        int i6 = i2 - i4;
        aq.m0(i + i4, i2 + i, this.p, objArr, objArr);
        Object[] objArr3 = this.o;
        int i7 = this.p;
        or4.X(objArr3, i7 - i6, i7);
        if (i6 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.p -= i6;
        return i6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        i();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            d(indexOf);
        }
        return indexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        i();
        return p(0, this.p, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        i();
        return p(0, this.p, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        i();
        int i2 = this.p;
        if (i < 0 || i >= i2) {
            kp.m(ru3.i(i, i2, "index: ", ", size: "));
            return null;
        }
        Object[] objArr = this.o;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        ux5.h(i, i2, this.p);
        return new us2(this.o, i, i2 - i, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.p;
        Object[] objArr2 = this.o;
        if (length < i) {
            Object[] copyOfRange = Arrays.copyOfRange(objArr2, 0, i, objArr.getClass());
            copyOfRange.getClass();
            return copyOfRange;
        }
        aq.m0(0, 0, i, objArr2, objArr);
        int i2 = this.p;
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return or4.f0(this.o, 0, this.p, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        i();
        int i = this.p;
        ((AbstractList) this).modCount++;
        j(i, 1);
        this.o[i] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return aq.r0(this.o, 0, this.p);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        i();
        int size = collection.size();
        f(this.p, collection, size);
        return size > 0;
    }
}
