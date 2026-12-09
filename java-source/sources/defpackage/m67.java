package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class m67 extends g1 {
    public static final Parcelable.Creator<m67> CREATOR = new n67((byte) 0);
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;

    public m67(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.o = z;
        this.p = z2;
        this.q = z3;
        this.r = z4;
        this.s = z5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.m(parcel, 1, 4);
        parcel.writeInt(this.o ? 1 : 0);
        m36.m(parcel, 2, 4);
        parcel.writeInt(this.p ? 1 : 0);
        m36.m(parcel, 3, 4);
        parcel.writeInt(this.q ? 1 : 0);
        m36.m(parcel, 4, 4);
        parcel.writeInt(this.r ? 1 : 0);
        m36.m(parcel, 5, 4);
        parcel.writeInt(this.s ? 1 : 0);
        m36.o(parcel, n);
    }
}
