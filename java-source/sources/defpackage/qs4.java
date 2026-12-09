package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qs4 extends g1 {
    public static final Parcelable.Creator<qs4> CREATOR = new a3((byte) 14);
    public final int o;
    public List p;

    public qs4(int i, List list) {
        this.o = i;
        this.p = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.m(parcel, 1, 4);
        parcel.writeInt(this.o);
        m36.l(parcel, 2, this.p);
        m36.o(parcel, n);
    }
}
