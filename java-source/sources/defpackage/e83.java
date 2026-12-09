package defpackage;

import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class e83 implements ListIterator, uc2 {
    public final /* synthetic */ byte o;
    public final List p;
    public int q;

    public e83(List list, int i, byte b) {
        this.o = b;
        switch (b) {
            case 1:
                this.p = list;
                this.q = i;
                break;
            default:
                this.p = list;
                this.q = i - 1;
                break;
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        byte b = this.o;
        List list = this.p;
        switch (b) {
            case u42.s /* 0 */:
                int i = this.q + 1;
                this.q = i;
                list.add(i, obj);
                break;
            default:
                list.add(this.q, obj);
                this.q++;
                break;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        byte b = this.o;
        List list = this.p;
        switch (b) {
            case u42.s /* 0 */:
                if (this.q < list.size() - 1) {
                    break;
                }
                break;
            default:
                if (this.q < list.size()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.o) {
            case u42.s /* 0 */:
                if (this.q >= 0) {
                }
                break;
            default:
                if (this.q > 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.o;
        List list = this.p;
        switch (b) {
            case u42.s /* 0 */:
                int i = this.q + 1;
                this.q = i;
                return list.get(i);
            default:
                int i2 = this.q;
                this.q = i2 + 1;
                return list.get(i2);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.o) {
            case u42.s /* 0 */:
                return this.q + 1;
            default:
                return this.q;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.o;
        List list = this.p;
        switch (b) {
            case u42.s /* 0 */:
                int i = this.q;
                this.q = i - 1;
                return list.get(i);
            default:
                int i2 = this.q - 1;
                this.q = i2;
                return list.get(i2);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.o) {
            case u42.s /* 0 */:
                return this.q;
            default:
                return this.q - 1;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        byte b = this.o;
        List list = this.p;
        switch (b) {
            case u42.s /* 0 */:
                list.remove(this.q);
                this.q--;
                break;
            default:
                int i = this.q - 1;
                this.q = i;
                list.remove(i);
                break;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        byte b = this.o;
        List list = this.p;
        switch (b) {
            case u42.s /* 0 */:
                list.set(this.q, obj);
                break;
            default:
                list.set(this.q, obj);
                break;
        }
    }
}
