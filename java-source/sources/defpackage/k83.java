package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class k83 implements Iterator, uc2 {
    public final /* synthetic */ byte o = 0;
    public int p = -1;
    public final sb4 q;
    public final /* synthetic */ Object r;

    public k83(t83 t83Var) {
        this.r = t83Var;
        this.q = o35.S(new s83(t83Var, this, null));
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.o) {
        }
        return this.q.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.o) {
        }
        return this.q.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        byte b = this.o;
        Object obj = this.r;
        switch (b) {
            case u42.s /* 0 */:
                int i = this.p;
                if (i != -1) {
                    ((l83) obj).p.h(i);
                    this.p = -1;
                    break;
                }
                break;
            default:
                int i2 = this.p;
                if (i2 != -1) {
                    ((t83) obj).p.m(i2);
                    this.p = -1;
                    break;
                }
                break;
        }
    }

    public k83(l83 l83Var) {
        this.r = l83Var;
        this.q = o35.S(new j83(l83Var, this, null));
    }
}
