package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class l50 implements Iterator, uc2 {
    public final int o;
    public boolean p;
    public int q;

    public l50(char c, char c2) {
        this.o = c2;
        boolean z = c <= c2;
        this.p = z;
        this.q = z ? c : c2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.p;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.q;
        if (i != this.o) {
            this.q = i + 1;
        } else {
            if (!this.p) {
                kp.u();
                return null;
            }
            this.p = false;
        }
        return Character.valueOf((char) i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
