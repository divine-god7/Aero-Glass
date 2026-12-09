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
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class us2 extends q0 implements RandomAccess, Serializable {
    public Object[] o;
    public final int p;
    public int q;
    public final us2 r;
    public final ws2 s;

    public us2(Object[] objArr, int i, int i2, us2 us2Var, ws2 ws2Var) {
        int i3;
        objArr.getClass();
        this.o = objArr;
        this.p = i;
        this.q = i2;
        this.r = us2Var;
        this.s = ws2Var;
        i3 = ((AbstractList) ws2Var).modCount;
        ((AbstractList) this).modCount = i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        j();
        i();
        int i2 = this.q;
        if (i < 0 || i > i2) {
            kp.m(ru3.i(i, i2, "index: ", ", size: "));
        } else {
            h(this.p + i, obj);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        j();
        i();
        int i2 = this.q;
        if (i < 0 || i > i2) {
            kp.m(ru3.i(i, i2, "index: ", ", size: "));
            return false;
        }
        int size = collection.size();
        f(this.p + i, collection, size);
        return size > 0;
    }

    @Override // defpackage.q0
    public final int b() {
        i();
        return this.q;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        j();
        i();
        o(this.p, this.q);
    }

    @Override // defpackage.q0
    public final Object d(int i) {
        j();
        i();
        int i2 = this.q;
        if (i >= 0 && i < i2) {
            return l(this.p + i);
        }
        kp.m(ru3.i(i, i2, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        i();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.o;
            int i = this.q;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (x92.j(objArr[this.p + i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        ws2 ws2Var = this.s;
        us2 us2Var = this.r;
        if (us2Var != null) {
            us2Var.f(i, collection, i2);
        } else {
            ws2 ws2Var2 = ws2.r;
            ws2Var.f(i, collection, i2);
        }
        this.o = ws2Var.o;
        this.q += i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        i();
        int i2 = this.q;
        if (i >= 0 && i < i2) {
            return this.o[this.p + i];
        }
        kp.m(ru3.i(i, i2, "index: ", ", size: "));
        return null;
    }

    public final void h(int i, Object obj) {
        ((AbstractList) this).modCount++;
        ws2 ws2Var = this.s;
        us2 us2Var = this.r;
        if (us2Var != null) {
            us2Var.h(i, obj);
        } else {
            ws2 ws2Var2 = ws2.r;
            ws2Var.h(i, obj);
        }
        this.o = ws2Var.o;
        this.q++;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        i();
        Object[] objArr = this.o;
        int i = this.q;
        int i2 = 1;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[this.p + i3];
            i2 = (i2 * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return i2;
    }

    public final void i() {
        int i;
        i = ((AbstractList) this.s).modCount;
        if (i == ((AbstractList) this).modCount) {
            return;
        }
        kp.d();
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        i();
        for (int i = 0; i < this.q; i++) {
            if (x92.j(this.o[this.p + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        i();
        return this.q == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j() {
        if (this.s.q) {
            throw new UnsupportedOperationException();
        }
    }

    public final Object l(int i) {
        Object l;
        ((AbstractList) this).modCount++;
        us2 us2Var = this.r;
        if (us2Var != null) {
            l = us2Var.l(i);
        } else {
            ws2 ws2Var = ws2.r;
            l = this.s.l(i);
        }
        this.q--;
        return l;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        i();
        for (int i = this.q - 1; i >= 0; i--) {
            if (x92.j(this.o[this.p + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        i();
        int i2 = this.q;
        if (i >= 0 && i <= i2) {
            return new rv1(this, i);
        }
        kp.m(ru3.i(i, i2, "index: ", ", size: "));
        return null;
    }

    public final void o(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        us2 us2Var = this.r;
        if (us2Var != null) {
            us2Var.o(i, i2);
        } else {
            ws2 ws2Var = ws2.r;
            this.s.o(i, i2);
        }
        this.q -= i2;
    }

    public final int p(int i, int i2, Collection collection, boolean z) {
        int p;
        us2 us2Var = this.r;
        if (us2Var != null) {
            p = us2Var.p(i, i2, collection, z);
        } else {
            ws2 ws2Var = ws2.r;
            p = this.s.p(i, i2, collection, z);
        }
        if (p > 0) {
            ((AbstractList) this).modCount++;
        }
        this.q -= p;
        return p;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        j();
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
        j();
        i();
        return p(this.p, this.q, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        j();
        i();
        return p(this.p, this.q, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        j();
        i();
        int i2 = this.q;
        if (i < 0 || i >= i2) {
            kp.m(ru3.i(i, i2, "index: ", ", size: "));
            return null;
        }
        Object[] objArr = this.o;
        int i3 = this.p;
        Object obj2 = objArr[i3 + i];
        objArr[i3 + i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        ux5.h(i, i2, this.q);
        return new us2(this.o, this.p + i, i2 - i, this, this.s);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        i();
        int length = objArr.length;
        int i = this.q;
        Object[] objArr2 = this.o;
        int i2 = this.p;
        if (length < i) {
            Object[] copyOfRange = Arrays.copyOfRange(objArr2, i2, i + i2, objArr.getClass());
            copyOfRange.getClass();
            return copyOfRange;
        }
        aq.m0(0, i2, i + i2, objArr2, objArr);
        int i3 = this.q;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        i();
        return or4.f0(this.o, this.p, this.q, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        j();
        i();
        h(this.p + this.q, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        i();
        Object[] objArr = this.o;
        int i = this.q;
        int i2 = this.p;
        return aq.r0(objArr, i2, i + i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        j();
        i();
        int size = collection.size();
        f(this.p + this.q, collection, size);
        return size > 0;
    }
}
