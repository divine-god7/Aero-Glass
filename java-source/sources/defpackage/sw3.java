package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sw3 extends x0 implements RandomAccess {
    public static final sw3 r = new sw3(new Object[0], 0, false);
    public Object[] p;
    public int q;

    public sw3(Object[] objArr, int i, boolean z) {
        this.o = z;
        this.p = objArr;
        this.q = i;
    }

    public static sw3 f() {
        return r;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        b();
        if (i < 0 || i > (i2 = this.q)) {
            throw new IndexOutOfBoundsException("Index:" + i + ", Size:" + this.q);
        }
        Object[] objArr = this.p;
        if (i2 < objArr.length) {
            System.arraycopy(objArr, i, objArr, i + 1, i2 - i);
        } else {
            Object[] objArr2 = new Object[((i2 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.p, i, objArr2, i + 1, this.q - i);
            this.p = objArr2;
        }
        this.p[i] = obj;
        this.q++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        h(i);
        return this.p[i];
    }

    public final void h(int i) {
        if (i < 0 || i >= this.q) {
            throw new IndexOutOfBoundsException("Index:" + i + ", Size:" + this.q);
        }
    }

    public final sw3 i(int i) {
        if (i >= this.q) {
            return new sw3(Arrays.copyOf(this.p, i), this.q, true);
        }
        kp.k();
        return null;
    }

    @Override // defpackage.x0, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        b();
        h(i);
        Object[] objArr = this.p;
        Object obj = objArr[i];
        if (i < this.q - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (r2 - i) - 1);
        }
        this.q--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        b();
        h(i);
        Object[] objArr = this.p;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.q;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b();
        int i = this.q;
        Object[] objArr = this.p;
        if (i == objArr.length) {
            objArr = Arrays.copyOf(objArr, ((i * 3) / 2) + 1);
            this.p = objArr;
        }
        int i2 = this.q;
        this.q = i2 + 1;
        objArr[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
