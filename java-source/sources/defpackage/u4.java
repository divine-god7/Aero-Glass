package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class u4 extends BroadcastReceiver {
    public final /* synthetic */ er2 a;
    public final /* synthetic */ dz3 b;
    public final /* synthetic */ qm3 c;

    public u4(er2 er2Var, dz3 dz3Var, qm3 qm3Var) {
        this.a = er2Var;
        this.b = dz3Var;
        this.c = qm3Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        if (this.a.i.compareTo(rq2.s) >= 0) {
            qm3 qm3Var = this.c;
            qm3Var.i(qm3Var.h() + 1);
        } else {
            this.b.o = SystemClock.uptimeMillis();
        }
    }
}
