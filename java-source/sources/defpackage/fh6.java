package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fh6 implements ServiceConnection {
    public final String o;
    public final /* synthetic */ hh6 p;

    public fh6(hh6 hh6Var, String str) {
        Objects.requireNonNull(hh6Var);
        this.p = hh6Var;
        this.o = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        hh6 hh6Var = this.p;
        if (iBinder == null) {
            gf6 gf6Var = hh6Var.o.t;
            ui6.m(gf6Var);
            gf6Var.w.a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            int i = oz5.d;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            qz5 mz5Var = queryLocalInterface instanceof qz5 ? (qz5) queryLocalInterface : new mz5(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService", (byte) 3);
            ui6 ui6Var = hh6Var.o;
            gf6 gf6Var2 = ui6Var.t;
            ui6.m(gf6Var2);
            gf6Var2.B.a("Install Referrer Service connected");
            xb6 xb6Var = ui6Var.u;
            ui6.m(xb6Var);
            xb6Var.b0(new m30(this, mz5Var, this));
        } catch (RuntimeException e) {
            gf6 gf6Var3 = hh6Var.o.t;
            ui6.m(gf6Var3);
            gf6Var3.w.b(e, "Exception occurred while calling Install Referrer API");
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        gf6 gf6Var = this.p.o.t;
        ui6.m(gf6Var);
        gf6Var.B.a("Install Referrer Service disconnected");
    }
}
