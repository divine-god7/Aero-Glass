package defpackage;

import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class w24 implements ListIterator, uc2 {
    public final /* synthetic */ byte o = 1;
    public final Object p;
    public final /* synthetic */ Object q;

    public w24(w23 w23Var, int i) {
        this.q = w23Var;
        List list = (List) w23Var.p;
        if (i >= 0 && i <= w23Var.b()) {
            this.p = list.listIterator(w23Var.b() - i);
            return;
        }
        throw new IndexOutOfBoundsException("Position index " + i + " must be in range [" + new w82(0, w23Var.b(), 1) + "].");
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.o) {
            case u42.s /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return ((ListIterator) obj).hasPrevious();
            default:
                return ((cz3) obj).o < ((bp4) this.q).r - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return ((ListIterator) obj).hasNext();
            default:
                return ((cz3) obj).o >= 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return ((ListIterator) obj).previous();
            default:
                cz3 cz3Var = (cz3) obj;
                int i = cz3Var.o + 1;
                bp4 bp4Var = (bp4) this.q;
                n63.S(i, bp4Var.r);
                cz3Var.o = i;
                return bp4Var.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                w23 w23Var = (w23) this.q;
                return (w23Var.size() - 1) - ((ListIterator) obj).previousIndex();
            default:
                return ((cz3) obj).o + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return ((ListIterator) obj).next();
            default:
                cz3 cz3Var = (cz3) obj;
                int i = cz3Var.o;
                bp4 bp4Var = (bp4) this.q;
                n63.S(i, bp4Var.r);
                cz3Var.o = i - 1;
                return bp4Var.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                w23 w23Var = (w23) this.q;
                return (w23Var.size() - 1) - ((ListIterator) obj).nextIndex();
            default:
                return ((cz3) obj).o;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.o) {
            case u42.s /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.o) {
            case u42.s /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    public w24(cz3 cz3Var, bp4 bp4Var) {
        this.p = cz3Var;
        this.q = bp4Var;
    }
}
