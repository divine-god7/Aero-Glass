package android.support.v4.media;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.a3;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new a3((byte) 11);
    public final int o;
    public final float p;

    public RatingCompat(float f, int i) {
        this.o = i;
        this.p = f;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.o;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.o);
        sb.append(" rating=");
        float f = this.p;
        sb.append(f < 0.0f ? "unrated" : String.valueOf(f));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.o);
        parcel.writeFloat(this.p);
    }
}
