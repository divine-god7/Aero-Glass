package defpackage;

import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class b67 extends nv6 implements ListIterator {
    public final /* synthetic */ q67 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b67(q67 q67Var, int i) {
        super(q67Var, ((List) q67Var.p).listIterator(i));
        this.s = q67Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        q67 q67Var = this.s;
        boolean isEmpty = q67Var.isEmpty();
        a();
        ((ListIterator) this.p).add(obj);
        if (isEmpty) {
            q67Var.b();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        a();
        return ((ListIterator) this.p).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        a();
        return ((ListIterator) this.p).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        return ((ListIterator) this.p).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        a();
        return ((ListIterator) this.p).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        ((ListIterator) this.p).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b67(q67 q67Var) {
        super(q67Var);
        this.s = q67Var;
    }
}
