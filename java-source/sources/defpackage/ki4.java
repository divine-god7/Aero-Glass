package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ki4 implements Iterator {
    public int o = -1;
    public boolean p;
    public Iterator q;
    public final /* synthetic */ ii4 r;

    public ki4(ii4 ii4Var) {
        this.r = ii4Var;
    }

    public final Iterator a() {
        Iterator it = this.q;
        if (it != null) {
            return it;
        }
        Iterator it2 = this.r.p.entrySet().iterator();
        this.q = it2;
        return it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.o + 1;
        ii4 ii4Var = this.r;
        return i < ii4Var.o.size() || (!ii4Var.p.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.p = true;
        int i = this.o + 1;
        this.o = i;
        ii4 ii4Var = this.r;
        return i < ii4Var.o.size() ? (Map.Entry) ii4Var.o.get(this.o) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.p) {
            kp.w("remove() was called before next()");
            return;
        }
        this.p = false;
        int i = ii4.t;
        ii4 ii4Var = this.r;
        ii4Var.b();
        if (this.o >= ii4Var.o.size()) {
            a().remove();
            return;
        }
        int i2 = this.o;
        this.o = i2 - 1;
        ii4Var.h(i2);
    }
}
