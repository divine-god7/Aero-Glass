package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ox5 implements Iterator {
    public final /* synthetic */ byte o = 1;
    public final Iterator p;

    public ox5(rx5 rx5Var) {
        this.p = rx5Var.o.keySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.o) {
        }
        return this.p.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.o) {
            case u42.s /* 0 */:
                return (String) this.p.next();
            default:
                return ((Map.Entry) this.p.next()).getValue();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.o) {
            case u42.s /* 0 */:
                throw new UnsupportedOperationException("Remove not supported");
            default:
                this.p.remove();
                return;
        }
    }

    public ox5(Iterator it) {
        it.getClass();
        this.p = it;
    }
}
