package defpackage;

import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o52 extends t52 {
    public final transient t52 q;

    public o52(t52 t52Var) {
        this.q = t52Var;
    }

    @Override // defpackage.t52, defpackage.m52, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.q.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        t52 t52Var = this.q;
        uy5.d(i, t52Var.size());
        return t52Var.get((t52Var.size() - 1) - i);
    }

    @Override // defpackage.m52
    public final boolean i() {
        return this.q.i();
    }

    @Override // defpackage.t52, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.q.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return (r0.size() - 1) - lastIndexOf;
        }
        return -1;
    }

    @Override // defpackage.t52, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // defpackage.t52, java.util.List
    public final int lastIndexOf(Object obj) {
        int indexOf = this.q.indexOf(obj);
        if (indexOf >= 0) {
            return (r0.size() - 1) - indexOf;
        }
        return -1;
    }

    @Override // defpackage.t52, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // defpackage.t52
    public final t52 q() {
        return this.q;
    }

    @Override // defpackage.t52, java.util.List
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public final t52 subList(int i, int i2) {
        t52 t52Var = this.q;
        uy5.g(i, i2, t52Var.size());
        return t52Var.subList(t52Var.size() - i2, t52Var.size() - i).q();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.q.size();
    }

    @Override // defpackage.t52, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
