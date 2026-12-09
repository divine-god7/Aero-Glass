package defpackage;

import android.os.RemoteException;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xs6 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ k57 p;
    public final /* synthetic */ hv6 q;

    public xs6(hv6 hv6Var, k57 k57Var) {
        this.o = (byte) 5;
        this.p = k57Var;
        Objects.requireNonNull(hv6Var);
        this.q = hv6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        k57 k57Var = this.p;
        hv6 hv6Var = this.q;
        switch (b) {
            case u42.s /* 0 */:
                ui6 ui6Var = (ui6) hv6Var.o;
                hd6 hd6Var = hv6Var.r;
                if (hd6Var != null) {
                    try {
                        hd6Var.k(k57Var);
                    } catch (RemoteException e) {
                        gf6 gf6Var = ui6Var.t;
                        ui6.m(gf6Var);
                        gf6Var.t.b(e, "Failed to reset data on the service: remote exception");
                    }
                    hv6Var.f0();
                    break;
                } else {
                    gf6 gf6Var2 = ui6Var.t;
                    ui6.m(gf6Var2);
                    gf6Var2.t.a("Failed to reset data on the service: not connected to service");
                    break;
                }
            case 1:
                hd6 hd6Var2 = hv6Var.r;
                ui6 ui6Var2 = (ui6) hv6Var.o;
                if (hd6Var2 == null) {
                    gf6 gf6Var3 = ui6Var2.t;
                    ui6.m(gf6Var3);
                    gf6Var3.t.a("Discarding data. Failed to send app launch");
                    break;
                } else {
                    try {
                        aw5 aw5Var = ui6Var2.r;
                        tc6 tc6Var = xc6.N0;
                        if (aw5Var.b0(null, tc6Var)) {
                            hv6Var.l0(hd6Var2, null, k57Var);
                        }
                        hd6Var2.n(k57Var);
                        ui6Var2.n().W();
                        ui6Var2.r.b0(null, tc6Var);
                        hv6Var.l0(hd6Var2, null, k57Var);
                        hv6Var.f0();
                        break;
                    } catch (RemoteException e2) {
                        gf6 gf6Var4 = ui6Var2.t;
                        ui6.m(gf6Var4);
                        gf6Var4.t.b(e2, "Failed to send app launch to the service");
                        return;
                    }
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ui6 ui6Var3 = (ui6) hv6Var.o;
                hd6 hd6Var3 = hv6Var.r;
                if (hd6Var3 == null) {
                    gf6 gf6Var5 = ui6Var3.t;
                    ui6.m(gf6Var5);
                    gf6Var5.w.a("Failed to send app backgrounded");
                    break;
                } else {
                    try {
                        hd6Var3.j(k57Var);
                        hv6Var.f0();
                        break;
                    } catch (RemoteException e3) {
                        gf6 gf6Var6 = ui6Var3.t;
                        ui6.m(gf6Var6);
                        gf6Var6.t.b(e3, "Failed to send app backgrounded to the service");
                        return;
                    }
                }
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ui6 ui6Var4 = (ui6) hv6Var.o;
                hd6 hd6Var4 = hv6Var.r;
                if (hd6Var4 == null) {
                    gf6 gf6Var7 = ui6Var4.t;
                    ui6.m(gf6Var7);
                    gf6Var7.w.a("Failed to send app foregrounded");
                    break;
                } else {
                    try {
                        hd6Var4.l(k57Var);
                        hv6Var.f0();
                        break;
                    } catch (RemoteException e4) {
                        gf6 gf6Var8 = ui6Var4.t;
                        ui6.m(gf6Var8);
                        gf6Var8.t.b(e4, "Failed to send app foregrounded to the service");
                        return;
                    }
                }
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ui6 ui6Var5 = (ui6) hv6Var.o;
                hd6 hd6Var5 = hv6Var.r;
                if (hd6Var5 == null) {
                    gf6 gf6Var9 = ui6Var5.t;
                    ui6.m(gf6Var9);
                    gf6Var9.t.a("Failed to send measurementEnabled to service");
                    break;
                } else {
                    try {
                        hd6Var5.p(k57Var);
                        hv6Var.f0();
                        break;
                    } catch (RemoteException e5) {
                        gf6 gf6Var10 = ui6Var5.t;
                        ui6.m(gf6Var10);
                        gf6Var10.t.b(e5, "Failed to send measurementEnabled to the service");
                        return;
                    }
                }
            default:
                hd6 hd6Var6 = hv6Var.r;
                ui6 ui6Var6 = (ui6) hv6Var.o;
                if (hd6Var6 == null) {
                    gf6 gf6Var11 = ui6Var6.t;
                    ui6.m(gf6Var11);
                    gf6Var11.t.a("Failed to send consent settings to service");
                    break;
                } else {
                    try {
                        hd6Var6.C(k57Var);
                        hv6Var.f0();
                        break;
                    } catch (RemoteException e6) {
                        gf6 gf6Var12 = ui6Var6.t;
                        ui6.m(gf6Var12);
                        gf6Var12.t.b(e6, "Failed to send consent settings to the service");
                    }
                }
        }
    }

    public /* synthetic */ xs6(hv6 hv6Var, k57 k57Var, byte b) {
        this.o = b;
        this.p = k57Var;
        this.q = hv6Var;
    }
}
