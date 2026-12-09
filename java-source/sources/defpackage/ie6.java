package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ie6 extends ix {
    @Override // defpackage.ix, defpackage.bh
    public final int d() {
        return 12451000;
    }

    @Override // defpackage.ix
    public final /* synthetic */ IInterface m(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        return queryLocalInterface instanceof hd6 ? (hd6) queryLocalInterface : new bd6(iBinder);
    }

    @Override // defpackage.ix
    public final String t() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    @Override // defpackage.ix
    public final String u() {
        return "com.google.android.gms.measurement.START";
    }
}
