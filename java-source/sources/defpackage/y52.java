package defpackage;

import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class y52 extends v52 implements NavigableSet, Iterable {
    public static final /* synthetic */ int t = 0;
    public final transient Comparator r;
    public transient y52 s;

    public y52(Comparator comparator) {
        this.r = comparator;
    }

    public static rz3 r(Comparator comparator) {
        if (n93.o == comparator) {
            return rz3.v;
        }
        n52 n52Var = t52.p;
        return new rz3(kz3.s, comparator);
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return this.r;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        y52 y52Var = this.s;
        if (y52Var == null) {
            rz3 rz3Var = (rz3) this;
            Comparator reverseOrder = Collections.reverseOrder(rz3Var.r);
            y52Var = rz3Var.isEmpty() ? r(reverseOrder) : new rz3(rz3Var.u.q(), reverseOrder);
            this.s = y52Var;
            y52Var.s = this;
        }
        return y52Var;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        rz3 rz3Var = (rz3) this;
        return rz3Var.t(0, rz3Var.u(obj, z));
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public final rz3 subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        uy5.b(this.r.compare(obj, obj2) <= 0);
        rz3 rz3Var = (rz3) this;
        rz3 t2 = rz3Var.t(rz3Var.v(obj, z), rz3Var.u.size());
        return t2.t(0, t2.u(obj2, z2));
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        obj.getClass();
        rz3 rz3Var = (rz3) this;
        return rz3Var.t(rz3Var.v(obj, true), rz3Var.u.size());
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        obj.getClass();
        rz3 rz3Var = (rz3) this;
        return rz3Var.t(0, rz3Var.u(obj, false));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        rz3 rz3Var = (rz3) this;
        return rz3Var.t(rz3Var.v(obj, z), rz3Var.u.size());
    }
}
