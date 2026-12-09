package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vp3 implements Iterator, uc2 {
    public Object o;
    public final tp3 p;
    public Object q = y57.r;
    public boolean r;
    public int s;
    public int t;

    public vp3(Object obj, tp3 tp3Var) {
        this.o = obj;
        this.p = tp3Var;
        this.s = tp3Var.r.t;
    }

    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ls2 next() {
        yo3 yo3Var = this.p.r;
        if (yo3Var.t != this.s) {
            kp.d();
            return null;
        }
        if (!hasNext()) {
            kp.u();
            return null;
        }
        Object obj = this.o;
        this.q = obj;
        this.r = true;
        this.t++;
        Object obj2 = yo3Var.get(obj);
        if (obj2 != null) {
            ls2 ls2Var = (ls2) obj2;
            this.o = ls2Var.c;
            return ls2Var;
        }
        throw new ConcurrentModificationException("Hash code of a key (" + this.o + ") has changed after it was added to the persistent map.");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.t < this.p.r.c();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.r) {
            throw new IllegalStateException();
        }
        Object obj = this.q;
        tp3 tp3Var = this.p;
        o35.k(tp3Var).remove(obj);
        this.q = null;
        this.r = false;
        this.s = tp3Var.r.t;
        this.t--;
    }
}
