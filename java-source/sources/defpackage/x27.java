package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class x27 extends g1 {
    public static final Parcelable.Creator<x27> CREATOR = new fw5((byte) 25);
    public final boolean o;
    public final String p;
    public final int q;
    public final int r;
    public final long s;

    public x27(boolean z, String str, int i, int i2, long j) {
        this.o = z;
        this.p = str;
        this.q = et6.b(i) - 1;
        this.r = ar6.b(i2) - 1;
        this.s = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.m(parcel, 1, 4);
        parcel.writeInt(this.o ? 1 : 0);
        m36.j(parcel, 2, this.p);
        m36.m(parcel, 3, 4);
        parcel.writeInt(this.q);
        m36.m(parcel, 4, 4);
        parcel.writeInt(this.r);
        m36.m(parcel, 5, 8);
        parcel.writeLong(this.s);
        m36.o(parcel, n);
    }
}
