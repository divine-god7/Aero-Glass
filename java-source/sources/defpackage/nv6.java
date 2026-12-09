package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.RandomAccess;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class nv6 implements Iterator {
    public final /* synthetic */ byte o = 0;
    public final Iterator p;
    public Collection q;
    public final /* synthetic */ Object r;

    public nv6(q67 q67Var) {
        this.r = q67Var;
        Collection collection = q67Var.p;
        this.q = collection;
        this.p = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    public void a() {
        q67 q67Var = (q67) this.r;
        q67Var.zzb();
        if (q67Var.p == this.q) {
            return;
        }
        kp.d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.o) {
            case u42.s /* 0 */:
                break;
            default:
                a();
                break;
        }
        return this.p.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.o;
        Iterator it = this.p;
        switch (b) {
            case u42.s /* 0 */:
                Map.Entry entry = (Map.Entry) it.next();
                this.q = (Collection) entry.getValue();
                Object key = entry.getKey();
                Collection collection = (Collection) entry.getValue();
                t77 t77Var = ((jx6) this.r).r;
                List list = (List) collection;
                return new sw5(key, list instanceof RandomAccess ? new s27(t77Var, key, list, null) : new q67(t77Var, key, list, null));
            default:
                a();
                return it.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        byte b = this.o;
        Iterator it = this.p;
        switch (b) {
            case u42.s /* 0 */:
                if (!(this.q != null)) {
                    kp.w("no calls to next() since the last call to remove()");
                    break;
                } else {
                    it.remove();
                    this.q.size();
                    this.q.clear();
                    this.q = null;
                    break;
                }
            default:
                it.remove();
                ((q67) this.r).d();
                break;
        }
    }

    public nv6(jx6 jx6Var) {
        this.r = jx6Var;
        this.p = jx6Var.q.entrySet().iterator();
    }

    public nv6(q67 q67Var, ListIterator listIterator) {
        this.r = q67Var;
        this.q = q67Var.p;
        this.p = listIterator;
    }
}
