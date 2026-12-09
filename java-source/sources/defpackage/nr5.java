package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nr5 extends xs5 {
    public final transient xs5 q;

    public nr5(xs5 xs5Var) {
        this.q = xs5Var;
    }

    @Override // defpackage.xs5, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.q.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        xs5 xs5Var = this.q;
        os6.b(i, xs5Var.size());
        return xs5Var.get((xs5Var.size() - 1) - i);
    }

    @Override // defpackage.xs5
    public final xs5 h() {
        return this.q;
    }

    @Override // defpackage.xs5, java.util.List
    /* renamed from: i */
    public final xs5 subList(int i, int i2) {
        xs5 xs5Var = this.q;
        os6.c(i, i2, xs5Var.size());
        return xs5Var.subList(xs5Var.size() - i2, xs5Var.size() - i).h();
    }

    @Override // defpackage.xs5, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.q.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r1.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // defpackage.xs5, java.util.List
    public final int lastIndexOf(Object obj) {
        int indexOf = this.q.indexOf(obj);
        if (indexOf >= 0) {
            return (r1.size() - 1) - indexOf;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.q.size();
    }
}
