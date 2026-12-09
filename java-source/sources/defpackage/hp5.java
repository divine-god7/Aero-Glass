package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hp5 implements Iterator {
    public final /* synthetic */ Iterator o;
    public final /* synthetic */ Iterator p;

    public hp5(yq5 yq5Var, Iterator it, Iterator it2) {
        this.o = it;
        this.p = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.o.hasNext()) {
            return true;
        }
        return this.p.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Iterator it = this.o;
        if (it.hasNext()) {
            return new ww5(((Integer) it.next()).toString());
        }
        Iterator it2 = this.p;
        if (it2.hasNext()) {
            return new ww5((String) it2.next());
        }
        kp.u();
        return null;
    }
}
