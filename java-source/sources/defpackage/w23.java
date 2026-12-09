package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class w23 extends l0 {
    public final /* synthetic */ byte o = 1;
    public final Object p;

    public w23(List list) {
        list.getClass();
        this.p = list;
    }

    @Override // defpackage.x
    public final int b() {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return ((x23) obj).a.groupCount() + 1;
            default:
                return ((List) obj).size();
        }
    }

    @Override // defpackage.x, java.util.Collection, java.util.Set
    public /* bridge */ boolean contains(Object obj) {
        switch (this.o) {
            case u42.s /* 0 */:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                String group = ((x23) obj).a.group(i);
                return group == null ? "" : group;
            default:
                List list = (List) obj;
                if (i >= 0 && i <= w70.G(this)) {
                    return list.get(w70.G(this) - i);
                }
                throw new IndexOutOfBoundsException("Element index " + i + " must be in range [" + new w82(0, w70.G(this), 1) + "].");
        }
    }

    @Override // defpackage.l0, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.o) {
            case u42.s /* 0 */:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // defpackage.l0, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        switch (this.o) {
            case 1:
                return new w24(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // defpackage.l0, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.o) {
            case u42.s /* 0 */:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // defpackage.l0, java.util.List
    public ListIterator listIterator() {
        switch (this.o) {
            case 1:
                return new w24(this, 0);
            default:
                return super.listIterator();
        }
    }

    public w23(x23 x23Var) {
        this.p = x23Var;
    }

    @Override // defpackage.l0, java.util.List
    public ListIterator listIterator(int i) {
        switch (this.o) {
            case 1:
                return new w24(this, i);
            default:
                return super.listIterator(i);
        }
    }
}
