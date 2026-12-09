package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qh4 extends v52 {
    public final transient Object r;

    public qh4(Object obj) {
        obj.getClass();
        this.r = obj;
    }

    @Override // defpackage.v52, defpackage.m52
    public final t52 b() {
        n52 n52Var = t52.p;
        Object[] objArr = {this.r};
        l82.b(1, objArr);
        return t52.l(1, objArr);
    }

    @Override // defpackage.m52, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.r.equals(obj);
    }

    @Override // defpackage.m52
    public final int d(Object[] objArr) {
        objArr[0] = this.r;
        return 1;
    }

    @Override // defpackage.v52, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.r.hashCode();
    }

    @Override // defpackage.m52
    public final boolean i() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final z45 iterator() {
        return new sb2(this.r);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.r.toString() + ']';
    }
}
