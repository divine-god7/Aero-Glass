package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ht5 extends cr5 implements RandomAccess, Serializable {
    public static final Object[] r;
    public static final ht5 s;
    public Object[] p;
    public int q;

    static {
        Object[] objArr = new Object[0];
        r = objArr;
        s = new ht5(objArr, 0, false);
    }

    public ht5(Object[] objArr, int i, boolean z) {
        super(z);
        this.p = objArr;
        this.q = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        b();
        if (i < 0 || i > (i2 = this.q)) {
            kp.m(xm0.d(this.q, i, (byte) 13, "Index:", ", Size:"));
            return;
        }
        int i3 = i + 1;
        Object[] objArr = this.p;
        int length = objArr.length;
        if (i2 < length) {
            System.arraycopy(objArr, i, objArr, i3, i2 - i);
        } else {
            Object[] objArr2 = new Object[((length * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.p, i, objArr2, i3, this.q - i);
            this.p = objArr2;
        }
        this.p[i] = obj;
        this.q++;
        ((AbstractList) this).modCount++;
    }

    public final void d(int i) {
        if (i < 0 || i >= this.q) {
            kp.m(xm0.d(this.q, i, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // defpackage.cr5, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            if (!(obj instanceof RandomAccess)) {
                return super.equals(obj);
            }
            List list = (List) obj;
            int i = this.q;
            if (i == list.size()) {
                if (!(obj instanceof ht5)) {
                    for (int i2 = 0; i2 < i; i2++) {
                        if (this.p[i2].equals(list.get(i2))) {
                        }
                    }
                    return true;
                }
                ht5 ht5Var = (ht5) obj;
                for (int i3 = 0; i3 < i; i3++) {
                    if (this.p[i3].equals(ht5Var.p[i3])) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        d(i);
        return this.p[i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = this.q;
        int i2 = 1;
        for (int i3 = 0; i3 < i; i3++) {
            i2 = (i2 * 31) + this.p[i3].hashCode();
        }
        return i2;
    }

    @Override // defpackage.os5
    public final /* bridge */ /* synthetic */ os5 m(int i) {
        if (i >= this.q) {
            return new ht5(i == 0 ? r : Arrays.copyOf(this.p, i), this.q, true);
        }
        kp.k();
        return null;
    }

    @Override // defpackage.cr5, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        b();
        d(i);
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
        d(i);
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
        int length = objArr.length;
        if (i == length) {
            objArr = Arrays.copyOf(objArr, ((length * 3) / 2) + 1);
            this.p = objArr;
        }
        int i2 = this.q;
        this.q = i2 + 1;
        objArr[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
