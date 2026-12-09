package defpackage;

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fx0 implements gx0 {
    public final ScheduledFuture o;

    public fx0(ScheduledFuture scheduledFuture) {
        this.o = scheduledFuture;
    }

    @Override // defpackage.gx0
    public final void a() {
        this.o.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.o + ']';
    }
}
