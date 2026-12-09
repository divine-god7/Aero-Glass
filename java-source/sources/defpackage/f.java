package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class f implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ byte a;

    public /* synthetic */ f(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case u42.s /* 0 */:
                if (parcel.readParcelable(classLoader) == null) {
                    return g.p;
                }
                kp.w("superState must be null");
                return null;
            default:
                return new r94(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case u42.s /* 0 */:
                return new g[i];
            default:
                return new r94[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case u42.s /* 0 */:
                if (parcel.readParcelable(null) == null) {
                    return g.p;
                }
                kp.w("superState must be null");
                return null;
            default:
                return new r94(parcel, null);
        }
    }
}
