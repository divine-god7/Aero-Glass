package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class k62 implements Iterator, uc2 {
    public final /* synthetic */ byte o = 0;
    public int p;
    public final Object q;

    public k62(ur4 ur4Var) {
        this.p = ur4Var.b;
        this.q = ur4Var.a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.o) {
            case u42.s /* 0 */:
                return ((Iterator) this.q).hasNext();
            case 1:
                return this.p > 0 && ((Iterator) this.q).hasNext();
            default:
                return this.p < ((Object[]) this.q).length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.o) {
            case u42.s /* 0 */:
                int i = this.p;
                this.p = i + 1;
                if (i >= 0) {
                    return new i62(i, ((Iterator) this.q).next());
                }
                w70.g0();
                throw null;
            case 1:
                int i2 = this.p;
                if (i2 != 0) {
                    this.p = i2 - 1;
                    return ((Iterator) this.q).next();
                }
                kp.u();
                return null;
            default:
                try {
                    Object[] objArr = (Object[]) this.q;
                    int i3 = this.p;
                    this.p = i3 + 1;
                    return objArr[i3];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.p--;
                    kp.g(e.getMessage());
                    return null;
                }
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.o) {
            case u42.s /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public k62(Iterator it) {
        it.getClass();
        this.q = it;
    }

    public k62(Object[] objArr) {
        objArr.getClass();
        this.q = objArr;
    }
}
