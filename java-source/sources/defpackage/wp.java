package defpackage;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wp implements Collection {
    public final /* synthetic */ xp o;

    public wp(xp xpVar) {
        this.o = xpVar;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.o.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.o.a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.o.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new tp(this.o, (byte) 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        xp xpVar = this.o;
        int a = xpVar.a(obj);
        if (a < 0) {
            return false;
        }
        xpVar.f(a);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        xp xpVar = this.o;
        int i = xpVar.q;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (collection.contains(xpVar.h(i2))) {
                xpVar.f(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        xp xpVar = this.o;
        int i = xpVar.q;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (!collection.contains(xpVar.h(i2))) {
                xpVar.f(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.o.q;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        xp xpVar = this.o;
        int i = xpVar.q;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = xpVar.h(i2);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        xp xpVar = this.o;
        int i = xpVar.q;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = xpVar.h(i2);
        }
        return objArr;
    }
}
