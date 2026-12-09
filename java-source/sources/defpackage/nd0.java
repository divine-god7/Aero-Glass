package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class nd0 implements rb4 {
    public final AtomicReference a;

    public nd0(rb4 rb4Var) {
        this.a = new AtomicReference(rb4Var);
    }

    @Override // defpackage.rb4
    public final Iterator iterator() {
        rb4 rb4Var = (rb4) this.a.getAndSet(null);
        if (rb4Var != null) {
            return rb4Var.iterator();
        }
        kp.w("This sequence can be consumed only once.");
        return null;
    }
}
