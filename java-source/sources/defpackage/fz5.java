package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fz5 extends cw5 implements Set {
    public transient gx5 s;
    public final /* synthetic */ byte t;
    public final transient lz5 u;
    public final transient Serializable v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fz5(lz5 lz5Var, Serializable serializable, byte b) {
        super((byte) 1);
        this.t = b;
        this.u = lz5Var;
        this.v = serializable;
    }

    @Override // defpackage.cw5
    public final int b(Object[] objArr) {
        switch (this.t) {
            case u42.s /* 0 */:
                gx5 gx5Var = this.s;
                if (gx5Var == null) {
                    gx5Var = new bz5(this);
                    this.s = gx5Var;
                }
                return gx5Var.b(objArr);
            default:
                return ((iz5) this.v).b(objArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.t;
        lz5 lz5Var = this.u;
        switch (b) {
            case u42.s /* 0 */:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if (value != null && value.equals(lz5Var.get(key))) {
                        break;
                    }
                }
                break;
            default:
                if (lz5Var.get(obj) != null) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    return containsAll(set);
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i += next != null ? next.hashCode() : 0;
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.t) {
            case u42.s /* 0 */:
                gx5 gx5Var = this.s;
                if (gx5Var == null) {
                    gx5Var = new bz5(this);
                    this.s = gx5Var;
                }
                return gx5Var.listIterator(0);
            default:
                return ((iz5) this.v).listIterator(0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.t) {
        }
        return 1;
    }
}
