package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bn5 extends g1 {
    public static final Parcelable.Creator<bn5> CREATOR = new a3((byte) 22);
    public final int o;
    public final ed0 p;
    public final kn5 q;

    public bn5(int i, ed0 ed0Var, kn5 kn5Var) {
        this.o = i;
        this.p = ed0Var;
        this.q = kn5Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.m(parcel, 1, 4);
        parcel.writeInt(this.o);
        m36.i(parcel, 2, this.p, i);
        m36.i(parcel, 3, this.q, i);
        m36.o(parcel, n);
    }
}
