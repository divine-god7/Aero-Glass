package defpackage;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class rp extends q0 {
    public static final Object[] r = new Object[0];
    public int o;
    public Object[] p;
    public int q;

    public rp(int i) {
        Object[] objArr;
        if (i == 0) {
            objArr = r;
        } else {
            if (i <= 0) {
                kp.q(ru3.j(i, "Illegal Capacity: "));
                throw null;
            }
            objArr = new Object[i];
        }
        this.p = objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2 = this.q;
        if (i < 0 || i > i2) {
            kp.m(ru3.i(i, i2, "index: ", ", size: "));
            return;
        }
        if (i == i2) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        p();
        f(this.q + 1);
        int o = o(this.o + i);
        int i3 = this.q;
        if (i < ((i3 + 1) >> 1)) {
            int length = o == 0 ? this.p.length - 1 : o - 1;
            int i4 = this.o;
            int length2 = i4 == 0 ? this.p.length - 1 : i4 - 1;
            Object[] objArr = this.p;
            if (length >= i4) {
                objArr[length2] = objArr[i4];
                aq.m0(i4, i4 + 1, length + 1, objArr, objArr);
            } else {
                aq.m0(i4 - 1, i4, objArr.length, objArr, objArr);
                Object[] objArr2 = this.p;
                objArr2[objArr2.length - 1] = objArr2[0];
                aq.m0(0, 1, length + 1, objArr2, objArr2);
            }
            this.p[length] = obj;
            this.o = length2;
        } else {
            int o2 = o(i3 + this.o);
            Object[] objArr3 = this.p;
            if (o < o2) {
                aq.m0(o + 1, o, o2, objArr3, objArr3);
            } else {
                aq.m0(1, 0, o2, objArr3, objArr3);
                Object[] objArr4 = this.p;
                objArr4[0] = objArr4[objArr4.length - 1];
                aq.m0(o + 1, o, objArr4.length - 1, objArr4, objArr4);
            }
            this.p[o] = obj;
        }
        this.q++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        int i2 = this.q;
        if (i < 0 || i > i2) {
            kp.m(ru3.i(i, i2, "index: ", ", size: "));
            return false;
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i == this.q) {
            return addAll(collection);
        }
        p();
        f(collection.size() + this.q);
        int o = o(this.q + this.o);
        int o2 = o(this.o + i);
        int size = collection.size();
        if (i >= ((this.q + 1) >> 1)) {
            int i3 = o2 + size;
            Object[] objArr = this.p;
            if (o2 < o) {
                int i4 = size + o;
                if (i4 <= objArr.length) {
                    aq.m0(i3, o2, o, objArr, objArr);
                } else if (i3 >= objArr.length) {
                    aq.m0(i3 - objArr.length, o2, o, objArr, objArr);
                } else {
                    int length = o - (i4 - objArr.length);
                    aq.m0(0, length, o, objArr, objArr);
                    Object[] objArr2 = this.p;
                    aq.m0(i3, o2, length, objArr2, objArr2);
                }
            } else {
                aq.m0(size, 0, o, objArr, objArr);
                Object[] objArr3 = this.p;
                if (i3 >= objArr3.length) {
                    aq.m0(i3 - objArr3.length, o2, objArr3.length, objArr3, objArr3);
                } else {
                    aq.m0(0, objArr3.length - size, objArr3.length, objArr3, objArr3);
                    Object[] objArr4 = this.p;
                    aq.m0(i3, o2, objArr4.length - size, objArr4, objArr4);
                }
            }
            e(o2, collection);
            return true;
        }
        int i5 = this.o;
        int i6 = i5 - size;
        Object[] objArr5 = this.p;
        if (o2 < i5) {
            aq.m0(i6, i5, objArr5.length, objArr5, objArr5);
            Object[] objArr6 = this.p;
            if (size >= o2) {
                aq.m0(objArr6.length - size, 0, o2, objArr6, objArr6);
            } else {
                aq.m0(objArr6.length - size, 0, size, objArr6, objArr6);
                Object[] objArr7 = this.p;
                aq.m0(0, size, o2, objArr7, objArr7);
            }
        } else if (i6 >= 0) {
            aq.m0(i6, i5, o2, objArr5, objArr5);
        } else {
            i6 += objArr5.length;
            int i7 = o2 - i5;
            int length2 = objArr5.length - i6;
            if (length2 >= i7) {
                aq.m0(i6, i5, o2, objArr5, objArr5);
            } else {
                aq.m0(i6, i5, i5 + length2, objArr5, objArr5);
                Object[] objArr8 = this.p;
                aq.m0(0, this.o + length2, o2, objArr8, objArr8);
            }
        }
        this.o = i6;
        e(j(o2 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        p();
        f(this.q + 1);
        int i = this.o;
        if (i == 0) {
            i = this.p.length;
        }
        int i2 = i - 1;
        this.o = i2;
        this.p[i2] = obj;
        this.q++;
    }

    public final void addLast(Object obj) {
        p();
        f(this.q + 1);
        this.p[o(this.q + this.o)] = obj;
        this.q++;
    }

    @Override // defpackage.q0
    public final int b() {
        return this.q;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            p();
            l(this.o, o(this.q + this.o));
        }
        this.o = 0;
        this.q = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.q0
    public final Object d(int i) {
        int i2 = this.q;
        if (i < 0 || i >= i2) {
            kp.m(ru3.i(i, i2, "index: ", ", size: "));
            return null;
        }
        if (i == b() - 1) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        p();
        int o = o(this.o + i);
        Object[] objArr = this.p;
        Object obj = objArr[o];
        int i3 = this.q >> 1;
        int i4 = this.o;
        if (i < i3) {
            if (o >= i4) {
                aq.m0(i4 + 1, i4, o, objArr, objArr);
            } else {
                aq.m0(1, 0, o, objArr, objArr);
                Object[] objArr2 = this.p;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i5 = this.o;
                aq.m0(i5 + 1, i5, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.p;
            int i6 = this.o;
            objArr3[i6] = null;
            this.o = h(i6);
        } else {
            int o2 = o((b() - 1) + i4);
            Object[] objArr4 = this.p;
            if (o <= o2) {
                aq.m0(o, o + 1, o2 + 1, objArr4, objArr4);
            } else {
                aq.m0(o, o + 1, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.p;
                objArr5[objArr5.length - 1] = objArr5[0];
                aq.m0(0, 1, o2 + 1, objArr5, objArr5);
            }
            this.p[o2] = null;
        }
        this.q--;
        return obj;
    }

    public final void e(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.p.length;
        while (i < length && it.hasNext()) {
            this.p[i] = it.next();
            i++;
        }
        int i2 = this.o;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.p[i3] = it.next();
        }
        this.q = collection.size() + this.q;
    }

    public final void f(int i) {
        if (i < 0) {
            kp.w("Deque is too big.");
            return;
        }
        Object[] objArr = this.p;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == r) {
            if (i < 10) {
                i = 10;
            }
            this.p = new Object[i];
            return;
        }
        int length = objArr.length;
        int i2 = length + (length >> 1);
        if (i2 - i < 0) {
            i2 = i;
        }
        if (i2 - 2147483639 > 0) {
            i2 = i > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i2];
        aq.m0(0, this.o, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.p;
        int length2 = objArr3.length;
        int i3 = this.o;
        aq.m0(length2 - i3, 0, i3, objArr3, objArr2);
        this.o = 0;
        this.p = objArr2;
    }

    public final Object first() {
        if (!isEmpty()) {
            return this.p[this.o];
        }
        kp.g("ArrayDeque is empty.");
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int i2 = this.q;
        if (i >= 0 && i < i2) {
            return this.p[o(this.o + i)];
        }
        kp.m(ru3.i(i, i2, "index: ", ", size: "));
        return null;
    }

    public final int h(int i) {
        if (i == this.p.length - 1) {
            return 0;
        }
        return i + 1;
    }

    public final Object i() {
        if (isEmpty()) {
            return null;
        }
        return this.p[o((b() - 1) + this.o)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int o = o(this.q + this.o);
        int i2 = this.o;
        if (i2 < o) {
            while (i2 < o) {
                if (x92.j(obj, this.p[i2])) {
                    i = this.o;
                } else {
                    i2++;
                }
            }
            return -1;
        }
        if (isEmpty() || (i2 = this.o) < o) {
            return -1;
        }
        int length = this.p.length;
        while (true) {
            if (i2 >= length) {
                for (int i3 = 0; i3 < o; i3++) {
                    if (x92.j(obj, this.p[i3])) {
                        i2 = i3 + this.p.length;
                        i = this.o;
                    }
                }
                return -1;
            }
            if (x92.j(obj, this.p[i2])) {
                i = this.o;
                break;
            }
            i2++;
        }
        return i2 - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return b() == 0;
    }

    public final int j(int i) {
        return i < 0 ? i + this.p.length : i;
    }

    public final void l(int i, int i2) {
        Object[] objArr = this.p;
        if (i < i2) {
            Arrays.fill(objArr, i, i2, (Object) null);
        } else {
            Arrays.fill(objArr, i, objArr.length, (Object) null);
            Arrays.fill(this.p, 0, i2, (Object) null);
        }
    }

    public final Object last() {
        if (isEmpty()) {
            kp.g("ArrayDeque is empty.");
            return null;
        }
        return this.p[o((b() - 1) + this.o)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i;
        int o = o(this.q + this.o);
        int i2 = this.o;
        if (i2 < o) {
            length = o - 1;
            if (i2 <= length) {
                while (!x92.j(obj, this.p[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                i = this.o;
                return length - i;
            }
            return -1;
        }
        if (!isEmpty() && this.o >= o) {
            while (true) {
                o--;
                Object[] objArr = this.p;
                if (-1 >= o) {
                    length = objArr.length - 1;
                    int i3 = this.o;
                    if (i3 <= length) {
                        while (!x92.j(obj, this.p[length])) {
                            if (length != i3) {
                                length--;
                            }
                        }
                        i = this.o;
                    }
                } else if (x92.j(obj, objArr[o])) {
                    length = o + this.p.length;
                    i = this.o;
                    break;
                }
            }
            return length - i;
        }
        return -1;
    }

    public final int o(int i) {
        Object[] objArr = this.p;
        return i >= objArr.length ? i - objArr.length : i;
    }

    public final void p() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        d(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int o;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.p.length != 0) {
            int o2 = o(this.q + this.o);
            int i = this.o;
            if (i < o2) {
                o = i;
                while (true) {
                    objArr = this.p;
                    if (i >= o2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.p[o] = obj;
                        o++;
                    }
                    i++;
                }
                Arrays.fill(objArr, o, o2, (Object) null);
            } else {
                int length = this.p.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.p;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.p[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                o = o(i2);
                for (int i3 = 0; i3 < o2; i3++) {
                    Object[] objArr3 = this.p;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.p[o] = obj3;
                        o = h(o);
                    }
                }
                z = z2;
            }
            if (z) {
                p();
                this.q = j(o - this.o);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            kp.g("ArrayDeque is empty.");
            return null;
        }
        p();
        Object[] objArr = this.p;
        int i = this.o;
        Object obj = objArr[i];
        objArr[i] = null;
        this.o = h(i);
        this.q--;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            kp.g("ArrayDeque is empty.");
            return null;
        }
        p();
        int o = o((b() - 1) + this.o);
        Object[] objArr = this.p;
        Object obj = objArr[o];
        objArr[o] = null;
        this.q--;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        ux5.h(i, i2, this.q);
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == this.q) {
            clear();
            return;
        }
        if (i3 == 1) {
            d(i);
            return;
        }
        p();
        int i4 = this.q - i2;
        int i5 = this.o;
        int i6 = this.o;
        if (i < i4) {
            int o = o((i - 1) + i5);
            int o2 = o((i2 - 1) + i6);
            while (i > 0) {
                int i7 = o + 1;
                int min = Math.min(i, Math.min(i7, o2 + 1));
                Object[] objArr = this.p;
                int i8 = o2 - min;
                int i9 = o - min;
                aq.m0(i8 + 1, i9 + 1, i7, objArr, objArr);
                o = j(i9);
                o2 = j(i8);
                i -= min;
            }
            int o3 = o(this.o + i3);
            l(this.o, o3);
            this.o = o3;
        } else {
            int o4 = o(i5 + i2);
            int o5 = o(i6 + i);
            int i10 = this.q;
            while (true) {
                i10 -= i2;
                if (i10 <= 0) {
                    break;
                }
                Object[] objArr2 = this.p;
                i2 = Math.min(i10, Math.min(objArr2.length - o4, objArr2.length - o5));
                Object[] objArr3 = this.p;
                int i11 = o4 + i2;
                aq.m0(o5, o4, i11, objArr3, objArr3);
                o4 = o(i11);
                o5 = o(o5 + i2);
            }
            int o6 = o(this.q + this.o);
            l(j(o6 - i3), o6);
        }
        this.q -= i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int o;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.p.length != 0) {
            int o2 = o(this.q + this.o);
            int i = this.o;
            if (i < o2) {
                o = i;
                while (true) {
                    objArr = this.p;
                    if (i >= o2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        this.p[o] = obj;
                        o++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                Arrays.fill(objArr, o, o2, (Object) null);
            } else {
                int length = this.p.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.p;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        this.p[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                o = o(i2);
                for (int i3 = 0; i3 < o2; i3++) {
                    Object[] objArr3 = this.p;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        this.p[o] = obj3;
                        o = h(o);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                p();
                this.q = j(o - this.o);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int i2 = this.q;
        if (i < 0 || i >= i2) {
            kp.m(ru3.i(i, i2, "index: ", ", size: "));
            return null;
        }
        int o = o(this.o + i);
        Object[] objArr = this.p;
        Object obj2 = objArr[o];
        objArr[o] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.q;
        if (length < i) {
            Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), i);
            newInstance.getClass();
            objArr = (Object[]) newInstance;
        }
        int o = o(this.q + this.o);
        int i2 = this.o;
        if (i2 < o) {
            aq.p0(i2, o, 2, this.p, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.p;
            aq.m0(0, this.o, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.p;
            aq.m0(objArr3.length - this.o, 0, o, objArr3, objArr);
        }
        int i3 = this.q;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    public rp() {
        this.p = r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[b()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        p();
        f(collection.size() + this.q);
        e(o(this.q + this.o), collection);
        return true;
    }
}
