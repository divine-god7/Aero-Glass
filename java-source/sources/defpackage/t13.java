package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class t13 extends s0 {
    public final /* synthetic */ byte o;
    public final s13 p;

    public /* synthetic */ t13(s13 s13Var, byte b) {
        this.o = b;
        this.p = s13Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.o) {
            case u42.s /* 0 */:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        byte b = this.o;
        collection.getClass();
        switch (b) {
            case u42.s /* 0 */:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // defpackage.s0
    public final int b() {
        byte b = this.o;
        s13 s13Var = this.p;
        switch (b) {
        }
        return s13Var.w;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.o;
        s13 s13Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                s13Var.clear();
                break;
            default:
                s13Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.o;
        s13 s13Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                int g = s13Var.g(entry.getKey());
                if (g < 0) {
                    return false;
                }
                Object[] objArr = s13Var.p;
                objArr.getClass();
                return x92.j(objArr[g], entry.getValue());
            default:
                return s13Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.o) {
            case u42.s /* 0 */:
                collection.getClass();
                return this.p.e(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        byte b = this.o;
        s13 s13Var = this.p;
        switch (b) {
        }
        return s13Var.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.o;
        s13 s13Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return new o13(s13Var, false);
            default:
                return new r13(s13Var);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.o;
        s13 s13Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    s13Var.c();
                    int g = s13Var.g(entry.getKey());
                    if (g >= 0) {
                        Object[] objArr = s13Var.p;
                        objArr.getClass();
                        if (x92.j(objArr[g], entry.getValue())) {
                            s13Var.k(g);
                            break;
                        }
                    }
                }
                break;
            default:
                s13Var.c();
                int g2 = s13Var.g(obj);
                if (g2 >= 0) {
                    s13Var.k(g2);
                    break;
                } else {
                    break;
                }
        }
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        byte b = this.o;
        s13 s13Var = this.p;
        collection.getClass();
        switch (b) {
            case u42.s /* 0 */:
                s13Var.c();
                break;
            default:
                s13Var.c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        byte b = this.o;
        s13 s13Var = this.p;
        collection.getClass();
        switch (b) {
            case u42.s /* 0 */:
                s13Var.c();
                break;
            default:
                s13Var.c();
                break;
        }
        return super.retainAll(collection);
    }
}
