package defpackage;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pr0 extends f1 implements ScheduledFuture {
    public final ScheduledFuture v;

    public pr0(or0 or0Var) {
        this.v = or0Var.a(new k44(this));
    }

    @Override // defpackage.f1
    public final void c() {
        ScheduledFuture scheduledFuture = this.v;
        Object obj = this.o;
        scheduledFuture.cancel((obj instanceof y0) && ((y0) obj).a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.v.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.v.getDelay(timeUnit);
    }
}
