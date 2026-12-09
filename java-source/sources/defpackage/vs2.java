package defpackage;

import java.util.AbstractList;
import java.util.ListIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class vs2 implements ListIterator, uc2 {
    public final ws2 o;
    public int p;
    public int q = -1;
    public int r;

    public vs2(ws2 ws2Var, int i) {
        int i2;
        this.o = ws2Var;
        this.p = i;
        i2 = ((AbstractList) ws2Var).modCount;
        this.r = i2;
    }

    public final void a() {
        int i;
        i = ((AbstractList) this.o).modCount;
        if (i == this.r) {
            return;
        }
        kp.d();
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i;
        a();
        int i2 = this.p;
        this.p = i2 + 1;
        ws2 ws2Var = this.o;
        ws2Var.add(i2, obj);
        this.q = -1;
        i = ((AbstractList) ws2Var).modCount;
        this.r = i;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.p < this.o.p;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.p > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        int i = this.p;
        ws2 ws2Var = this.o;
        if (i >= ws2Var.p) {
            kp.u();
            return null;
        }
        this.p = i + 1;
        this.q = i;
        return ws2Var.o[i];
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.p;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        int i = this.p;
        if (i <= 0) {
            kp.u();
            return null;
        }
        int i2 = i - 1;
        this.p = i2;
        this.q = i2;
        return this.o.o[i2];
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.p - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i;
        a();
        int i2 = this.q;
        if (i2 == -1) {
            kp.w("Call next() or previous() before removing element from the iterator.");
            return;
        }
        ws2 ws2Var = this.o;
        ws2Var.d(i2);
        this.p = this.q;
        this.q = -1;
        i = ((AbstractList) ws2Var).modCount;
        this.r = i;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i = this.q;
        if (i != -1) {
            this.o.set(i, obj);
        } else {
            kp.w("Call next() or previous() before replacing element from the iterator.");
        }
    }
}
