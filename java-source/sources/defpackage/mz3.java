package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mz3 extends v52 {
    public final transient pz3 r;
    public final transient Object[] s;
    public final transient int t;

    public mz3(pz3 pz3Var, Object[] objArr, int i) {
        this.r = pz3Var;
        this.s = objArr;
        this.t = i;
    }

    @Override // defpackage.m52, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        return value != null && value.equals(this.r.get(key));
    }

    @Override // defpackage.m52
    public final int d(Object[] objArr) {
        return b().d(objArr);
    }

    @Override // defpackage.m52
    public final boolean i() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: j */
    public final z45 iterator() {
        return b().listIterator(0);
    }

    @Override // defpackage.v52
    public final t52 p() {
        return new lz3(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.t;
    }
}
