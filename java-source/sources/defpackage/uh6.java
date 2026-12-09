package defpackage;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class uh6 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ c26 p;
    public final /* synthetic */ AppMeasurementDynamiteService q;

    public /* synthetic */ uh6(AppMeasurementDynamiteService appMeasurementDynamiteService, c26 c26Var, byte b) {
        this.o = b;
        this.p = c26Var;
        this.q = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = false;
        switch (this.o) {
            case u42.s /* 0 */:
                hv6 o = this.q.d.o();
                c26 c26Var = this.p;
                o.G();
                o.S();
                o.g0(new d14(o, o.i0(false), c26Var, (byte) 10));
                break;
            default:
                AppMeasurementDynamiteService appMeasurementDynamiteService = this.q;
                vy6 vy6Var = appMeasurementDynamiteService.d.w;
                ui6.k(vy6Var);
                ui6 ui6Var = appMeasurementDynamiteService.d;
                if (ui6Var.N != null && ui6Var.N.booleanValue()) {
                    z = true;
                }
                vy6Var.L0(this.p, z);
                break;
        }
    }
}
