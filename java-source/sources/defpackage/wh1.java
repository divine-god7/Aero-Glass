package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class wh1 implements Iterator, uc2 {
    public Object o;
    public int p = -2;
    public final /* synthetic */ xh1 q;

    public wh1(xh1 xh1Var) {
        this.q = xh1Var;
    }

    public final void a() {
        Object k;
        int i = this.p;
        xh1 xh1Var = this.q;
        if (i == -2) {
            k = xh1Var.a.a();
        } else {
            bg1 bg1Var = xh1Var.b;
            Object obj = this.o;
            obj.getClass();
            k = bg1Var.k(obj);
        }
        this.o = k;
        this.p = k == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.p < 0) {
            a();
        }
        return this.p == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.p < 0) {
            a();
        }
        if (this.p == 0) {
            kp.u();
            return null;
        }
        Object obj = this.o;
        obj.getClass();
        this.p = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
