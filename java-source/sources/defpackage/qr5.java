package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qr5 extends g1 {
    public static final Parcelable.Creator<qr5> CREATOR = new a3((byte) 27);
    public final long o;
    public final int p;
    public final long q;

    public qr5(int i, long j, long j2) {
        this.o = j;
        this.p = i;
        this.q = j2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.m(parcel, 1, 8);
        parcel.writeLong(this.o);
        m36.m(parcel, 2, 4);
        parcel.writeInt(this.p);
        m36.m(parcel, 3, 8);
        parcel.writeLong(this.q);
        m36.o(parcel, n);
    }
}
