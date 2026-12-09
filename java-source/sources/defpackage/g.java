package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class g implements Parcelable {
    public final Parcelable o;
    public static final e p = new e();
    public static final Parcelable.Creator<g> CREATOR = new f(0);

    public g(Parcelable parcelable) {
        if (parcelable != null) {
            this.o = parcelable == p ? null : parcelable;
        } else {
            kp.q("superState must not be null");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.o, i);
    }

    public g() {
        this.o = null;
    }

    public g(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.o = readParcelable == null ? p : readParcelable;
    }
}
