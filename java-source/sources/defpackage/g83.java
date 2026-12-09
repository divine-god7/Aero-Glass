package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class g83 implements List, vc2 {
    public final /* synthetic */ byte o;
    public final List p;
    public final int q;
    public int r;

    public /* synthetic */ g83(List list, int i, int i2, byte b) {
        this.o = b;
        this.p = list;
        this.q = i;
        this.r = i2;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        byte b = this.o;
        int i2 = this.q;
        List list = this.p;
        switch (b) {
            case u42.s /* 0 */:
                list.add(i + i2, obj);
                this.r++;
                break;
            default:
                list.add(i + i2, obj);
                this.r++;
                break;
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        byte b = this.o;
        int i2 = this.q;
        List list = this.p;
        switch (b) {
            case u42.s /* 0 */:
                collection.getClass();
                list.addAll(i + i2, collection);
                this.r = collection.size() + this.r;
                if (collection.size() > 0) {
                    break;
                }
                break;
            default:
                list.addAll(i + i2, collection);
                int size = collection.size();
                this.r += size;
                if (size > 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        byte b = this.o;
        List list = this.p;
        int i = this.q;
        switch (b) {
            case u42.s /* 0 */:
                int i2 = this.r - 1;
                if (i <= i2) {
                    while (true) {
                        list.remove(i2);
                        if (i2 != i) {
                            i2--;
                        }
                    }
                }
                this.r = i;
                break;
            default:
                int i3 = this.r - 1;
                if (i <= i3) {
                    while (true) {
                        list.remove(i3);
                        if (i3 != i) {
                            i3--;
                        }
                    }
                }
                this.r = i;
                break;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.o;
        List list = this.p;
        int i = this.q;
        switch (b) {
            case u42.s /* 0 */:
                int i2 = this.r;
                while (i < i2) {
                    if (x92.j(list.get(i), obj)) {
                        break;
                    } else {
                        i++;
                    }
                }
                break;
            default:
                int i3 = this.r;
                while (i < i3) {
                    if (x92.j(list.get(i), obj)) {
                        break;
                    } else {
                        i++;
                    }
                }
                break;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.o) {
            case u42.s /* 0 */:
                collection.getClass();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!contains(it.next())) {
                        break;
                    }
                }
                break;
            default:
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!contains(it2.next())) {
                        break;
                    }
                }
                break;
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        byte b = this.o;
        int i2 = this.q;
        List list = this.p;
        switch (b) {
            case u42.s /* 0 */:
                hc3.a(i, this);
                break;
            default:
                a93.a(i, this);
                break;
        }
        return list.get(i + i2);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        byte b = this.o;
        List list = this.p;
        int i = this.q;
        switch (b) {
            case u42.s /* 0 */:
                int i2 = this.r;
                for (int i3 = i; i3 < i2; i3++) {
                    if (x92.j(list.get(i3), obj)) {
                        return i3 - i;
                    }
                }
                return -1;
            default:
                int i4 = this.r;
                for (int i5 = i; i5 < i4; i5++) {
                    if (x92.j(list.get(i5), obj)) {
                        return i5 - i;
                    }
                }
                return -1;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        switch (this.o) {
            case u42.s /* 0 */:
                if (this.r == this.q) {
                }
                break;
            default:
                if (this.r == this.q) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.o) {
            case u42.s /* 0 */:
                return new e83(this, 0, (byte) 0);
            default:
                return new e83(this, 0, (byte) 1);
        }
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        byte b = this.o;
        List list = this.p;
        int i = this.q;
        switch (b) {
            case u42.s /* 0 */:
                int i2 = this.r - 1;
                if (i <= i2) {
                    while (!x92.j(list.get(i2), obj)) {
                        if (i2 == i) {
                            break;
                        } else {
                            i2--;
                        }
                    }
                    break;
                }
                break;
            default:
                int i3 = this.r - 1;
                if (i <= i3) {
                    while (!x92.j(list.get(i3), obj)) {
                        if (i3 == i) {
                            break;
                        } else {
                            i3--;
                        }
                    }
                    break;
                }
                break;
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        switch (this.o) {
            case u42.s /* 0 */:
                return new e83(this, 0, (byte) 0);
            default:
                return new e83(this, 0, (byte) 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        byte b = this.o;
        int i = this.q;
        List list = this.p;
        switch (b) {
            case u42.s /* 0 */:
                int i2 = this.r;
                while (i < i2) {
                    if (x92.j(list.get(i), obj)) {
                        list.remove(i);
                        this.r--;
                        break;
                    } else {
                        i++;
                    }
                }
                break;
            default:
                int i3 = this.r;
                while (i < i3) {
                    if (x92.j(list.get(i), obj)) {
                        list.remove(i);
                        this.r--;
                        break;
                    } else {
                        i++;
                    }
                }
                break;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.o) {
            case u42.s /* 0 */:
                collection.getClass();
                int i = this.r;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    remove(it.next());
                }
                if (i != this.r) {
                    break;
                }
                break;
            default:
                int i2 = this.r;
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    remove(it2.next());
                }
                if (i2 != this.r) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        byte b = this.o;
        int i = this.q;
        List list = this.p;
        switch (b) {
            case u42.s /* 0 */:
                collection.getClass();
                int i2 = this.r;
                int i3 = i2 - 1;
                if (i <= i3) {
                    while (true) {
                        if (!collection.contains(list.get(i3))) {
                            list.remove(i3);
                            this.r--;
                        }
                        if (i3 != i) {
                            i3--;
                        }
                    }
                }
                if (i2 != this.r) {
                    break;
                }
                break;
            default:
                int i4 = this.r;
                int i5 = i4 - 1;
                if (i <= i5) {
                    while (true) {
                        if (!collection.contains(list.get(i5))) {
                            list.remove(i5);
                            this.r--;
                        }
                        if (i5 != i) {
                            i5--;
                        }
                    }
                }
                if (i4 != this.r) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        byte b = this.o;
        int i2 = this.q;
        List list = this.p;
        switch (b) {
            case u42.s /* 0 */:
                hc3.a(i, this);
                break;
            default:
                a93.a(i, this);
                break;
        }
        return list.set(i + i2, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        int i;
        int i2;
        switch (this.o) {
            case u42.s /* 0 */:
                i = this.r;
                i2 = this.q;
                break;
            default:
                i = this.r;
                i2 = this.q;
                break;
        }
        return i - i2;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        switch (this.o) {
            case u42.s /* 0 */:
                hc3.b(this, i, i2);
                return new g83(this, i, i2, (byte) 0);
            default:
                a93.b(this, i, i2);
                return new g83(this, i, i2, (byte) 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.o) {
            case u42.s /* 0 */:
                objArr.getClass();
                break;
        }
        return or4.i0(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        switch (this.o) {
        }
        return or4.h0(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        switch (this.o) {
            case u42.s /* 0 */:
                return new e83(this, i, (byte) 0);
            default:
                return new e83(this, i, (byte) 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        byte b = this.o;
        List list = this.p;
        switch (b) {
            case u42.s /* 0 */:
                int i = this.r;
                this.r = i + 1;
                list.add(i, obj);
                break;
            default:
                int i2 = this.r;
                this.r = i2 + 1;
                list.add(i2, obj);
                break;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        byte b = this.o;
        List list = this.p;
        switch (b) {
            case u42.s /* 0 */:
                collection.getClass();
                list.addAll(this.r, collection);
                this.r = collection.size() + this.r;
                if (collection.size() > 0) {
                    break;
                }
                break;
            default:
                list.addAll(this.r, collection);
                int size = collection.size();
                this.r += size;
                if (size > 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.List
    public final Object remove(int i) {
        byte b = this.o;
        int i2 = this.q;
        List list = this.p;
        switch (b) {
            case u42.s /* 0 */:
                hc3.a(i, this);
                this.r--;
                return list.remove(i + i2);
            default:
                a93.a(i, this);
                this.r--;
                return list.remove(i + i2);
        }
    }
}
