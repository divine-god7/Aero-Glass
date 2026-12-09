package android.support.v4.media;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.a3;
import defpackage.a43;
import defpackage.xp;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class MediaMetadataCompat implements Parcelable {
    public static final Parcelable.Creator<MediaMetadataCompat> CREATOR;
    public final Bundle o;

    static {
        xp xpVar = new xp(0);
        xpVar.put("android.media.metadata.TITLE", 1);
        xpVar.put("android.media.metadata.ARTIST", 1);
        xpVar.put("android.media.metadata.DURATION", 0);
        xpVar.put("android.media.metadata.ALBUM", 1);
        xpVar.put("android.media.metadata.AUTHOR", 1);
        xpVar.put("android.media.metadata.WRITER", 1);
        xpVar.put("android.media.metadata.COMPOSER", 1);
        xpVar.put("android.media.metadata.COMPILATION", 1);
        xpVar.put("android.media.metadata.DATE", 1);
        xpVar.put("android.media.metadata.YEAR", 0);
        xpVar.put("android.media.metadata.GENRE", 1);
        xpVar.put("android.media.metadata.TRACK_NUMBER", 0);
        xpVar.put("android.media.metadata.NUM_TRACKS", 0);
        xpVar.put("android.media.metadata.DISC_NUMBER", 0);
        xpVar.put("android.media.metadata.ALBUM_ARTIST", 1);
        xpVar.put("android.media.metadata.ART", 2);
        xpVar.put("android.media.metadata.ART_URI", 1);
        xpVar.put("android.media.metadata.ALBUM_ART", 2);
        xpVar.put("android.media.metadata.ALBUM_ART_URI", 1);
        xpVar.put("android.media.metadata.USER_RATING", 3);
        xpVar.put("android.media.metadata.RATING", 3);
        xpVar.put("android.media.metadata.DISPLAY_TITLE", 1);
        xpVar.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        xpVar.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        xpVar.put("android.media.metadata.DISPLAY_ICON", 2);
        xpVar.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        xpVar.put("android.media.metadata.MEDIA_ID", 1);
        xpVar.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        xpVar.put("android.media.metadata.MEDIA_URI", 1);
        xpVar.put("android.media.metadata.ADVERTISEMENT", 0);
        xpVar.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        CREATOR = new a3((byte) 5);
    }

    public MediaMetadataCompat(Parcel parcel) {
        this.o = parcel.readBundle(a43.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.o);
    }
}
