package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class es5 extends cr5 implements RandomAccess, js5, ft5 {
    public static final int[] r;
    public static final es5 s;
    public int[] p;
    public int q;

    static {
        int[] iArr = new int[0];
        r = iArr;
        s = new es5(iArr, 0, false);
    }

    public es5(int[] iArr, int i, boolean z) {
        super(z);
        this.p = iArr;
        this.q = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        int intValue = ((Integer) obj).intValue();
        b();
        if (i < 0 || i > (i2 = this.q)) {
            kp.m(xm0.d(this.q, i, (byte) 13, "Index:", ", Size:"));
            return;
        }
        int i3 = i + 1;
        int[] iArr = this.p;
        int length = iArr.length;
        if (i2 < length) {
            System.arraycopy(iArr, i, iArr, i3, i2 - i);
        } else {
            int[] iArr2 = new int[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.p, 0, iArr2, 0, i);
            System.arraycopy(this.p, i, iArr2, i3, this.q - i);
            this.p = iArr2;
        }
        this.p[i] = intValue;
        this.q++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.cr5, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        collection.getClass();
        if (!(collection instanceof es5)) {
            return super.addAll(collection);
        }
        es5 es5Var = (es5) collection;
        int i = es5Var.q;
        if (i == 0) {
            return false;
        }
        int i2 = this.q;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i + i2;
        int[] iArr = this.p;
        int length = iArr.length;
        if (i3 > length) {
            if (i2 == 0) {
                iArr = new int[i3];
                this.p = iArr;
            } else {
                iArr = Arrays.copyOf(iArr, Math.max(i3, Math.max(((length * 3) / 2) + 1, 10)));
                this.p = iArr;
            }
        }
        System.arraycopy(es5Var.p, 0, iArr, this.q, es5Var.q);
        this.q = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.os5
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final es5 m(int i) {
        if (i >= this.q) {
            return new es5(i == 0 ? r : Arrays.copyOf(this.p, i), this.q, true);
        }
        kp.k();
        return null;
    }

    public final int e(int i) {
        h(i);
        return this.p[i];
    }

    @Override // defpackage.cr5, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof es5)) {
            return super.equals(obj);
        }
        es5 es5Var = (es5) obj;
        if (this.q == es5Var.q) {
            int[] iArr = es5Var.p;
            for (int i = 0; i < this.q; i++) {
                if (this.p[i] == iArr[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public final void f(int i) {
        b();
        int i2 = this.q;
        int[] iArr = this.p;
        int length = iArr.length;
        if (i2 == length) {
            iArr = new int[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.p, 0, iArr, 0, this.q);
            this.p = iArr;
        }
        int i3 = this.q;
        this.q = i3 + 1;
        iArr[i3] = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        h(i);
        return Integer.valueOf(this.p[i]);
    }

    public final void h(int i) {
        if (i < 0 || i >= this.q) {
            kp.m(xm0.d(this.q, i, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.q; i2++) {
            i = (i * 31) + this.p[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i = this.q;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.p[i2] == intValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.cr5, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        b();
        h(i);
        int[] iArr = this.p;
        int i2 = iArr[i];
        if (i < this.q - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (r2 - i) - 1);
        }
        this.q--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        b();
        if (i2 < i) {
            kp.m("toIndex < fromIndex");
            return;
        }
        int[] iArr = this.p;
        System.arraycopy(iArr, i2, iArr, i, this.q - i2);
        this.q -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        int intValue = ((Integer) obj).intValue();
        b();
        h(i);
        int[] iArr = this.p;
        int i2 = iArr[i];
        iArr[i] = intValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.q;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        f(((Integer) obj).intValue());
        return true;
    }
}
