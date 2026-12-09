package defpackage;

import java.util.AbstractList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ls5 extends AbstractList {
    public final js5 o;
    public final ks5 p;

    public ls5(js5 js5Var, ks5 ks5Var) {
        this.o = js5Var;
        this.p = ks5Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int e = ((es5) this.o).e(i);
        ((hb6) this.p).getClass();
        ar5 a = ar5.a(e);
        return a == null ? ar5.p : a;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.o.size();
    }
}
