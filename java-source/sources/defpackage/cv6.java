package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cv6 extends ft1 {
    @Override // defpackage.ix, defpackage.bh
    public final int d() {
        return 9410000;
    }

    @Override // defpackage.ix
    public final IInterface m(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.phenotype.internal.IPhenotypeService");
        return queryLocalInterface instanceof zu6 ? (zu6) queryLocalInterface : new zu6(iBinder, "com.google.android.gms.phenotype.internal.IPhenotypeService", (byte) 3);
    }

    @Override // defpackage.ix
    public final j61[] p() {
        return vi6.d;
    }

    @Override // defpackage.ix
    public final String t() {
        return "com.google.android.gms.phenotype.internal.IPhenotypeService";
    }

    @Override // defpackage.ix
    public final String u() {
        return "com.google.android.gms.phenotype.service.START";
    }
}
