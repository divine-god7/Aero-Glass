package defpackage;

import android.os.RemoteException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class qu6 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ hv6 p;

    public /* synthetic */ qu6(hv6 hv6Var, byte b) {
        this.o = b;
        this.p = hv6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        hv6 hv6Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                hv6Var.X();
                break;
            case 1:
                ui6 ui6Var = (ui6) hv6Var.o;
                hd6 hd6Var = hv6Var.r;
                if (hd6Var == null) {
                    gf6 gf6Var = ui6Var.t;
                    ui6.m(gf6Var);
                    gf6Var.t.a("Failed to send Dma consent settings to service");
                    break;
                } else {
                    try {
                        hd6Var.q(hv6Var.i0(false));
                        hv6Var.f0();
                        break;
                    } catch (RemoteException e) {
                        gf6 gf6Var2 = ui6Var.t;
                        ui6.m(gf6Var2);
                        gf6Var2.t.b(e, "Failed to send Dma consent settings to the service");
                        return;
                    }
                }
            default:
                ui6 ui6Var2 = (ui6) hv6Var.o;
                hd6 hd6Var2 = hv6Var.r;
                if (hd6Var2 == null) {
                    gf6 gf6Var3 = ui6Var2.t;
                    ui6.m(gf6Var3);
                    gf6Var3.t.a("Failed to send storage consent settings to service");
                    break;
                } else {
                    try {
                        hd6Var2.f(hv6Var.i0(false));
                        hv6Var.f0();
                        break;
                    } catch (RemoteException e2) {
                        gf6 gf6Var4 = ui6Var2.t;
                        ui6.m(gf6Var4);
                        gf6Var4.t.b(e2, "Failed to send storage consent settings to the service");
                    }
                }
        }
    }
}
