package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sx5 extends ax5 {
    public final transient fy5 t;
    public final transient cy5 u;

    public sx5(fy5 fy5Var, cy5 cy5Var) {
        super((byte) 0);
        this.t = fy5Var;
        this.u = cy5Var;
    }

    @Override // defpackage.cw5
    public final int b(Object[] objArr) {
        return this.u.b(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.t.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.u.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.t.t;
    }
}
