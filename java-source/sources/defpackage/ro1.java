package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ro1 extends BroadcastReceiver {
    public final /* synthetic */ zm1 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ w83 c;

    public ro1(zm1 zm1Var, boolean z, w83 w83Var) {
        this.a = zm1Var;
        this.b = z;
        this.c = w83Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        this.c.setValue(kp0.R(context, this.a, this.b));
    }
}
