package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ok6 extends g1 {
    public static final Parcelable.Creator<ok6> CREATOR = new fw5((byte) 10);
    public Bundle o;
    public j61[] p;
    public int q;
    public fd0 r;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.c(parcel, 1, this.o);
        m36.k(parcel, 2, this.p, i);
        int i2 = this.q;
        m36.m(parcel, 3, 4);
        parcel.writeInt(i2);
        m36.i(parcel, 4, this.r, i);
        m36.o(parcel, n);
    }
}
