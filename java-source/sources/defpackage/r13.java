package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class r13 extends q13 implements Iterator, uc2 {
    @Override // java.util.Iterator
    public final Object next() {
        b();
        int i = this.o;
        s13 s13Var = (s13) this.r;
        if (i >= s13Var.t) {
            kp.u();
            return null;
        }
        this.o = i + 1;
        this.p = i;
        Object obj = s13Var.o[i];
        c();
        return obj;
    }
}
