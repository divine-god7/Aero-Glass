package defpackage;

import java.util.ListIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ht2 implements ListIterator {
    public boolean o;
    public final /* synthetic */ ListIterator p;
    public final /* synthetic */ it2 q;

    public ht2(it2 it2Var, ListIterator listIterator) {
        this.p = listIterator;
        this.q = it2Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        ListIterator listIterator = this.p;
        listIterator.add(obj);
        listIterator.previous();
        this.o = false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.p.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.p.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        ListIterator listIterator = this.p;
        if (listIterator.hasPrevious()) {
            this.o = true;
            return listIterator.previous();
        }
        kp.u();
        return null;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.q.b(this.p.nextIndex());
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        ListIterator listIterator = this.p;
        if (listIterator.hasNext()) {
            this.o = true;
            return listIterator.next();
        }
        kp.u();
        return null;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return nextIndex() - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        uy5.h("no calls to next() since the last call to remove()", this.o);
        this.p.remove();
        this.o = false;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        if (!this.o) {
            throw new IllegalStateException();
        }
        this.p.set(obj);
    }
}
