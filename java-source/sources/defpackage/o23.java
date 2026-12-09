package defpackage;

import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o23 extends AbstractCollection {
    public final /* synthetic */ byte o;
    public final AbstractMap p;

    public o23(jx6 jx6Var) {
        this.o = (byte) 2;
        this.p = jx6Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        byte b = this.o;
        AbstractMap abstractMap = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((t23) abstractMap).clear();
                break;
            case 1:
                ((zv5) abstractMap).clear();
                break;
            default:
                ((jx6) abstractMap).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        byte b = this.o;
        AbstractMap abstractMap = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return ((t23) abstractMap).containsValue(obj);
            case 1:
            default:
                return super.contains(obj);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ((jx6) abstractMap).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        byte b = this.o;
        AbstractMap abstractMap = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return ((t23) abstractMap).isEmpty();
            case 1:
            default:
                return super.isEmpty();
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ((jx6) abstractMap).isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.o;
        AbstractMap abstractMap = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return new d23((t23) abstractMap, (byte) 2);
            case 1:
                zv5 zv5Var = (zv5) abstractMap;
                Map a = zv5Var.a();
                return a != null ? a.values().iterator() : new ip5(zv5Var, (byte) 2);
            default:
                return new ox5(((jx6) abstractMap).entrySet().iterator());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.o) {
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                jx6 jx6Var = (jx6) this.p;
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    for (Map.Entry entry : jx6Var.entrySet()) {
                        if (er6.b(obj, entry.getValue())) {
                            jx6Var.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.o) {
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                jx6 jx6Var = (jx6) this.p;
                try {
                    if (collection != null) {
                        return super.removeAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : jx6Var.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return jx6Var.r.b().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.o) {
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                jx6 jx6Var = (jx6) this.p;
                try {
                    if (collection != null) {
                        return super.retainAll(collection);
                    }
                    throw null;
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : jx6Var.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return jx6Var.r.b().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        byte b = this.o;
        AbstractMap abstractMap = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return ((t23) abstractMap).size();
            case 1:
                return ((zv5) abstractMap).size();
            default:
                return ((jx6) abstractMap).q.size();
        }
    }

    public /* synthetic */ o23(AbstractMap abstractMap, byte b) {
        this.o = b;
        this.p = abstractMap;
    }
}
