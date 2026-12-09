package defpackage;

import android.os.Bundle;
import android.os.Parcel;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class f76 extends dz5 implements s26 {
    public final sm6 d;

    public f76(sm6 sm6Var) {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
        this.d = sm6Var;
    }

    @Override // defpackage.dz5
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            int identityHashCode = System.identityHashCode(this.d);
            parcel2.writeNoException();
            parcel2.writeInt(identityHashCode);
            return true;
        }
        String readString = parcel.readString();
        String readString2 = parcel.readString();
        Bundle bundle = (Bundle) gz5.a(parcel, Bundle.CREATOR);
        long readLong = parcel.readLong();
        gz5.d(parcel);
        i(readString, readString2, bundle, readLong);
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.s26
    public final int e() {
        return System.identityHashCode(this.d);
    }

    @Override // defpackage.s26
    public final void i(String str, String str2, Bundle bundle, long j) {
        this.d.a(str, str2, bundle, j);
    }
}
