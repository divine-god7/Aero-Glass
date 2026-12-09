package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ev6 extends BroadcastReceiver {
    public final /* synthetic */ AtomicBoolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ md4 c;
    public final /* synthetic */ tz5 d;
    public final /* synthetic */ Executor e;

    public ev6(AtomicBoolean atomicBoolean, Context context, md4 md4Var, tz5 tz5Var, Executor executor) {
        this.a = atomicBoolean;
        this.b = context;
        this.c = md4Var;
        this.d = tz5Var;
        this.e = executor;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.a.compareAndSet(false, true)) {
            try {
                this.b.unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                Log.w("DirectBootUtils", "Failed to unregister receiver", e);
            }
            md4 md4Var = this.c;
            tz5 tz5Var = this.d;
            Executor executor = this.e;
            k35 k35Var = new k35();
            k35Var.t = new j35(k35Var, tz5Var);
            executor.execute(k35Var);
            md4Var.w(k35Var);
        }
    }
}
