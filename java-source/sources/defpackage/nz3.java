package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nz3 extends v52 {
    public final transient pz3 r;
    public final transient oz3 s;

    public nz3(pz3 pz3Var, oz3 oz3Var) {
        this.r = pz3Var;
        this.s = oz3Var;
    }

    @Override // defpackage.v52, defpackage.m52
    public final t52 b() {
        return this.s;
    }

    @Override // defpackage.m52, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.r.get(obj) != null;
    }

    @Override // defpackage.m52
    public final int d(Object[] objArr) {
        return this.s.d(objArr);
    }

    @Override // defpackage.m52
    public final boolean i() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: j */
    public final z45 iterator() {
        return this.s.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.r.q;
    }
}
