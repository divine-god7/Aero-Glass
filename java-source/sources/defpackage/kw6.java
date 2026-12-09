package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kw6 extends g1 {
    public static final Parcelable.Creator<kw6> CREATOR = new fw5((byte) 21);
    public final long o;
    public byte[] p;
    public final String q;
    public final Bundle r;
    public final int s;
    public final long t;
    public String u;

    public kw6(long j, byte[] bArr, String str, Bundle bundle, int i, long j2, String str2) {
        this.o = j;
        this.p = bArr;
        this.q = str;
        this.r = bundle;
        this.s = i;
        this.t = j2;
        this.u = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.m(parcel, 1, 8);
        parcel.writeLong(this.o);
        m36.d(parcel, 2, this.p);
        m36.j(parcel, 3, this.q);
        m36.c(parcel, 4, this.r);
        m36.m(parcel, 5, 4);
        parcel.writeInt(this.s);
        m36.m(parcel, 6, 8);
        parcel.writeLong(this.t);
        m36.j(parcel, 7, this.u);
        m36.o(parcel, n);
    }
}
