package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class l44 extends g1 {
    public static final Parcelable.Creator<l44> CREATOR = new a3((byte) 28);
    public final int o;
    public final boolean p;
    public final boolean q;
    public final int r;
    public final int s;

    public l44(int i, boolean z, boolean z2, int i2, int i3) {
        this.o = i;
        this.p = z;
        this.q = z2;
        this.r = i2;
        this.s = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.m(parcel, 1, 4);
        parcel.writeInt(this.o);
        m36.m(parcel, 2, 4);
        parcel.writeInt(this.p ? 1 : 0);
        m36.m(parcel, 3, 4);
        parcel.writeInt(this.q ? 1 : 0);
        m36.m(parcel, 4, 4);
        parcel.writeInt(this.r);
        m36.m(parcel, 5, 4);
        parcel.writeInt(this.s);
        m36.o(parcel, n);
    }
}
