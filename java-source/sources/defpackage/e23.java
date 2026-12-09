package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class e23 extends AbstractSet {
    public final /* synthetic */ byte o;
    public final /* synthetic */ t23 p;

    public /* synthetic */ e23(t23 t23Var, byte b) {
        this.o = b;
        this.p = t23Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.o;
        t23 t23Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                t23Var.clear();
                break;
            default:
                t23Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Map.Entry entry;
        Object key;
        Object obj2;
        byte b = this.o;
        t23 t23Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || (obj2 = t23Var.get(key)) == null) {
                    return false;
                }
                t23Var.t.getClass();
                Object value = entry.getValue();
                return value == obj2 ? true : value != null ? value.equals(obj2) : false;
            default:
                return t23Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        byte b = this.o;
        t23 t23Var = this.p;
        switch (b) {
        }
        return t23Var.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.o;
        t23 t23Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return new d23(t23Var, (byte) 0);
            default:
                return new d23(t23Var, (byte) 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Map.Entry entry;
        Object key;
        byte b = this.o;
        t23 t23Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                if ((obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && t23Var.remove(key, entry.getValue())) {
                    break;
                }
                break;
            default:
                if (t23Var.remove(obj) != null) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.o;
        t23 t23Var = this.p;
        switch (b) {
        }
        return t23Var.size();
    }
}
