package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class om3 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case u42.s /* 0 */:
                return new pm3(parcel.readFloat());
            case 1:
                return new qm3(parcel.readInt());
            default:
                return new rm3(parcel.readLong());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case u42.s /* 0 */:
                return new pm3[i];
            case 1:
                return new qm3[i];
            default:
                return new rm3[i];
        }
    }
}
