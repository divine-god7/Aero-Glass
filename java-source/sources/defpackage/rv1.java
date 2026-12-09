package defpackage;

import java.util.AbstractList;
import java.util.ListIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rv1 implements ListIterator, uc2 {
    public final /* synthetic */ byte o;
    public int p;
    public int q;
    public int r;
    public final Object s;

    public rv1(sj4 sj4Var, int i) {
        this.o = (byte) 2;
        this.s = sj4Var;
        this.p = i - 1;
        this.q = -1;
        this.r = n63.A(sj4Var);
    }

    public void a() {
        int i;
        i = ((AbstractList) ((us2) this.s).s).modCount;
        if (i == this.r) {
            return;
        }
        kp.d();
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i;
        byte b = this.o;
        Object obj2 = this.s;
        switch (b) {
            case u42.s /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                a();
                us2 us2Var = (us2) obj2;
                int i2 = this.p;
                this.p = i2 + 1;
                us2Var.add(i2, obj);
                this.q = -1;
                i = ((AbstractList) us2Var).modCount;
                this.r = i;
                return;
            default:
                b();
                sj4 sj4Var = (sj4) obj2;
                sj4Var.add(this.p + 1, obj);
                this.q = -1;
                this.p++;
                this.r = n63.A(sj4Var);
                return;
        }
    }

    public void b() {
        if (n63.A((sj4) this.s) == this.r) {
            return;
        }
        kp.d();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        byte b = this.o;
        Object obj = this.s;
        switch (b) {
            case u42.s /* 0 */:
                if (this.p < this.r) {
                    break;
                }
                break;
            case 1:
                if (this.p < ((us2) obj).q) {
                    break;
                }
                break;
            default:
                if (this.p < ((sj4) obj).size() - 1) {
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
                if (this.p > this.q) {
                }
                break;
            case 1:
                if (this.p > 0) {
                }
                break;
            default:
                if (this.p >= 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.o;
        Object obj = this.s;
        switch (b) {
            case u42.s /* 0 */:
                h83 h83Var = ((tv1) obj).o;
                int i = this.p;
                this.p = i + 1;
                Object g = h83Var.g(i);
                g.getClass();
                return (f53) g;
            case 1:
                a();
                int i2 = this.p;
                us2 us2Var = (us2) obj;
                if (i2 >= us2Var.q) {
                    kp.u();
                    return null;
                }
                this.p = i2 + 1;
                this.q = i2;
                return us2Var.o[us2Var.p + i2];
            default:
                b();
                int i3 = this.p + 1;
                this.q = i3;
                sj4 sj4Var = (sj4) obj;
                n63.S(i3, sj4Var.size());
                Object obj2 = sj4Var.get(i3);
                this.p = i3;
                return obj2;
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.o) {
            case u42.s /* 0 */:
                return this.p - this.q;
            case 1:
                return this.p;
            default:
                return this.p + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.o;
        Object obj = this.s;
        switch (b) {
            case u42.s /* 0 */:
                h83 h83Var = ((tv1) obj).o;
                int i = this.p - 1;
                this.p = i;
                Object g = h83Var.g(i);
                g.getClass();
                return (f53) g;
            case 1:
                a();
                int i2 = this.p;
                if (i2 <= 0) {
                    kp.u();
                    return null;
                }
                int i3 = i2 - 1;
                this.p = i3;
                this.q = i3;
                us2 us2Var = (us2) obj;
                return us2Var.o[us2Var.p + i3];
            default:
                b();
                sj4 sj4Var = (sj4) obj;
                n63.S(this.p, sj4Var.size());
                int i4 = this.p;
                this.q = i4;
                this.p--;
                return sj4Var.get(i4);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.o) {
            case u42.s /* 0 */:
                return (this.p - this.q) - 1;
            case 1:
                return this.p - 1;
            default:
                return this.p;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i;
        byte b = this.o;
        Object obj = this.s;
        switch (b) {
            case u42.s /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                us2 us2Var = (us2) obj;
                a();
                int i2 = this.q;
                if (i2 == -1) {
                    kp.w("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                us2Var.d(i2);
                this.p = this.q;
                this.q = -1;
                i = ((AbstractList) us2Var).modCount;
                this.r = i;
                return;
            default:
                b();
                sj4 sj4Var = (sj4) obj;
                sj4Var.remove(this.q);
                this.p--;
                this.q = -1;
                this.r = n63.A(sj4Var);
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        byte b = this.o;
        Object obj2 = this.s;
        switch (b) {
            case u42.s /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                a();
                int i = this.q;
                if (i != -1) {
                    ((us2) obj2).set(i, obj);
                    return;
                } else {
                    kp.w("Call next() or previous() before replacing element from the iterator.");
                    return;
                }
            default:
                sj4 sj4Var = (sj4) obj2;
                b();
                int i2 = this.q;
                if (i2 < 0) {
                    kp.w("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
                    return;
                } else {
                    sj4Var.set(i2, obj);
                    this.r = n63.A(sj4Var);
                    return;
                }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public rv1(tv1 tv1Var, int i, int i2) {
        this(tv1Var, (i2 & 1) != 0 ? 0 : i, 0, tv1Var.o.b);
        this.o = (byte) 0;
    }

    public rv1(tv1 tv1Var, int i, int i2, int i3) {
        this.o = (byte) 0;
        this.s = tv1Var;
        this.p = i;
        this.q = i2;
        this.r = i3;
    }

    public rv1(us2 us2Var, int i) {
        int i2;
        this.o = (byte) 1;
        this.s = us2Var;
        this.p = i;
        this.q = -1;
        i2 = ((AbstractList) us2Var).modCount;
        this.r = i2;
    }
}
