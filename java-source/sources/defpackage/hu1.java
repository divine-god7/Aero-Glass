package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hu1 implements Iterator, uc2 {
    public final ci4 o;
    public final int p;
    public int q;
    public final int r;

    public hu1(ci4 ci4Var, int i, int i2) {
        this.o = ci4Var;
        this.p = i2;
        this.q = i;
        this.r = ci4Var.v;
        if (ci4Var.u) {
            ei4.e();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.q < this.p;
    }

    @Override // java.util.Iterator
    public final Object next() {
        ci4 ci4Var = this.o;
        int i = ci4Var.v;
        int i2 = this.r;
        if (i != i2) {
            ei4.e();
        }
        int i3 = this.q;
        this.q = ci4Var.o[(i3 * 5) + 3] + i3;
        return new di4(ci4Var, i3, i2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
