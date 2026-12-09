package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class s91 implements Iterator, uc2 {
    public final Iterator o;
    public Iterator p;
    public byte q;
    public final /* synthetic */ t91 r;

    public s91(t91 t91Var) {
        this.r = t91Var;
        this.o = t91Var.a.iterator();
    }

    public final boolean a() {
        Iterator it;
        Iterator it2 = this.p;
        if (it2 != null && it2.hasNext()) {
            this.q = (byte) 1;
            return true;
        }
        do {
            Iterator it3 = this.o;
            if (!it3.hasNext()) {
                this.q = (byte) 2;
                this.p = null;
                return false;
            }
            Object next = it3.next();
            t91 t91Var = this.r;
            it = (Iterator) t91Var.c.k(t91Var.b.k(next));
        } while (!it.hasNext());
        this.p = it;
        this.q = (byte) 1;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.q;
        if (b == 1) {
            return true;
        }
        if (b == 2) {
            return false;
        }
        return a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.q;
        if (b == 2) {
            kp.u();
            return null;
        }
        if (b == 0 && !a()) {
            kp.u();
            return null;
        }
        this.q = (byte) 0;
        Iterator it = this.p;
        it.getClass();
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
