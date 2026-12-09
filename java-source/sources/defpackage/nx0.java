package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nx0 extends h0 {
    public final Iterator q;
    public final mn r;
    public final HashSet s;

    public nx0(Iterator it, mn mnVar) {
        it.getClass();
        this.q = it;
        this.r = mnVar;
        this.s = new HashSet();
    }

    @Override // defpackage.h0
    public final void a() {
        Object next;
        do {
            Iterator it = this.q;
            if (!it.hasNext()) {
                this.o = (byte) 2;
                return;
            } else {
                next = it.next();
            }
        } while (!this.s.add(this.r.k(next)));
        this.p = next;
        this.o = (byte) 1;
    }
}
