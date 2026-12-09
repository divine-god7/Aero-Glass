package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bp4 implements List, vc2 {
    public final sj4 o;
    public final int p;
    public int q;
    public int r;

    public bp4(sj4 sj4Var, int i, int i2) {
        this.o = sj4Var;
        this.p = i;
        this.q = n63.A(sj4Var);
        this.r = i2 - i;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        b();
        int i = this.p + this.r;
        sj4 sj4Var = this.o;
        sj4Var.add(i, obj);
        this.r++;
        this.q = n63.A(sj4Var);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        b();
        int i2 = i + this.p;
        sj4 sj4Var = this.o;
        boolean addAll = sj4Var.addAll(i2, collection);
        if (addAll) {
            this.r = collection.size() + this.r;
            this.q = n63.A(sj4Var);
        }
        return addAll;
    }

    public final void b() {
        if (n63.A(this.o) == this.q) {
            return;
        }
        kp.d();
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        if (this.r > 0) {
            b();
            int i = this.r;
            int i2 = this.p;
            sj4 sj4Var = this.o;
            sj4Var.f(i2, i + i2);
            this.r = 0;
            this.q = n63.A(sj4Var);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        b();
        n63.S(i, this.r);
        return this.o.get(this.p + i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int nextInt;
        b();
        int i = this.r;
        int i2 = this.p;
        Iterator it = b33.g0(i2, i + i2).iterator();
        do {
            v82 v82Var = (v82) it;
            if (!v82Var.q) {
                return -1;
            }
            nextInt = v82Var.nextInt();
        } while (!x92.j(obj, this.o.get(nextInt)));
        return nextInt - i2;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.r == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        b();
        int i = this.r;
        int i2 = this.p;
        for (int i3 = (i + i2) - 1; i3 >= i2; i3--) {
            if (x92.j(obj, this.o.get(i3))) {
                return i3 - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        b();
        cz3 cz3Var = new cz3();
        cz3Var.o = i - 1;
        return new w24(cz3Var, this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        b();
        int i2 = this.p + i;
        sj4 sj4Var = this.o;
        Object remove = sj4Var.remove(i2);
        this.r--;
        this.q = n63.A(sj4Var);
        return remove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i;
        v0 v0Var;
        xi4 h;
        boolean j;
        b();
        sj4 sj4Var = this.o;
        int i2 = this.p;
        int i3 = this.r + i2;
        int size = sj4Var.size();
        do {
            synchronized (n63.f) {
                mn4 mn4Var = sj4Var.o;
                mn4Var.getClass();
                mn4 mn4Var2 = (mn4) ej4.f(mn4Var);
                i = mn4Var2.d;
                v0Var = mn4Var2.c;
            }
            v0Var.getClass();
            dq3 h2 = v0Var.h();
            h2.subList(i2, i3).retainAll(collection);
            v0 e = h2.e();
            if (x92.j(e, v0Var)) {
                break;
            }
            mn4 mn4Var3 = sj4Var.o;
            mn4Var3.getClass();
            synchronized (ej4.c) {
                h = ej4.h();
                j = n63.j((mn4) ej4.w(mn4Var3, sj4Var, h), i, e, true);
            }
            ej4.l(h, sj4Var);
        } while (!j);
        int size2 = size - sj4Var.size();
        if (size2 > 0) {
            this.q = n63.A(this.o);
            this.r -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        n63.S(i, this.r);
        b();
        int i2 = i + this.p;
        sj4 sj4Var = this.o;
        Object obj2 = sj4Var.set(i2, obj);
        this.q = n63.A(sj4Var);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.r;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (i < 0 || i > i2 || i2 > this.r) {
            cu3.a("fromIndex or toIndex are out of bounds");
        }
        b();
        int i3 = this.p;
        return new bp4(this.o, i + i3, i2 + i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return or4.h0(this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return or4.i0(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        b();
        int i2 = this.p + i;
        sj4 sj4Var = this.o;
        sj4Var.add(i2, obj);
        this.r++;
        this.q = n63.A(sj4Var);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.r, collection);
    }
}
