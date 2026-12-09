package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class kr0 implements or0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nr0 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ kr0(nr0 nr0Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = nr0Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // defpackage.or0
    public final ScheduledFuture a(k44 k44Var) {
        byte b = this.a;
        Runnable runnable = this.c;
        nr0 nr0Var = this.b;
        switch (b) {
            case u42.s /* 0 */:
                return nr0Var.p.scheduleAtFixedRate(new lr0(nr0Var, runnable, k44Var, (byte) 0), this.d, this.e, this.f);
            default:
                return nr0Var.p.scheduleWithFixedDelay(new lr0(nr0Var, runnable, k44Var, (byte) 2), this.d, this.e, this.f);
        }
    }
}
