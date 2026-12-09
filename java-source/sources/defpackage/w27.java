package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class w27 implements ServiceConnection {
    public final /* synthetic */ o57 o;

    public /* synthetic */ w27(o57 o57Var) {
        this.o = o57Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        o57 o57Var = this.o;
        o57Var.b.a("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        o57Var.a().post(new g86(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        o57 o57Var = this.o;
        o57Var.b.a("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        o57Var.a().post(new iv6(this, (byte) 1));
    }
}
