package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ir0 implements or0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nr0 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TimeUnit d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ir0(nr0 nr0Var, Object obj, long j, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = nr0Var;
        this.e = obj;
        this.c = j;
        this.d = timeUnit;
    }

    @Override // defpackage.or0
    public final ScheduledFuture a(final k44 k44Var) {
        byte b = this.a;
        TimeUnit timeUnit = this.d;
        long j = this.c;
        Object obj = this.e;
        final nr0 nr0Var = this.b;
        switch (b) {
            case u42.s /* 0 */:
                return nr0Var.p.schedule(new lr0(nr0Var, (Runnable) obj, k44Var, (byte) 1), j, timeUnit);
            default:
                final Callable callable = (Callable) obj;
                return nr0Var.p.schedule(new Callable() { // from class: mr0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return nr0.this.o.submit(new h7(callable, k44Var, (byte) 4));
                    }
                }, j, timeUnit);
        }
    }
}
