package android.support.v4.media.session;

import android.media.session.MediaSession;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.a3;
import defpackage.g32;
import defpackage.i75;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class MediaSessionCompat$Token implements Parcelable {
    public static final Parcelable.Creator<MediaSessionCompat$Token> CREATOR = new a3((byte) 7);
    public final Object p;
    public i75 r;
    public final Object o = new Object();
    public g32 q = null;

    public MediaSessionCompat$Token(Object obj) {
        this.p = obj;
    }

    public static MediaSessionCompat$Token a(MediaSession.Token token) {
        if (token != null) {
            return new MediaSessionCompat$Token(token);
        }
        return null;
    }

    public final g32 b() {
        g32 g32Var;
        synchronized (this.o) {
            g32Var = this.q;
        }
        return g32Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaSessionCompat$Token)) {
            return false;
        }
        Object obj2 = ((MediaSessionCompat$Token) obj).p;
        Object obj3 = this.p;
        if (obj3 == null) {
            return obj2 == null;
        }
        if (obj2 == null) {
            return false;
        }
        return obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.p;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable((Parcelable) this.p, i);
    }
}
