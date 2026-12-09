package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ln4 extends m1 {
    public final AtomicReference a = new AtomicReference(null);

    @Override // defpackage.m1
    public final boolean a(l1 l1Var) {
        AtomicReference atomicReference = this.a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(o35.f);
        return true;
    }

    @Override // defpackage.m1
    public final ne0[] b(l1 l1Var) {
        this.a.set(null);
        return kp0.a;
    }
}
