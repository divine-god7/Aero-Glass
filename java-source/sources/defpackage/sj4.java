package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class sj4 implements Parcelable, qn4, List, RandomAccess, vc2 {
    public static final Parcelable.Creator<sj4> CREATOR = new rj4();
    public mn4 o;

    public sj4(v0 v0Var) {
        xi4 h = ej4.h();
        mn4 mn4Var = new mn4(h.g(), v0Var);
        if (!(h instanceof ws1)) {
            mn4Var.b = new mn4(1L, v0Var);
        }
        this.o = mn4Var;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i;
        v0 v0Var;
        xi4 h;
        boolean j;
        do {
            synchronized (n63.f) {
                mn4 mn4Var = this.o;
                mn4Var.getClass();
                mn4 mn4Var2 = (mn4) ej4.f(mn4Var);
                i = mn4Var2.d;
                v0Var = mn4Var2.c;
            }
            v0Var.getClass();
            v0 e = v0Var.e(obj);
            if (e.equals(v0Var)) {
                return false;
            }
            mn4 mn4Var3 = this.o;
            mn4Var3.getClass();
            synchronized (ej4.c) {
                h = ej4.h();
                j = n63.j((mn4) ej4.w(mn4Var3, this, h), i, e, true);
            }
            ej4.l(h, this);
        } while (!j);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i;
        v0 v0Var;
        xi4 h;
        boolean j;
        do {
            synchronized (n63.f) {
                mn4 mn4Var = this.o;
                mn4Var.getClass();
                mn4 mn4Var2 = (mn4) ej4.f(mn4Var);
                i = mn4Var2.d;
                v0Var = mn4Var2.c;
            }
            v0Var.getClass();
            v0 f = v0Var.f(collection);
            if (x92.j(f, v0Var)) {
                return false;
            }
            mn4 mn4Var3 = this.o;
            mn4Var3.getClass();
            synchronized (ej4.c) {
                h = ej4.h();
                j = n63.j((mn4) ej4.w(mn4Var3, this, h), i, f, true);
            }
            ej4.l(h, this);
        } while (!j);
        return true;
    }

    @Override // defpackage.qn4
    public final sn4 b() {
        return this.o;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        xi4 h;
        mn4 mn4Var = this.o;
        mn4Var.getClass();
        synchronized (ej4.c) {
            h = ej4.h();
            mn4 mn4Var2 = (mn4) ej4.w(mn4Var, this, h);
            synchronized (n63.f) {
                mn4Var2.c = hi4.p;
                mn4Var2.d++;
                mn4Var2.e++;
            }
        }
        ej4.l(h, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return n63.y(this).c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return n63.y(this).c.containsAll(collection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.qn4
    public final void e(sn4 sn4Var) {
        sn4Var.b = this.o;
        this.o = (mn4) sn4Var;
    }

    public final void f(int i, int i2) {
        int i3;
        v0 v0Var;
        xi4 h;
        boolean j;
        do {
            synchronized (n63.f) {
                mn4 mn4Var = this.o;
                mn4Var.getClass();
                mn4 mn4Var2 = (mn4) ej4.f(mn4Var);
                i3 = mn4Var2.d;
                v0Var = mn4Var2.c;
            }
            v0Var.getClass();
            dq3 h2 = v0Var.h();
            h2.subList(i, i2).clear();
            v0 e = h2.e();
            if (x92.j(e, v0Var)) {
                return;
            }
            mn4 mn4Var3 = this.o;
            mn4Var3.getClass();
            synchronized (ej4.c) {
                h = ej4.h();
                j = n63.j((mn4) ej4.w(mn4Var3, this, h), i3, e, true);
            }
            ej4.l(h, this);
        } while (!j);
    }

    @Override // java.util.List
    public final Object get(int i) {
        return n63.y(this).c.get(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return n63.y(this).c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return n63.y(this).c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return n63.y(this).c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new rv1(this, 0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        v0 v0Var;
        xi4 h;
        boolean j;
        do {
            synchronized (n63.f) {
                mn4 mn4Var = this.o;
                mn4Var.getClass();
                mn4 mn4Var2 = (mn4) ej4.f(mn4Var);
                i = mn4Var2.d;
                v0Var = mn4Var2.c;
            }
            v0Var.getClass();
            int indexOf = v0Var.indexOf(obj);
            v0 j2 = indexOf != -1 ? v0Var.j(indexOf) : v0Var;
            if (j2.equals(v0Var)) {
                return false;
            }
            mn4 mn4Var3 = this.o;
            mn4Var3.getClass();
            synchronized (ej4.c) {
                h = ej4.h();
                j = n63.j((mn4) ej4.w(mn4Var3, this, h), i, j2, true);
            }
            ej4.l(h, this);
        } while (!j);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i;
        v0 v0Var;
        xi4 h;
        boolean j;
        do {
            synchronized (n63.f) {
                mn4 mn4Var = this.o;
                mn4Var.getClass();
                mn4 mn4Var2 = (mn4) ej4.f(mn4Var);
                i = mn4Var2.d;
                v0Var = mn4Var2.c;
            }
            v0Var.getClass();
            v0 i2 = v0Var.i(new t0(collection, (byte) 0));
            if (x92.j(i2, v0Var)) {
                return false;
            }
            mn4 mn4Var3 = this.o;
            mn4Var3.getClass();
            synchronized (ej4.c) {
                h = ej4.h();
                j = n63.j((mn4) ej4.w(mn4Var3, this, h), i, i2, true);
            }
            ej4.l(h, this);
        } while (!j);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return n63.L(this, new t0(collection, (byte) 3));
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        int i2;
        v0 v0Var;
        xi4 h;
        boolean j;
        Object obj2 = get(i);
        do {
            synchronized (n63.f) {
                mn4 mn4Var = this.o;
                mn4Var.getClass();
                mn4 mn4Var2 = (mn4) ej4.f(mn4Var);
                i2 = mn4Var2.d;
                v0Var = mn4Var2.c;
            }
            v0Var.getClass();
            v0 l = v0Var.l(i, obj);
            if (l.equals(v0Var)) {
                break;
            }
            mn4 mn4Var3 = this.o;
            mn4Var3.getClass();
            synchronized (ej4.c) {
                h = ej4.h();
                j = n63.j((mn4) ej4.w(mn4Var3, this, h), i2, l, false);
            }
            ej4.l(h, this);
        } while (!j);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return n63.y(this).c.b();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (!(i >= 0 && i <= i2 && i2 <= size())) {
            cu3.a("fromIndex or toIndex are out of bounds");
        }
        return new bp4(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return or4.h0(this);
    }

    public final String toString() {
        mn4 mn4Var = this.o;
        mn4Var.getClass();
        return "SnapshotStateList(value=" + ((mn4) ej4.f(mn4Var)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        v0 v0Var = n63.y(this).c;
        int b = v0Var.b();
        parcel.writeInt(b);
        for (int i2 = 0; i2 < b; i2++) {
            parcel.writeValue(v0Var.get(i2));
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return or4.i0(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new rv1(this, i);
    }

    public sj4() {
        this(hi4.p);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        v0 v0Var;
        xi4 h;
        boolean j;
        do {
            synchronized (n63.f) {
                mn4 mn4Var = this.o;
                mn4Var.getClass();
                mn4 mn4Var2 = (mn4) ej4.f(mn4Var);
                i2 = mn4Var2.d;
                v0Var = mn4Var2.c;
            }
            v0Var.getClass();
            v0 d = v0Var.d(i, obj);
            if (d.equals(v0Var)) {
                return;
            }
            mn4 mn4Var3 = this.o;
            mn4Var3.getClass();
            synchronized (ej4.c) {
                h = ej4.h();
                j = n63.j((mn4) ej4.w(mn4Var3, this, h), i2, d, true);
            }
            ej4.l(h, this);
        } while (!j);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return n63.L(this, new dz(i, (Object) collection, (byte) 5));
    }

    @Override // java.util.List
    public final Object remove(int i) {
        int i2;
        v0 v0Var;
        xi4 h;
        boolean j;
        Object obj = get(i);
        do {
            synchronized (n63.f) {
                mn4 mn4Var = this.o;
                mn4Var.getClass();
                mn4 mn4Var2 = (mn4) ej4.f(mn4Var);
                i2 = mn4Var2.d;
                v0Var = mn4Var2.c;
            }
            v0Var.getClass();
            v0 j2 = v0Var.j(i);
            if (j2.equals(v0Var)) {
                break;
            }
            mn4 mn4Var3 = this.o;
            mn4Var3.getClass();
            synchronized (ej4.c) {
                h = ej4.h();
                j = n63.j((mn4) ej4.w(mn4Var3, this, h), i2, j2, true);
            }
            ej4.l(h, this);
        } while (!j);
        return obj;
    }
}
