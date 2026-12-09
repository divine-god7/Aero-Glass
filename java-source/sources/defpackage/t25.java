package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class t25 implements Iterator, uc2 {
    public Object[] o = r25.e.d;
    public int p;
    public int q;

    public final void a(Object[] objArr, int i, int i2) {
        this.o = objArr;
        this.p = i;
        this.q = i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.q < this.p;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
