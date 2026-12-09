package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gn5 extends ft1 {
    public final rs4 N;

    public gn5(Context context, Looper looper, sh shVar, rs4 rs4Var, em5 em5Var, em5 em5Var2) {
        super(context, looper, 270, shVar, em5Var, em5Var2);
        this.N = rs4Var;
    }

    @Override // defpackage.ix, defpackage.bh
    public final int d() {
        return 203400000;
    }

    @Override // defpackage.ix
    public final IInterface m(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof zm5 ? (zm5) queryLocalInterface : new zm5(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 0);
    }

    @Override // defpackage.ix
    public final j61[] p() {
        return rh6.b;
    }

    @Override // defpackage.ix
    public final Bundle q() {
        rs4 rs4Var = this.N;
        rs4Var.getClass();
        Bundle bundle = new Bundle();
        String str = rs4Var.b;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // defpackage.ix
    public final String t() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // defpackage.ix
    public final String u() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // defpackage.ix
    public final boolean v() {
        return true;
    }
}
