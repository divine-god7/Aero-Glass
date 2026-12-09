package defpackage;

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class r30 implements t30 {
    public final ScheduledFuture o;

    public r30(ScheduledFuture scheduledFuture) {
        this.o = scheduledFuture;
    }

    @Override // defpackage.t30
    public final void b(Throwable th) {
        this.o.cancel(false);
    }

    public final String toString() {
        return "CancelFutureOnCancel[" + this.o + ']';
    }
}
