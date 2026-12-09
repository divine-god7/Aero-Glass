package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class u67 implements ServiceConnection {
    public final /* synthetic */ y67 o;

    public /* synthetic */ u67(y67 y67Var) {
        this.o = y67Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        y67 y67Var = this.o;
        y67Var.b.t("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        y67Var.a().post(new n57(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        y67 y67Var = this.o;
        y67Var.b.t("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        y67Var.a().post(new d67(this));
    }
}
