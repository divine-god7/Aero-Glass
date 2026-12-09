package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mn6 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ long p;
    public final /* synthetic */ mr6 q;

    public mn6(mr6 mr6Var, long j, byte b) {
        this.o = b;
        switch (b) {
            case 1:
                this.p = j;
                this.q = mr6Var;
                break;
            default:
                this.p = j;
                Objects.requireNonNull(mr6Var);
                this.q = mr6Var;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        long j = this.p;
        mr6 mr6Var = this.q;
        switch (b) {
            case u42.s /* 0 */:
                ui6 ui6Var = (ui6) mr6Var.o;
                zg6 zg6Var = ui6Var.s;
                ui6.k(zg6Var);
                zg6Var.y.b(j);
                gf6 gf6Var = ui6Var.t;
                ui6.m(gf6Var);
                gf6Var.A.b(Long.valueOf(j), "Session timeout duration set");
                break;
            default:
                mr6Var.G();
                mr6Var.S();
                ui6 ui6Var2 = (ui6) mr6Var.o;
                gf6 gf6Var2 = ui6Var2.t;
                ui6.m(gf6Var2);
                gf6Var2.A.a("Resetting analytics data (FE)");
                vd6 vd6Var = ui6Var2.v;
                ui6.l(vd6Var);
                vd6Var.G();
                kc6 kc6Var = vd6Var.t;
                kc6Var.r.d();
                ((ui6) kc6Var.o).y.getClass();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                kc6Var.p = elapsedRealtime;
                kc6Var.q = elapsedRealtime;
                ui6Var2.q().W();
                boolean z = !ui6Var2.g();
                zg6 zg6Var2 = ui6Var2.s;
                ui6.k(zg6Var2);
                zg6Var2.t.b(j);
                ui6 ui6Var3 = (ui6) zg6Var2.o;
                zg6 zg6Var3 = ui6Var3.s;
                ui6.k(zg6Var3);
                if (!TextUtils.isEmpty(zg6Var3.H.b())) {
                    zg6Var2.H.c(null);
                }
                zg6Var2.C.b(0L);
                zg6Var2.D.b(0L);
                if (!ui6Var3.r.e0()) {
                    zg6Var2.Z(z);
                }
                zg6Var2.I.c(null);
                zg6Var2.J.b(0L);
                zg6Var2.K.G(null);
                hv6 o = ui6Var2.o();
                o.G();
                o.S();
                k57 i0 = o.i0(false);
                o.e0();
                ((ui6) o.o).n().V();
                o.g0(new xs6(o, i0, (byte) 0));
                ui6.l(vd6Var);
                vd6Var.s.S();
                mr6Var.B = z;
                ui6Var2.o().V(new AtomicReference());
                break;
        }
    }
}
