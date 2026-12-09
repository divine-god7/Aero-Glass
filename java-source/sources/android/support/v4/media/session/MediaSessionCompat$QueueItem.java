package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaDescriptionCompat;
import defpackage.a3;
import defpackage.kp;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class MediaSessionCompat$QueueItem implements Parcelable {
    public static final Parcelable.Creator<MediaSessionCompat$QueueItem> CREATOR = new a3((byte) 6);
    public final MediaDescriptionCompat o;
    public final long p;

    public MediaSessionCompat$QueueItem(MediaDescriptionCompat mediaDescriptionCompat, long j) {
        if (mediaDescriptionCompat == null) {
            kp.q("Description cannot be null");
            throw null;
        }
        if (j == -1) {
            kp.q("Id cannot be QueueItem.UNKNOWN_ID");
            throw null;
        }
        this.o = mediaDescriptionCompat;
        this.p = j;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "MediaSession.QueueItem {Description=" + this.o + ", Id=" + this.p + " }";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.o.writeToParcel(parcel, i);
        parcel.writeLong(this.p);
    }

    public MediaSessionCompat$QueueItem(Parcel parcel) {
        this.o = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        this.p = parcel.readLong();
    }
}
