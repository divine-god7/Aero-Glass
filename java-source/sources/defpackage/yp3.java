package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yp3 implements Iterator, uc2 {
    public final /* synthetic */ byte o;
    public Object p;
    public final Map q;
    public int r;

    public /* synthetic */ yp3(Object obj, Map map, byte b) {
        this.o = b;
        this.p = obj;
        this.q = map;
    }

    public ls2 a() {
        if (!hasNext()) {
            kp.u();
            return null;
        }
        Object obj = this.q.get(this.p);
        if (obj != null) {
            ls2 ls2Var = (ls2) obj;
            this.r++;
            this.p = ls2Var.c;
            return ls2Var;
        }
        throw new ConcurrentModificationException("Hash code of a key (" + this.p + ") has changed after it was added to the persistent map.");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.o;
        Map map = this.q;
        switch (b) {
            case u42.s /* 0 */:
                if (this.r < map.size()) {
                    break;
                }
                break;
            default:
                if (this.r < map.size()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.o) {
            case u42.s /* 0 */:
                return a();
            default:
                if (!hasNext()) {
                    kp.u();
                    return null;
                }
                Object obj = this.p;
                this.r++;
                Object obj2 = this.q.get(obj);
                if (obj2 != null) {
                    this.p = ((ms2) obj2).b;
                    return obj;
                }
                throw new ConcurrentModificationException("Hash code of an element (" + obj + ") has changed after it was added to the persistent set.");
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.o) {
            case u42.s /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
