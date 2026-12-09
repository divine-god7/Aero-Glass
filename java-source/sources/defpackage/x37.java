package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class x37 implements sm6 {
    public final s26 a;
    public final /* synthetic */ AppMeasurementDynamiteService b;

    public x37(AppMeasurementDynamiteService appMeasurementDynamiteService, s26 s26Var) {
        this.b = appMeasurementDynamiteService;
        this.a = s26Var;
    }

    @Override // defpackage.sm6
    public final void a(String str, String str2, Bundle bundle, long j) {
        try {
            this.a.i(str, str2, bundle, j);
        } catch (RemoteException e) {
            ui6 ui6Var = this.b.d;
            if (ui6Var != null) {
                gf6 gf6Var = ui6Var.t;
                ui6.m(gf6Var);
                gf6Var.w.b(e, "Event listener threw exception");
            }
        }
    }
}
