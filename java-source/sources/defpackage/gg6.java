package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gg6 extends BroadcastReceiver {
    public final xx6 a;
    public boolean b;
    public boolean c;

    public gg6(xx6 xx6Var) {
        this.a = xx6Var;
    }

    public final void a() {
        xx6 xx6Var = this.a;
        xx6Var.m0();
        xx6Var.e().G();
        xx6Var.e().G();
        if (this.b) {
            xx6Var.d().B.a("Unregistering connectivity change receiver");
            this.b = false;
            this.c = false;
            try {
                xx6Var.A.o.unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                xx6Var.d().t.b(e, "Failed to unregister the network broadcast receiver");
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        xx6 xx6Var = this.a;
        xx6Var.m0();
        String action = intent.getAction();
        xx6Var.d().B.b(action, "NetworkBroadcastReceiver received action");
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            xx6Var.d().w.b(action, "NetworkBroadcastReceiver received unknown action");
            return;
        }
        zf6 zf6Var = xx6Var.p;
        xx6.V(zf6Var);
        boolean W = zf6Var.W();
        if (this.c != W) {
            this.c = W;
            xx6Var.e().b0(new dw0(this, W));
        }
    }
}
