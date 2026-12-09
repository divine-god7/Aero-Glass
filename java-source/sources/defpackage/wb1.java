package defpackage;

import defpackage.e0;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class wb1 extends xb1 implements e0.e {
    @Override // defpackage.f0, java.util.concurrent.Future
    public final Object get() {
        return e();
    }

    @Override // defpackage.e0, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.valueField instanceof e0.a;
    }

    @Override // defpackage.f0, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return f(j, timeUnit);
    }
}
