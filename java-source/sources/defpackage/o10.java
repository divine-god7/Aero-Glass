package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o10 extends BroadcastReceiver {
    public final /* synthetic */ byte a = 0;
    public Object b;
    public final Object c;

    public o10(ai0 ai0Var, s10 s10Var) {
        this.b = ai0Var;
        this.c = s10Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ne0 ne0Var = null;
        switch (this.a) {
            case u42.s /* 0 */:
                context.getClass();
                intent.getClass();
                kp0.M((ai0) this.b, null, new n10((s10) this.c, ne0Var, (byte) 2), 3);
                return;
            default:
                Uri data = intent.getData();
                if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
                    throw null;
                }
                return;
        }
    }

    public o10(q72 q72Var) {
        this.c = q72Var;
    }
}
