package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class zp3 extends k1 implements w52, Collection, uc2 {
    public static final zp3 r;
    public final Object o;
    public final Object p;
    public final vo3 q;

    static {
        za6 za6Var = za6.q;
        r = new zp3(za6Var, za6Var, vo3.q);
    }

    public zp3(Object obj, Object obj2, vo3 vo3Var) {
        this.o = obj;
        this.p = obj2;
        this.q = vo3Var;
    }

    @Override // defpackage.x
    public final int b() {
        return this.q.p;
    }

    @Override // defpackage.x, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.q.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new yp3(this.o, this.q, (byte) 1);
    }
}
