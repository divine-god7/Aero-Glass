package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class s25 implements Iterator, uc2 {
    public Object[] o = q25.e.d;
    public int p;
    public int q;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.q < this.p;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
