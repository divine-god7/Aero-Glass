package defpackage;

import java.util.ListIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class yw5 extends ro5 implements ListIterator {
    public final int p;
    public int q;
    public final gx5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yw5(gx5 gx5Var, int i) {
        super((byte) 2);
        int size = gx5Var.size();
        if (i < 0 || i > size) {
            kp.m(wn4.o(i, size, "index"));
            throw null;
        }
        this.p = size;
        this.q = i;
        this.r = gx5Var;
    }

    public final Object a(int i) {
        return this.r.get(i);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.q < this.p;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.q > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            kp.u();
            return null;
        }
        int i = this.q;
        this.q = i + 1;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.q;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            kp.u();
            return null;
        }
        int i = this.q - 1;
        this.q = i;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.q - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
