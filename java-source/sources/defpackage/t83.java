package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class t83 implements yc2, Set, uc2 {
    public final r83 o;
    public final r83 p;

    public t83(r83 r83Var) {
        this.o = r83Var;
        this.p = r83Var;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.p.a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        collection.getClass();
        r83 r83Var = this.p;
        int i = r83Var.d;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            r83Var.k(it.next());
        }
        return i != r83Var.d;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.p.b();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.o.c(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.o.c(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t83.class != obj.getClass()) {
            return false;
        }
        return this.o.equals(((t83) obj).o);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        return this.o.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.o.g();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new k83(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.p.l(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        r83 r83Var = this.p;
        int i = r83Var.d;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            r83Var.i(it.next());
        }
        return i != r83Var.d;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        r83 r83Var = this.p;
        Object[] objArr = r83Var.b;
        int i = r83Var.d;
        long[] jArr = r83Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            if (!v70.p0(collection, objArr[i5])) {
                                r83Var.m(i5);
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                }
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        }
        return i != r83Var.d;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.o.d;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        return or4.i0(this, objArr);
    }

    public final String toString() {
        return this.o.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return or4.h0(this);
    }
}
