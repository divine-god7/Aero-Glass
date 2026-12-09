package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class n53 extends g1 {
    public static final Parcelable.Creator<n53> CREATOR = new a3((byte) 13);
    public final boolean o;
    public final int p;

    public n53(int i, boolean z) {
        this.o = z;
        this.p = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.m(parcel, 1, 4);
        parcel.writeInt(this.o ? 1 : 0);
        m36.m(parcel, 2, 4);
        parcel.writeInt(this.p);
        m36.o(parcel, n);
    }
}
