package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class r56 implements ServiceConnection {
    public final int o;
    public final /* synthetic */ ix p;

    public r56(ix ixVar, int i) {
        this.p = ixVar;
        this.o = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        byte b;
        int i;
        ix ixVar = this.p;
        if (iBinder == null) {
            synchronized (ixVar.u) {
                b = ixVar.B;
            }
            if (b == 3) {
                ixVar.I = true;
                i = 5;
            } else {
                i = 4;
            }
            xx5 xx5Var = ixVar.t;
            xx5Var.sendMessage(xx5Var.obtainMessage(i, ixVar.K.get(), 16));
            return;
        }
        synchronized (ixVar.v) {
            try {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                ixVar.w = (queryLocalInterface == null || !(queryLocalInterface instanceof zn5)) ? new zn5(iBinder) : (zn5) queryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        ix ixVar2 = this.p;
        int i2 = this.o;
        bb6 bb6Var = new bb6(ixVar2, 0, null);
        xx5 xx5Var2 = ixVar2.t;
        xx5Var2.sendMessage(xx5Var2.obtainMessage(7, i2, -1, bb6Var));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ix ixVar = this.p;
        synchronized (ixVar.v) {
            ixVar.w = null;
        }
        ix ixVar2 = this.p;
        int i = this.o;
        xx5 xx5Var = ixVar2.t;
        xx5Var.sendMessage(xx5Var.obtainMessage(6, i, 1));
    }
}
