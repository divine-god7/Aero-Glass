package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fd0 extends g1 {
    public static final Parcelable.Creator<fd0> CREATOR = new fw5((byte) 11);
    public final l44 o;
    public final boolean p;
    public final boolean q;
    public final int[] r;
    public final int s;
    public final int[] t;

    public fd0(l44 l44Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.o = l44Var;
        this.p = z;
        this.q = z2;
        this.r = iArr;
        this.s = i;
        this.t = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.i(parcel, 1, this.o, i);
        m36.m(parcel, 2, 4);
        parcel.writeInt(this.p ? 1 : 0);
        m36.m(parcel, 3, 4);
        parcel.writeInt(this.q ? 1 : 0);
        m36.h(parcel, 4, this.r);
        m36.m(parcel, 5, 4);
        parcel.writeInt(this.s);
        m36.h(parcel, 6, this.t);
        m36.o(parcel, n);
    }
}
