package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class p43 extends g1 {
    public static final Parcelable.Creator<p43> CREATOR = new a3(23);
    public final int o;
    public final int p;
    public final int q;
    public final long r;
    public final long s;
    public final String t;
    public final String u;
    public final int v;
    public final int w;

    public p43(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.o = i;
        this.p = i2;
        this.q = i3;
        this.r = j;
        this.s = j2;
        this.t = str;
        this.u = str2;
        this.v = i4;
        this.w = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.m(parcel, 1, 4);
        parcel.writeInt(this.o);
        m36.m(parcel, 2, 4);
        parcel.writeInt(this.p);
        m36.m(parcel, 3, 4);
        parcel.writeInt(this.q);
        m36.m(parcel, 4, 8);
        parcel.writeLong(this.r);
        m36.m(parcel, 5, 8);
        parcel.writeLong(this.s);
        m36.j(parcel, 6, this.t);
        m36.j(parcel, 7, this.u);
        m36.m(parcel, 8, 4);
        parcel.writeInt(this.v);
        m36.m(parcel, 9, 4);
        parcel.writeInt(this.w);
        m36.o(parcel, n);
    }
}
