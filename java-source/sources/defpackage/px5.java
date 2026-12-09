package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class px5 extends ax5 {
    public final transient fy5 t;
    public final transient Object[] u;
    public final transient int v;

    public px5(fy5 fy5Var, Object[] objArr, int i) {
        super((byte) 0);
        this.t = fy5Var;
        this.u = objArr;
        this.v = i;
    }

    @Override // defpackage.cw5
    public final int b(Object[] objArr) {
        nw5 nw5Var = this.s;
        if (nw5Var == null) {
            nw5Var = new mx5(this);
            this.s = nw5Var;
        }
        return nw5Var.b(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.t.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        nw5 nw5Var = this.s;
        if (nw5Var == null) {
            nw5Var = new mx5(this);
            this.s = nw5Var;
        }
        return nw5Var.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.v;
    }
}
