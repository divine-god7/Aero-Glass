package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class rj4 implements Parcelable.ClassLoaderCreator {
    public static sj4 a(Parcel parcel, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = rj4.class.getClassLoader();
        }
        int readInt = parcel.readInt();
        le4 le4Var = new le4((Object) parcel, (Object) classLoader, (byte) 1);
        if (readInt == 0) {
            return new sj4();
        }
        dq3 h = hi4.p.h();
        for (int i = 0; i < readInt; i++) {
            h.add(le4Var.k(Integer.valueOf(i)));
        }
        return new sj4(h.e());
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return a(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new sj4[i];
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return a(parcel, classLoader);
    }
}
