package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ep5 implements Iterator {
    public final fo5 o;
    public int p;
    public int q;
    public final /* synthetic */ fp5 r;

    public /* synthetic */ ep5(fp5 fp5Var, fo5 fo5Var, int i) {
        this.r = fp5Var;
        this.o = fo5Var;
        int i2 = i & 31;
        this.p = i2;
        this.q = i >>> (i2 + 5);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.p >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.p;
        fp5 fp5Var = this.r;
        fp6 fp6Var = fp5Var.b;
        int b = fp6Var.b();
        Object cast = this.o.b.cast(i >= b ? fp5Var.c.d(i - b) : fp6Var.d(i));
        int i2 = this.q;
        if (i2 == 0) {
            this.p = -1;
            return cast;
        }
        int numberOfTrailingZeros = Integer.numberOfTrailingZeros(i2) + 1;
        this.q >>>= numberOfTrailingZeros;
        this.p += numberOfTrailingZeros;
        return cast;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
