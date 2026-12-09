package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class v82 implements Iterator, uc2 {
    public final int o;
    public final int p;
    public boolean q;
    public int r;

    public v82(int i, int i2, int i3) {
        this.o = i3;
        this.p = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.q = z;
        this.r = z ? i : i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.q;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(nextInt());
    }

    public final int nextInt() {
        int i = this.r;
        if (i != this.p) {
            this.r = this.o + i;
            return i;
        }
        if (this.q) {
            this.q = false;
            return i;
        }
        kp.u();
        return 0;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
