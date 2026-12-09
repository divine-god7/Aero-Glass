package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class v0 extends l0 {
    @Override // defpackage.x, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.x, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public abstract v0 d(int i, Object obj);

    public abstract v0 e(Object obj);

    public v0 f(Collection collection) {
        dq3 h = h();
        h.addAll(collection);
        return h.e();
    }

    public abstract dq3 h();

    public abstract v0 i(t0 t0Var);

    @Override // defpackage.l0, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public abstract v0 j(int i);

    public abstract v0 l(int i, Object obj);

    @Override // defpackage.l0, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // defpackage.l0, java.util.List
    public final List subList(int i, int i2) {
        return new r52(this, i, i2);
    }
}
