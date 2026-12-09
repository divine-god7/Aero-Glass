package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.a3;
import defpackage.h75;
import defpackage.i75;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new a3((byte) 8);
    public final i75 o;

    public ParcelImpl(Parcel parcel) {
        this.o = new h75(parcel).h();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        new h75(parcel).l(this.o);
    }
}
