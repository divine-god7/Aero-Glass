package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class n36 extends g1 {
    public static final Parcelable.Creator<n36> CREATOR = new fw5((byte) 7);
    public final long o;
    public final long p;
    public final boolean q;
    public final Bundle r;
    public final String s;

    public n36(long j, long j2, boolean z, Bundle bundle, String str) {
        this.o = j;
        this.p = j2;
        this.q = z;
        this.r = bundle;
        this.s = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.m(parcel, 1, 8);
        parcel.writeLong(this.o);
        m36.m(parcel, 2, 8);
        parcel.writeLong(this.p);
        m36.m(parcel, 3, 4);
        parcel.writeInt(this.q ? 1 : 0);
        m36.c(parcel, 7, this.r);
        m36.j(parcel, 8, this.s);
        m36.o(parcel, n);
    }
}
