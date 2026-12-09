package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class zp implements Collection, Set, vc2, yc2 {
    public int[] o = w70.a;
    public Object[] p = w70.c;
    public int q;

    public zp(int i) {
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i;
        int L;
        int i2 = this.q;
        if (obj == null) {
            L = w70.L(this, null, 0);
            i = 0;
        } else {
            int hashCode = obj.hashCode();
            i = hashCode;
            L = w70.L(this, obj, hashCode);
        }
        if (L >= 0) {
            return false;
        }
        int i3 = ~L;
        int[] iArr = this.o;
        if (i2 >= iArr.length) {
            int i4 = 8;
            if (i2 >= 8) {
                i4 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.p;
            int[] iArr2 = new int[i4];
            this.o = iArr2;
            this.p = new Object[i4];
            if (i2 != this.q) {
                kp.d();
                return false;
            }
            if (iArr2.length != 0) {
                aq.q0(iArr, iArr2, 0, iArr.length, 6);
                aq.p0(0, objArr.length, 6, objArr, this.p);
            }
        }
        if (i3 < i2) {
            int[] iArr3 = this.o;
            int i5 = i3 + 1;
            aq.n0(iArr3, iArr3, i5, i3, i2);
            Object[] objArr2 = this.p;
            aq.m0(i5, i3, i2, objArr2, objArr2);
        }
        int i6 = this.q;
        if (i2 == i6) {
            int[] iArr4 = this.o;
            if (i3 < iArr4.length) {
                iArr4[i3] = i;
                this.p[i3] = obj;
                this.q = i6 + 1;
                return true;
            }
        }
        kp.d();
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        collection.getClass();
        int size = collection.size() + this.q;
        int i = this.q;
        int[] iArr = this.o;
        boolean z = false;
        if (iArr.length < size) {
            Object[] objArr = this.p;
            int[] iArr2 = new int[size];
            this.o = iArr2;
            this.p = new Object[size];
            if (i > 0) {
                aq.q0(iArr, iArr2, 0, i, 6);
                aq.p0(0, this.q, 6, objArr, this.p);
            }
        }
        if (this.q != i) {
            kp.d();
            return false;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            z |= add(it.next());
        }
        return z;
    }

    public final Object b(int i) {
        int i2 = this.q;
        Object[] objArr = this.p;
        Object obj = objArr[i];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i3 = i2 - 1;
        int[] iArr = this.o;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i3) {
                int i4 = i + 1;
                aq.n0(iArr, iArr, i, i4, i2);
                Object[] objArr2 = this.p;
                aq.m0(i, i4, i2, objArr2, objArr2);
            }
            this.p[i3] = null;
        } else {
            int i5 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            int[] iArr2 = new int[i5];
            this.o = iArr2;
            this.p = new Object[i5];
            if (i > 0) {
                aq.q0(iArr, iArr2, 0, i, 6);
                aq.p0(0, i, 6, objArr, this.p);
            }
            if (i < i3) {
                int i6 = i + 1;
                aq.n0(iArr, this.o, i, i6, i2);
                aq.m0(i, i6, i2, objArr, this.p);
            }
        }
        if (i2 == this.q) {
            this.q = i3;
            return obj;
        }
        kp.d();
        return null;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i = this.q;
        if (i != 0) {
            this.o = w70.a;
            this.p = w70.c;
            i = 0;
            this.q = 0;
        }
        if (i == 0) {
            return;
        }
        kp.d();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? w70.L(this, null, 0) : w70.L(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.q != ((Set) obj).size()) {
            return false;
        }
        try {
            int i = this.q;
            for (int i2 = 0; i2 < i; i2++) {
                if (!((Set) obj).contains(this.p[i2])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.o;
        int i = this.q;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.q <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new tp(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int L = obj == null ? w70.L(this, null, 0) : w70.L(this, obj, obj.hashCode());
        if (L < 0) {
            return false;
        }
        b(L);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= remove(it.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        boolean z = false;
        for (int i = this.q - 1; -1 < i; i--) {
            if (!v70.p0(collection, this.p[i])) {
                b(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.q;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        Object[] b = vn6.b(this.q, objArr);
        aq.m0(0, 0, this.q, this.p, b);
        return b;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.q * 14);
        sb.append('{');
        int i = this.q;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = this.p[i2];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return aq.r0(this.p, 0, this.q);
    }
}
