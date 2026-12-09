package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class sm3 implements Parcelable.ClassLoaderCreator {
    public static tm3 a(Parcel parcel, ClassLoader classLoader) {
        lj4 lj4Var;
        if (classLoader == null) {
            classLoader = sm3.class.getClassLoader();
        }
        Object readValue = parcel.readValue(classLoader);
        int readInt = parcel.readInt();
        if (readInt == 0) {
            lj4Var = c53.y;
        } else if (readInt == 1) {
            lj4Var = o63.y;
        } else {
            if (readInt != 2) {
                kp.w(ru3.k(readInt, "Unsupported MutableState policy ", " was restored"));
                return null;
            }
            lj4Var = za6.t;
        }
        return new tm3(readValue, lj4Var);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return a(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new tm3[i];
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return a(parcel, classLoader);
    }
}
