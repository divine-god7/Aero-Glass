package defpackage;

import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class iu6 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ hd6 p;
    public final /* synthetic */ uu6 q;

    public /* synthetic */ iu6(uu6 uu6Var, hd6 hd6Var, byte b) {
        this.o = b;
        this.p = hd6Var;
        this.q = uu6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.o) {
            case u42.s /* 0 */:
                uu6 uu6Var = this.q;
                synchronized (uu6Var) {
                    try {
                        uu6Var.o = false;
                        hv6 hv6Var = uu6Var.q;
                        if (!hv6Var.j0()) {
                            gf6 gf6Var = ((ui6) hv6Var.o).t;
                            ui6.m(gf6Var);
                            gf6Var.B.a("Connected to service");
                            hd6 hd6Var = this.p;
                            hv6Var.G();
                            hv6Var.r = hd6Var;
                            hv6Var.f0();
                            hv6Var.h0();
                        }
                    } finally {
                    }
                }
                return;
            default:
                uu6 uu6Var2 = this.q;
                synchronized (uu6Var2) {
                    try {
                        uu6Var2.o = false;
                        hv6 hv6Var2 = uu6Var2.q;
                        if (!hv6Var2.j0()) {
                            gf6 gf6Var2 = ((ui6) hv6Var2.o).t;
                            ui6.m(gf6Var2);
                            gf6Var2.A.a("Connected to remote service");
                            hd6 hd6Var2 = this.p;
                            hv6Var2.G();
                            hv6Var2.r = hd6Var2;
                            hv6Var2.f0();
                            hv6Var2.h0();
                        }
                    } finally {
                    }
                }
                hv6 hv6Var3 = this.q.q;
                ScheduledExecutorService scheduledExecutorService = hv6Var3.u;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                    hv6Var3.u = null;
                    return;
                }
                return;
        }
    }
}
