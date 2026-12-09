package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dw5 extends g1 {
    public static final Parcelable.Creator<dw5> CREATOR = new fw5((byte) 0);
    public final Bundle o;

    public dw5(Bundle bundle) {
        this.o = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.c(parcel, 1, this.o);
        m36.o(parcel, n);
    }
}
