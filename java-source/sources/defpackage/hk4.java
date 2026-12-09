package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hk4 implements hc0, Iterable, uc2 {
    public final ci4 o;
    public final int p;
    public final sz3 q;

    public hk4(ci4 ci4Var, int i, kh1 kh1Var, sz3 sz3Var) {
        this.o = ci4Var;
        this.p = i;
        this.q = sz3Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hk4)) {
            return false;
        }
        hk4 hk4Var = (hk4) obj;
        return hk4Var.p == this.p && hk4Var.o == this.o && hk4Var.q.equals(this.q);
    }

    public final int hashCode() {
        return this.q.hashCode() + ((this.o.hashCode() + (this.p * 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new gk4(this.o, this.p, null, this.q);
    }
}
