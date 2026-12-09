package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class i93 {
    public final AtomicReference a = new AtomicReference(null);
    public final m93 b = new m93();

    public final void a(e93 e93Var) {
        while (true) {
            AtomicReference atomicReference = this.a;
            e93 e93Var2 = (e93) atomicReference.get();
            if (e93Var2 != null && e93Var.a.compareTo(e93Var2.a) < 0) {
                throw new CancellationException("Current mutation had a higher priority");
            }
            while (!atomicReference.compareAndSet(e93Var2, e93Var)) {
                if (atomicReference.get() != e93Var2) {
                    break;
                }
            }
            if (e93Var2 != null) {
                e93Var2.b.e(new y91());
                return;
            }
            return;
        }
    }
}
