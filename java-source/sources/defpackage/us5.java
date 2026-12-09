package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class us5 extends cr5 implements RandomAccess, ns5, ft5 {
    public static final long[] r;
    public static final us5 s;
    public long[] p;
    public int q;

    static {
        long[] jArr = new long[0];
        r = jArr;
        s = new us5(jArr, 0, false);
    }

    public us5(long[] jArr, int i, boolean z) {
        super(z);
        this.p = jArr;
        this.q = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        long longValue = ((Long) obj).longValue();
        b();
        if (i < 0 || i > (i2 = this.q)) {
            kp.m(xm0.d(this.q, i, (byte) 13, "Index:", ", Size:"));
            return;
        }
        int i3 = i + 1;
        long[] jArr = this.p;
        int length = jArr.length;
        if (i2 < length) {
            System.arraycopy(jArr, i, jArr, i3, i2 - i);
        } else {
            long[] jArr2 = new long[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.p, 0, jArr2, 0, i);
            System.arraycopy(this.p, i, jArr2, i3, this.q - i);
            this.p = jArr2;
        }
        this.p[i] = longValue;
        this.q++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.cr5, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        collection.getClass();
        if (!(collection instanceof us5)) {
            return super.addAll(collection);
        }
        us5 us5Var = (us5) collection;
        int i = us5Var.q;
        if (i == 0) {
            return false;
        }
        int i2 = this.q;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i + i2;
        long[] jArr = this.p;
        int length = jArr.length;
        if (i3 > length) {
            if (i2 == 0) {
                jArr = new long[i3];
                this.p = jArr;
            } else {
                jArr = Arrays.copyOf(jArr, Math.max(i3, Math.max(((length * 3) / 2) + 1, 10)));
                this.p = jArr;
            }
        }
        System.arraycopy(us5Var.p, 0, jArr, this.q, us5Var.q);
        this.q = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final long d(int i) {
        h(i);
        return this.p[i];
    }

    @Override // defpackage.os5
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final us5 m(int i) {
        if (i >= this.q) {
            return new us5(i == 0 ? r : Arrays.copyOf(this.p, i), this.q, true);
        }
        kp.k();
        return null;
    }

    @Override // defpackage.cr5, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof us5)) {
            return super.equals(obj);
        }
        us5 us5Var = (us5) obj;
        if (this.q == us5Var.q) {
            long[] jArr = us5Var.p;
            for (int i = 0; i < this.q; i++) {
                if (this.p[i] == jArr[i]) {
                }
            }
            return true;
        }
        return false;
    }

    public final void f(long j) {
        b();
        int i = this.q;
        long[] jArr = this.p;
        int length = jArr.length;
        if (i == length) {
            jArr = new long[Math.max(((length * 3) / 2) + 1, 10)];
            System.arraycopy(this.p, 0, jArr, 0, this.q);
            this.p = jArr;
        }
        int i2 = this.q;
        this.q = i2 + 1;
        jArr[i2] = j;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        h(i);
        return Long.valueOf(this.p[i]);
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
            long j = this.p[i2];
            byte[] bArr = ms5.a;
            i = (i * 31) + ((int) (j ^ (j >>> 32)));
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int i = this.q;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.p[i2] == longValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.cr5, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        b();
        h(i);
        long[] jArr = this.p;
        long j = jArr[i];
        if (i < this.q - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (r3 - i) - 1);
        }
        this.q--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        b();
        if (i2 < i) {
            kp.m("toIndex < fromIndex");
            return;
        }
        long[] jArr = this.p;
        System.arraycopy(jArr, i2, jArr, i, this.q - i2);
        this.q -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        long longValue = ((Long) obj).longValue();
        b();
        h(i);
        long[] jArr = this.p;
        long j = jArr[i];
        jArr[i] = longValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.q;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        f(((Long) obj).longValue());
        return true;
    }
}
