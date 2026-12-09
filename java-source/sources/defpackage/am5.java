package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class am5 extends g1 {
    public static final Parcelable.Creator<am5> CREATOR = new a3((byte) 16);
    public final int o;
    public final int p;
    public final Intent q;

    public am5(int i, int i2, Intent intent) {
        this.o = i;
        this.p = i2;
        this.q = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.m(parcel, 1, 4);
        parcel.writeInt(this.o);
        m36.m(parcel, 2, 4);
        parcel.writeInt(this.p);
        m36.i(parcel, 3, this.q, i);
        m36.o(parcel, n);
    }
}
