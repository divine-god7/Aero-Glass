package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class n57 extends pv6 {
    public final /* synthetic */ IBinder p;
    public final /* synthetic */ u67 q;

    public n57(u67 u67Var, IBinder iBinder) {
        this.q = u67Var;
        this.p = iBinder;
    }

    @Override // defpackage.pv6
    public final void a() {
        f86 g36Var;
        y67 y67Var = this.q.o;
        int i = o56.d;
        IBinder iBinder = this.p;
        if (iBinder == null) {
            g36Var = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.appupdate.protocol.IAppUpdateService");
            g36Var = queryLocalInterface instanceof f86 ? (f86) queryLocalInterface : new g36(iBinder);
        }
        y67Var.m = g36Var;
        n13 n13Var = y67Var.b;
        int i2 = 0;
        n13Var.t("linkToDeath", new Object[0]);
        try {
            y67Var.m.asBinder().linkToDeath(y67Var.j, 0);
        } catch (RemoteException e) {
            n13Var.s(e, "linkToDeath failed", new Object[0]);
        }
        y67Var.g = false;
        ArrayList arrayList = y67Var.d;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((Runnable) obj).run();
        }
        y67Var.d.clear();
    }
}
