package defpackage;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class le6 implements Runnable {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ ui6 p;
    public final /* synthetic */ long q;

    public /* synthetic */ le6(ui6 ui6Var, long j) {
        this.p = ui6Var;
        this.q = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        long j = this.q;
        ui6 ui6Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                aw5 aw5Var = ui6Var.r;
                mr6 mr6Var = ui6Var.A;
                if (aw5Var.b0(null, xc6.g1)) {
                    ui6.l(mr6Var);
                    mr6Var.r0("legacy_initialize");
                }
                if (aw5Var.b0(null, xc6.l1) && aw5Var.b0(null, xc6.S0)) {
                    ui6.l(mr6Var);
                    mr6Var.t0("sdk_init", j);
                    break;
                }
                break;
            default:
                mr6 mr6Var2 = ui6Var.A;
                ui6.l(mr6Var2);
                mr6Var2.t0("sdk_init", j);
                break;
        }
    }

    public le6(AppMeasurementDynamiteService appMeasurementDynamiteService, ui6 ui6Var, long j) {
        this.p = ui6Var;
        this.q = j;
    }
}
