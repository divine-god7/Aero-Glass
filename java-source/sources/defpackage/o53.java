package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o53 extends g1 {
    public static final Parcelable.Creator<o53> CREATOR = new a3((byte) 15);
    public final PendingIntent o;

    public o53(PendingIntent pendingIntent) {
        this.o = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.i(parcel, 1, this.o, i);
        m36.o(parcel, n);
    }
}
