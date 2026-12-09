package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class i0 implements Iterator, uc2 {
    public int o;
    public final /* synthetic */ l0 p;

    public i0(l0 l0Var) {
        this.p = l0Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.o < this.p.b();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            kp.u();
            return null;
        }
        int i = this.o;
        this.o = i + 1;
        return this.p.get(i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
