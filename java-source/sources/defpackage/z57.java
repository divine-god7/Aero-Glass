package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class z57 extends g1 {
    public static final Parcelable.Creator<z57> CREATOR = new fw5((byte) 27);
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final long s;

    public z57(int i, int i2, int i3, int i4, long j) {
        this.o = i;
        this.p = i2;
        this.q = i3;
        this.r = i4;
        this.s = j;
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
        m36.m(parcel, 4, 4);
        parcel.writeInt(this.r);
        m36.m(parcel, 5, 8);
        parcel.writeLong(this.s);
        m36.o(parcel, n);
    }
}
