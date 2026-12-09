package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class sp extends AbstractSet {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ sp(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        switch (this.o) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                if (contains(entry)) {
                    return false;
                }
                ((ii4) this.p).put((Comparable) entry.getKey(), entry.getValue());
                return true;
            default:
                return super.add(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.o) {
            case 1:
                ((ii4) this.p).clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        byte b = this.o;
        Object obj2 = this.p;
        switch (b) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                Object obj3 = ((ii4) obj2).get(entry.getKey());
                Object value = entry.getValue();
                if (obj3 != value) {
                    return obj3 != null && obj3.equals(value);
                }
                return true;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
            default:
                return super.contains(obj);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                Map.Entry entry2 = (Map.Entry) obj;
                ((lt5) obj2).get(entry2.getKey());
                return entry2.getValue() == null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return new vp((xp) obj);
            case 1:
                return new ki4((ii4) obj);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new dp5(this, (byte) 0);
            default:
                return new cq5((lt5) obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.o) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                if (!contains(entry)) {
                    return false;
                }
                ((ii4) this.p).remove(entry.getKey());
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return ((xp) obj).q;
            case 1:
                return ((ii4) obj).size();
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ((fp5) obj).e;
            default:
                return ((lt5) obj).p;
        }
    }
}
