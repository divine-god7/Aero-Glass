package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class u13 extends AbstractCollection implements Collection, vc2 {
    public final /* synthetic */ byte o;
    public final Object p;

    public /* synthetic */ u13(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.o) {
            case u42.s /* 0 */:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        switch (this.o) {
            case u42.s /* 0 */:
                collection.getClass();
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((s13) obj).clear();
                break;
            case 1:
                ((yo3) obj).clear();
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((zo3) obj).clear();
                break;
            default:
                ((tp3) obj).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.o;
        Object obj2 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return ((s13) obj2).containsValue(obj);
            case 1:
                return ((yo3) obj2).containsValue(obj);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ((zo3) obj2).containsValue(obj);
            default:
                return ((tp3) obj2).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.o) {
            case u42.s /* 0 */:
                return ((s13) this.p).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.o;
        int i = 0;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return new o13((s13) obj, (byte) 1);
            case 1:
                yo3 yo3Var = (yo3) obj;
                s25[] s25VarArr = new s25[8];
                while (i < 8) {
                    s25VarArr[i] = new u25((byte) 2);
                    i++;
                }
                return new gp3(yo3Var, s25VarArr);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                zo3 zo3Var = (zo3) obj;
                t25[] t25VarArr = new t25[8];
                while (i < 8) {
                    t25VarArr[i] = new w25((byte) 1);
                    i++;
                }
                return new hp3(zo3Var, t25VarArr);
            default:
                return new up3((tp3) obj, (byte) 2);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.o) {
            case u42.s /* 0 */:
                s13 s13Var = (s13) this.p;
                s13Var.c();
                int h = s13Var.h(obj);
                if (h < 0) {
                    return false;
                }
                s13Var.k(h);
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.o) {
            case u42.s /* 0 */:
                collection.getClass();
                ((s13) this.p).c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.o) {
            case u42.s /* 0 */:
                collection.getClass();
                ((s13) this.p).c();
                break;
        }
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return ((s13) obj).w;
            case 1:
                return ((yo3) obj).u;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ((zo3) obj).t;
            default:
                return ((tp3) obj).r.c();
        }
    }
}
