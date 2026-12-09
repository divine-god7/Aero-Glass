package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class h0 implements Iterator, uc2 {
    public byte o;
    public Object p;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.o;
        if (b == 0) {
            this.o = (byte) 3;
            a();
            return this.o == 1;
        }
        if (b == 1) {
            return true;
        }
        if (b == 2) {
            return false;
        }
        kp.q("hasNext called when the iterator is in the FAILED state.");
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.o;
        if (b == 1) {
            this.o = (byte) 0;
            return this.p;
        }
        if (b != 2) {
            this.o = (byte) 3;
            a();
            if (this.o == 1) {
                this.o = (byte) 0;
                return this.p;
            }
        }
        kp.u();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
