package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pn4 implements Iterator, uc2 {
    public final uj4 o;
    public final Iterator p;
    public int q;
    public Map.Entry r;
    public Map.Entry s;
    public final /* synthetic */ byte t;

    public pn4(uj4 uj4Var, Iterator it, byte b) {
        this.t = b;
        this.o = uj4Var;
        this.p = it;
        this.q = uj4Var.c().d;
        a();
    }

    public final void a() {
        this.r = this.s;
        Iterator it = this.p;
        this.s = it.hasNext() ? (Map.Entry) it.next() : null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.s != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.t) {
            case u42.s /* 0 */:
                a();
                if (this.r != null) {
                    return new on4(this);
                }
                throw new IllegalStateException();
            case 1:
                Map.Entry entry = this.s;
                if (entry == null) {
                    throw new IllegalStateException();
                }
                a();
                return entry.getKey();
            default:
                Map.Entry entry2 = this.s;
                if (entry2 == null) {
                    throw new IllegalStateException();
                }
                a();
                return entry2.getValue();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        uj4 uj4Var = this.o;
        if (uj4Var.c().d != this.q) {
            kp.d();
            return;
        }
        Map.Entry entry = this.r;
        if (entry == null) {
            throw new IllegalStateException();
        }
        uj4Var.remove(entry.getKey());
        this.r = null;
        this.q = uj4Var.c().d;
    }
}
